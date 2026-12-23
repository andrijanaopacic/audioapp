(ns audioapp.analysis-test
  (:require [audioapp.analysis :refer :all]
            [midje.sweet :refer :all]))

(facts "about turning bytes into numbers"
  (bytes->number 49 0) => 49
  (bytes->number 0 1) => 256
  (bytes->number -1 -1) => -1
  (bytes->number 0 -128) => -32768)

(facts "about turning bytes into samples"
  (bytes->samples (byte-array [0 64 0 0]) 1) => [0.5 0.0]
  (bytes->samples (byte-array [0 64 0 0]) 2) => [0.5])


(facts "about time"
  (ms->samples 20 48000) => 960
  (ms->samples 1000 48000) => 48000)

(facts "about windows"
  (split-into-windows [1 2 3 4 5] 2) => [[1 2] [3 4] [5]])

(facts "about loudness"
  (rms [0.5 -0.5]) => (roughly 0.5)
  (rms [0.0 0.0]) => (roughly 0.0)
  (amplitude->db 1.0) => (roughly 0.0)
  (amplitude->db 0.5) => (roughly -6.02 0.01)
  (amplitude->db 0.0) => (roughly -120.0)
  (window-loudness [0.5 -0.5 0.0 0.0] 2) => (just [(roughly -6.02 0.01)
                                                   (roughly -120.0)]))