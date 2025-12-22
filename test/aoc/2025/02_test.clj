(ns aoc.2025.02-test
  (:require [aoc.2025.02 :as sut]
            [clojure.test :as t]))

(def input "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124")

(t/deftest part-1-test
  (t/testing 'integration
    (t/is (= (sut/part-1 input) 1227775554))))

(t/deftest part-2-test
  (t/testing 'invalid?
    (t/is (not (sut/invalid? "121211")))
    (t/is (sut/invalid? "121212"))
    (t/is (sut/invalid? "12121212"))
    (t/is (sut/invalid? "1212121212"))
    (t/is (sut/invalid? "1212")))
  (t/testing 'integration
    (t/is (= (sut/part-2 input) 4174379265))))


