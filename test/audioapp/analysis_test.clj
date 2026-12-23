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