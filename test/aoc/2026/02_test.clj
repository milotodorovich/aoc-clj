(ns aoc.2026.02-test
  (:require [aoc.2026.02 :as sut]
            [clojure.test :as t]))

#_(def input "")

(t/deftest part-1-test
  (t/testing 'integration
    (t/is (= (sut/part-1 "r") 6))
    (t/is (= (sut/part-1 "roygbv") 11))
    (t/is (= (sut/part-1 "vbgyor") 30))
    (t/is (= (sut/part-1 "vvvvvv") 35))))

(t/deftest part-2-test
  (t/testing 'integration
    (t/is (= (sut/part-2 "rrr") 18))
    (t/is (= (sut/part-2 "rybryb") 32))
    (t/is (= (sut/part-2 "vrvbvg") 33))
    (t/is (= (sut/part-2 "groovyyoyo") 55))
    (t/is (= (sut/part-2 "roygbvroygbvroygbv") 103))))


