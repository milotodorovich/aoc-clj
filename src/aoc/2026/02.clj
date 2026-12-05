(ns aoc.2026.02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def pattern "roygbv")

(defn- idx [c]
  (or (str/index-of pattern c)
      (throw (ex-info (str "Unexpected character: " (pr-str c)) {:char c}))))

(defn hop
  "Steps forward around `pattern` from `from` to the next `to`.
  Landing on the same letter is a full lap of 6."
  [from to]
  (let [d (mod (- (idx to) (idx from)) (count pattern))]
    (if (zero? d) (count pattern) d)))

(defn sum-hops
  "Total distance travelled, starting on the first letter of `pattern`."
  [s]
  (->> (seq s)
       (cons (first pattern))
       (partition 2 1)
       (map (fn [[from to]] (hop from to)))
       (reduce + 0)))

(defn part-1 [input]
  (sum-hops (str/trimr input)))

(defn part-2 [input]
  (let [letters (frequencies (str/trimr input))]
    (sum-hops (mapcat #(repeat (get letters % 0) %) "rvbgyo"))))

(defn run [& _]
  (let [data (-> "2026/02.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 02.")
    (println (part-1 data))
    (println (part-2 data))))
