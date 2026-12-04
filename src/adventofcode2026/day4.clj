(ns adventofcode2026.day4
  (:require [clojure.string :as str]))

(defn char-matches? [char pattern]
  (cond
    (= pattern \?) true
    :else (= pattern char)))

(defn consistent? [pattern-chars]
  (let [concrete (filter #(not= \? %) pattern-chars)]
    (or (empty? concrete)
        (= 1 (count (set concrete))))))

(defn bindable-char? [char pattern-chars]
  (cond
    (= char \?) (consistent? pattern-chars)
    :else (every? #(char-matches? char %) pattern-chars)))

(defn group-by-mod-index [n, seq]
  (as-> seq x
        (map vector (cycle (range n)) x)
        (group-by first x)
        (update-vals x #(map last %))))

(defn bindable? [candidate pattern]
  (let [constraints (group-by-mod-index (count candidate) pattern)]
    (every?
      (fn [[idx chars]] (bindable-char? (nth candidate idx) chars))
      constraints)))

(defn find-match-length [pattern]
  (loop [length 1]
    (let [candidate (take length pattern)]
      (if (bindable? candidate pattern)
        length
        (recur (inc length))))))

(defn part1
  [x]
  (->> (str/split x #"\n")
       (filter (complement empty?))
       (map find-match-length)
       (apply +)))

(defn part2
  [x]
  (->> x
       (filter #(not= \newline %))
       (find-match-length)))