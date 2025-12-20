(ns aoc.2016.02-test
  (:require [aoc.2016.02 :as sut]
            [clojure.test :as t]))

(def input "ULL
RRDDD
LURDL
UUUUD")

(t/deftest part-1-test
  (t/testing 'instruction->coordinates
    (t/is (= [1 0]
             (sut/instruction->coord \R)))
    (t/is (= [0 -1]
             (sut/instruction->coord \D)))
    (t/is (= [-1 0]
             (sut/instruction->coord \L)))
    (t/is (= [0 1]
             (sut/instruction->coord \U))))

  (t/testing 'input->coord
    (t/is (= [1 0]
             (sut/input->coord [0 0] \R)))
    (t/is (= [-1 0]
             (sut/input->coord [0 0] \L)))
    (t/is (= [0 1]
             (sut/input->coord [0 0] \U)))
    (t/is (= [0 -1]
             (sut/input->coord [0 0] \D)))

    (t/is (= [1 1]
             (sut/input->coord [1 1] \R)))
    (t/is (= [0 1]
             (sut/input->coord [1 1] \L)))
    (t/is (= [1 1]
             (sut/input->coord [1 1] \U)))
    (t/is (= [1 0]
             (sut/input->coord [1 1] \D)))

    (t/is (= [0 1]
             (sut/input->coord [-1 1] \R)))
    (t/is (= [-1 1]
             (sut/input->coord [-1 1] \L)))
    (t/is (= [-1 1]
             (sut/input->coord [-1 1] \U)))
    (t/is (= [-1 0]
             (sut/input->coord [-1 1] \D)))

    (t/is (= [0 -1]
             (sut/input->coord [-1 -1] \R)))
    (t/is (= [-1 -1]
             (sut/input->coord [-1 -1] \L)))
    (t/is (= [-1 0]
             (sut/input->coord [-1 -1] \U)))
    (t/is (= [-1 -1]
             (sut/input->coord [-1 -1] \D)))

    (t/is (= [1 -1]
             (sut/input->coord [1 -1] \R)))
    (t/is (= [0 -1]
             (sut/input->coord [1 -1] \L)))
    (t/is (= [1 0]
             (sut/input->coord [1 -1] \U)))
    (t/is (= [1 -1]
             (sut/input->coord [1 -1] \D)))
;;
    )

  (t/testing 'integration
    (t/is (= (sut/part-1 input) "1985"))))

(t/deftest part-2-test
  (t/testing 'integration
    (t/is (= (sut/part-2 input) 0))))


