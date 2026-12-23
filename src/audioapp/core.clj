(ns audioapp.core
  "Reads recordings and runs the app."
  (:require [clojure.java.io :as io]
            [audioapp.analysis :as analysis]
            [uncomplicate.clojure-sound.core :refer [channels]]
            [uncomplicate.clojure-sound.sampled :refer [audio-input-stream audio-format]])
  (:gen-class))

(defn describe-format
  "Returns a description of a WAV file's format."
  [path]
  (with-open [stream (audio-input-stream (io/file path))]
    (str (audio-format stream))))

(defn read-samples
  "Reads a 16-bit WAV file and returns its samples between -1.0 and 1.0."
  [path]
  (with-open [stream (audio-input-stream (io/file path))]
    (analysis/bytes->samples (.readAllBytes stream)
                             (channels (audio-format stream)))))

(defn -main
  [& args]
  (println (describe-format (first args))))