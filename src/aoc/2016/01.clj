(ns aoc.2016.01
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def dir-map {[:n \R] :e
              [:n \L] :w
              [:e \R] :s
              [:e \L] :n
              [:s \R] :w
              [:s \L] :e
              [:w \R] :n
              [:w \L] :s})

(defn new-dir [dir move]
  (get dir-map [dir move]))

(defn next-x [next-dir x adjustment]
  (case next-dir
    :e (+ x adjustment)
    :w (- x adjustment)
    x))

(defn next-y [next-dir y adjustment]
  (case next-dir
    :n (+ y adjustment)
    :s (- y adjustment)
    y))

(defn move [[x y dir] move]
  (let [next-dir (new-dir dir (first move))
        adjustment (Integer/parseInt (str/join (rest move)))
        next-x (case next-dir
                 :e (+ x adjustment)
                 :w (- x adjustment)
                 x)
        next-y (case next-dir
                 :n (+ y adjustment)
                 :s (- y adjustment)
                 y)]

    [next-x next-y next-dir]))

(defn part-1 [input]
  (let [moves (str/split input #", ")
        [x y _dir] (reduce move [0 0 :n] moves)]
    (+ (abs x) (abs y))))

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2016/01.txt"
                 (io/resource)
                 (slurp)
                 (str/trim-newline))]
    (println "Solving 2016 day 01.")
    (println "169 is TOO LOW....")
    (println (part-1 data))
    (println (part-2 data))))


