(ns aoc.2026.01-test
  (:require [aoc.2026.01 :as sut]
            [clojure.test :as t]))

(def input "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(t/deftest part-1-test
  (t/testing 'integration
    (t/is (= (sut/part-1 input) 186276))))

(t/deftest part-2-test
  (t/testing 'integration
    (t/is (= (sut/part-2 input) 193050))))


