(ns aoc.2016.02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

;; map out moves to coordinate adjustments
(def instruction-coordinates {\L [-1 0]
                              \R [1 0]
                              \U [0 1]
                              \D [0 -1]})

(def coord-digits {[-1 1] 1
                   [0 1] 2
                   [1 1] 3
                   [-1 0] 4
                   [0 0] 5
                   [1 0] 6
                   [-1 -1] 7
                   [0 -1] 8
                   [1 -1] 9})

(defn instruction->coord [i]
  (get instruction-coordinates i))

(defn move [[x1 y1] [x2 y2]]
  [(max -1 (min 1 (+ x1 x2)))
   (max -1 (min 1 (+ y1 y2)))])

;; add coordinate adjustment to next coordinate
(defn input->coord [start input]
  (move start
        (instruction->coord input)))

;; loop through list of inputs to get last coordinate

(defn part-1 [input]
  ;; map over inputs lines -> last coordinate
  (->> (str/split input #"\n")
       (map seq)
    ;; map over inputs -> next coordinate [0 0] \R -> [0 1]
       (reductions (fn [acc line]
                     (let [result  (->> line
                                        (reduce (fn [acc dir]
                                                  (input->coord acc dir))
                                                (last acc)))]
                       (conj acc result)))
                   [[0 0]])
       (last)
       (rest)

;; convert coordinates to numbers [[0 0] [0 1]] -> 56
       (map #(get coord-digits %))
       (apply str)))

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2016/02.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2016 day 02.")
    (println (part-1 data))
    (println (part-2 data))))

(mapv + [1 2] [2 7])
