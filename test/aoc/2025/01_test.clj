(ns aoc.2025.01-test
  (:require [aoc.2025.01 :as sut]
            [clojure.test :as t]))

(def input "L68
L30
R48
L5
R60
L55
L1
L99
R14
L82")

(t/deftest part-1-test
  (t/testing 'split-pairs
    (t/is (= ["L" 1] (sut/split-pair "L1")))
    (t/is (= ["R" 22] (sut/split-pair "R22"))))
  (t/testing 'integration
    (t/is (= (sut/part-1 input) 3))))

(t/deftest part-2-test
  (t/testing 'integration
    (t/is (= (sut/part-2 input) 0))))


