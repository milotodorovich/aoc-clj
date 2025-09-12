(ns aoc.2016.01
  (:require [clojure.java.io :as io]
            [clojure.pprint]
            [clojure.string :as str]))

(def dir-map {[:n \R] :e
              [:n \L] :w
              [:e \R] :s
              [:e \L] :n
              [:s \R] :w
              [:s \L] :e
              [:w \R] :n
              [:w \L] :s})

(def step-map {:n [0 1]
               :e [1 0]
               :s [0 -1]
               :w [-1 0]})

(defn moves [input]
  (str/split input #", "))

(defn move->model [move]
  {:turn (first move)
   :steps (Integer/parseInt (str/join (rest move)))})

(defn new-dir [dir move]
  (get dir-map [dir move]))

(defn direction->adjustment [d]
  (step-map d))

(defn step [[x1 y1] [xa ya]]
  [(+ x1 xa) (+ y1 ya)])

(defn walk [start direction steps]
  (reduce (fn [acc _item]
            (conj acc (step (or (last acc) start) (direction->adjustment direction))))
          []
          (range steps)))

(defn first-duplicate [coll]
  (loop [remaining-items coll
         seen-items #{}]
    (when (seq remaining-items)
      (let [current-item (first remaining-items)]
        (if (contains? seen-items current-item)
          current-item
          (recur (rest remaining-items) (conj seen-items current-item)))))))

(defn part-1 [input]
  (->> (moves input)
       (map move->model)
       (reduce (fn [acc m]
                 (conj acc
                       (assoc m :dir (new-dir (or (:dir (last acc)) :n)
                                              (:turn m)))))
               [])
       (reduce (fn [acc m]
                 (conj acc (assoc m :path (walk (last (:path (last acc)))
                                                (:dir m)
                                                (:steps m)))))
               [{:path [[0 0]]}])
       (mapcat :path)
       last
       (map abs)
       (apply +)))

(defn part-2 [input]
  (->> (moves input)
       (map move->model)
       (reduce (fn [acc m]
                 (conj acc
                       (assoc m :dir (new-dir (or (:dir (last acc)) :n)
                                              (:turn m)))))
               [])
       (reduce (fn [acc m]
                 (conj acc (assoc m :path (walk (last (:path (last acc)))
                                                (:dir m)
                                                (:steps m)))))
               [{:path [[0 0]]}])
       (mapcat :path)
       first-duplicate
       (map abs)
       (apply +)))

(defn run [& _]
  (let [data (-> "2016/01.txt"
                 (io/resource)
                 (slurp)
                 (str/trim-newline))]
    (println (part-1 data))
    (println (part-2 data))))
