(ns adventofcode2026.day2)

(defn letter-pos
  [pos]
  (case pos
    \r 0
    \o 1
    \y 2
    \g 3
    \b 4
    \v 5))

(defn next-remainder-6
  [current target]
  (let [step (- target (mod current 6))]
    (cond
      (<= step 0) (+ current step 6)
      :else (+ current step)))
  )

(defn step
  [current target]
  (next-remainder-6 current (letter-pos target)))

(defn part1
  [x]
  (reduce step 0 x))

(defn rearrange
  [x]
  (let [f (frequencies x)]
    (reduce (fn [acc letter]
              (str acc (apply str (repeat (get f letter 0) letter))))
            ""
            "rvbgyo")) )

(defn part2
  [x]
  (part1 (rearrange x)))