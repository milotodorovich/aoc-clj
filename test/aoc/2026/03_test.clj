(ns aoc.2026.03-test
  (:require [aoc.2026.03 :as sut]
            [clojure.test :as t]))

(def input "")

(t/deftest part-1-test
  (t/testing 'integration
    (t/is (= (sut/part-1 "") 0))
    (t/is (= (sut/part-1 "##\n##") 1))
    (t/is (= (sut/part-1 "#...#
.....
.....
.....
#...#") 1))
    (t/is (= (sut/part-1 ".#..#
.....
.....
.#..#
.....") 1))

    (t/is (= (sut/part-1 ".....
.....
.##..
.##..
.....") 1))
    (t/is (= (sut/part-1 "#.###
.##.#
##.##
.#.#.
.##.#") 1))
    (t/is (= (sut/part-1 "#..#
.##.
.##.
#..#") 2))
    (t/is (= (sut/part-1 "#...#
.....
..#.#
.....
#.#.#") 2))
    (t/is (= (sut/part-1 "#...#..
.......
..#...#
.......
#...#..
.......
..#...#") 2))
    (t/is (= (sut/part-1 ".##..
.##.#
.....
#.##.
..##.") 2))
    (t/is (= (sut/part-1 "#.#.#
.....
#.#.#
.....
#.#.#") 5))
    (t/is (= (sut/part-1 "#####
#####
#####
#####
#####") 30)))

;;
  )

(t/deftest part-2-test
  (t/testing 'integration
    (t/is (= (sut/part-2 input) 0))))


