(ns adventofcode2026.day5
  (:require [clojure.math.combinatorics :as combo]
            [clojure.string :as str]))

(defn b-num [[n]]
  (fn [val] (if (= val "0") n (str val n))))

(defn b-times [[v]]
  (fn [val] (format "%d" (* (parse-long val) (parse-long v)))))

(defn b-div [[v]]
  (fn [val] (format "%d" (unchecked-divide-int (parse-long val) (parse-long v)))))

(defn b-replaces [[from to]]
  (fn [val] (str/replace val from to)))

(defn b-oct [[]]
  (fn [val] (format "%o" (parse-long val))))

(defn b-bksp [[]]
  (fn [val] (let [shortened (butlast val)]
              (if (nil? shortened) "0" (apply str shortened)))))

(def re-buttons
  [[#"\[(\d+)\]" b-num]
   [#"\[\*(\d+)\]" b-times]
   [#"\[/(\d+)\]" b-div]
   [#"\[(\d+)->(\d+)\]" b-replaces]
   [#"\[oct\]" b-oct]
   [#"\[bksp\]" b-bksp]])

(defn parse-button [s]
  (->> re-buttons
       (map (fn [[r f]] [(re-matches r s) f]))
       (filter (fn [[matches _]] (not (nil? matches))))
       (first)
       ((fn [[matches f]] (f (drop 1 matches))))
       ))


(defn part1
  [x]
  (let [buttons (map parse-button (str/split x #" "))
        button-combos (combo/selections buttons 3)]
    (->> button-combos
         (map (fn [fs] ((apply comp fs) "0")))
         (distinct)
         (map parse-long)
         (apply +))))

(defn new-result? [result already-found]
  (and
    (not (contains? already-found result))
    (<= (count result) 4)))

(defn push-buttons [buttons [to-try found]]
  (let [head (first to-try)
        tail (rest to-try)
        results (map #(% head) buttons)
        new-results (filter #(new-result? % found) results)]
    [(apply conj tail new-results) (apply conj found new-results)]))

(defn part2
  [x]
  (let [buttons (map parse-button (str/split x #" "))]
    (loop [to-try '("0")
           found (set ["0"])]
      (if (empty? to-try)
        (apply + (map parse-long found))
        (let [[next-to-try next-found] (push-buttons buttons [to-try found])]
          (recur next-to-try next-found))))))
