(ns audioapp.analysis
  "Functions for finding silences and filler sounds in speech.")

  (defn bytes->number
    "Turns two bytes (little-endian) into a whole number between -32768 and 32767."
    [low high]
    (+ (bit-and low 0xFF) (* high 256)))

  (defn bytes->samples
    "Turns 16-bit audio bytes into samples between -1.0 and 1.0, keeping the first channel."
    [audio-bytes channels]
    (->> (partition 2 audio-bytes)
         (map (fn [[low high]] (bytes->number low high)))
         (take-nth channels)
         (mapv #(/ % 32768.0))))

  (defn ms->samples
    "Converts milliseconds to a number of samples."
    [ms sample-rate]
    (int (/ (* ms sample-rate) 1000)))

  (defn split-into-windows
    "Splits samples into windows of window-size samples."
    [samples window-size]
    (partition-all window-size samples))

  (defn rms
    "Returns the average strength (root mean square) of a window."
    [window]
    (Math/sqrt (/ (reduce + (map #(* % %) window))
                  (count window))))

  (defn amplitude->db
    "Converts an amplitude between 0 and 1 to decibels."
    [amplitude]
    (* 20 (Math/log10 (max amplitude 0.000001))))

  (defn window-loudness
    "Returns the loudness in decibels of each window."
    [samples window-size]
    (map (comp amplitude->db rms)
         (split-into-windows samples window-size)))