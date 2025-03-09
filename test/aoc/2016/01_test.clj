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
  (t/testing 'visit
    #_(t/is (= #{[0 0] [0 1] [0 2]}
               (sut/visit "R2" :n #{[0 0]}))))
  (t/testing 'integration
    (t/is (= (sut/part-2 "R8, R4, R4, R8") 4))))

(comment

  (first [0 1 2])
  (second [0 1 2])
  (last [0 1 2])
  (first "R2")
  (rest "R23")
  (Integer/parseInt (str/join (rest "R23")))

  (conj  #{[0 0]} [0 0])
;;
  )
