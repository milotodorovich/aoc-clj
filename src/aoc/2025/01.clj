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

    (->> (reductions (fn [acc [op val]]
                       (op acc val)) 50 op-pairs)
         (map #(mod % 100))
         (filter zero?)
         count)))

(defn part-2 [input]
  (let [lines (str/split-lines input)
        pairs (map split-pair lines)
        op-pairs (map pair->opair pairs)]

    (->> (reduce (fn [acc [op val]]

                   (apply conj acc (rest (reductions op (last acc) (take val (repeat 1)))))) [50] op-pairs)
         #_(println)
         (map #(mod % 100))
         (filter zero?)
         count)))

(defn run [& _]
  (let [data (-> "2025/01.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2025 day 01.")
    (println (part-1 data))
    (println (part-2 data))))


