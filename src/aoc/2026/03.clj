(ns aoc.2026.03
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn corner? [x]
  (= "#" x))

(defn value [grid x y]
  (get (get grid y) x))

(defn square?
  [grid x y dx dy]
  (and (not= 0 dx)
       (corner? (value grid x y))
       (corner? (value grid (+ x dx) (+ y dy)))
       (corner? (value grid (- (+ x dx) dy) (+ y dx dy)))
       (corner? (value grid (- x dy) (+ y dx)))))

(defn num-any-squares [grid x y max-tilt]
  (let [geometric-max-tilt (dec (- (count grid) y))
        tilt-limit (min max-tilt geometric-max-tilt)
        range-1 (range 1 (- (count (first grid)) x))
        range-2 (range 0 (inc tilt-limit))
        answer (->> (for [r1 range-1
                          r2 range-2]
                      [r1 r2])
                    (map (fn [[dx dy]]
                           (square? grid x y dx dy)))
                    (filter true?)
                    count)]
    answer))

(defn- solve [input max-tilt]
  (let [lines (str/split-lines input)
        grid (mapv #(str/split % #"") lines)]
    (->> (map-indexed (fn [iy line]
                        (->> (map-indexed (fn [ix v]
                                            (if (corner? v)
                                              (num-any-squares grid ix iy max-tilt)
                                              0)) line)
                             (apply +)))
                      grid)
         (apply +))))

(defn part-1 [input]
  (solve input 0))

(defn part-2 [input]
  (solve input Long/MAX_VALUE))

(defn run [& _]
  (let [data (-> "2026/03.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 03.")
    (println (part-1 data))
    (println (part-2 data))))

