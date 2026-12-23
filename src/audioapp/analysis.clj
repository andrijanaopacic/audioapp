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