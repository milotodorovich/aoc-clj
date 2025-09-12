(ns aoc.2016.01-test
  (:require [aoc.2016.01 :as sut]
            [clojure.string :as str]
            [clojure.test :as t]))

(t/deftest part-1-test
  (t/testing 'integration
    (t/is (= 5
             (sut/part-1 "R2, L3")))
    (t/is (= 2
             (sut/part-1 "R2, R2, R2")))
    (t/is (= 12
             (sut/part-1 "R5, L5, R5, R3")))))

(t/deftest part-2-test
  (t/testing 'first-duplicat
    (t/is (= 5
             (sut/first-duplicate [5 4 3 2 5 4 3 2 5 4 3 2])))
    (t/is (= 4
             (sut/first-duplicate [4 3 2 5 4 3 2 5 4 3 2]))))
  (t/testing 'walk
    (t/is (= [[0 1] [0 2]]
             (sut/walk [0 0] :n 2)))
    (t/is (= [[0 -1] [0 -2] [0 -3]]
             (sut/walk [0 0] :s 3)))
    (t/is (= [[1 0] [2 0]]
             (sut/walk [0 0] :e 2)))
    (t/is (= [[-1 0] [-2 0] [-3 0]]
             (sut/walk [0 0] :w 3)))

    (t/is (= [[1 2] [1 3]]
             (sut/walk [1 1] :n 2)))
    (t/is (= [[1 0] [1 -1] [1 -2]]
             (sut/walk [1 1] :s 3)))
    (t/is (= [[2 1] [3 1]]
             (sut/walk [1 1] :e 2)))
    (t/is (= [[0 1] [-1 1] [-2 1]]
             (sut/walk [1 1] :w 3))))
  (t/testing 'integration
    (t/is (= 1
             (sut/part-2 "R8, R4, R9, R8, L4, L4, L4")))
    (t/is (= 4
             (sut/part-2 "R8, R4, R4, R8")))
    (t/is (= 0
             (sut/part-2 "R8, R4, R9, R8, R1, R9")))))
