(ns aoc.2025.01
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def ops {"L" -
          "R" +})

(defn dir->fn [dir]
  (get ops dir))

(defn pair->opair [pair]
  [(dir->fn (first pair)) (last pair)])

(defn split-pair [line]
  [(str (first (char-array line)))
   (Integer/parseInt (str/join (rest (char-array line))))])

(defn part-1 [input]
  (let [lines (str/split-lines input)
        pairs (map split-pair lines)
        op-pairs (map pair->opair pairs)]

    (->> (reductions (fn [sum [op val]]
                       (op sum val)) 50 op-pairs)
         (map #(mod % 100))
         (filter zero?)
         count)))

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2025/01.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2025 day 01.")
    (println (part-1 data))
    (println (part-2 data))))


