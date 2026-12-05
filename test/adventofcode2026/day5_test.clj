(ns adventofcode2026.day5-test
  (:require [adventofcode2026.day5 :refer :all]
            [clojure.test :refer :all]))

(deftest part1-test
  (testing "Buttons"
    (are [start button out]
      (= out ((parse-button button) start))
      "0" "[3]" "3"
      "3" "[3]" "33"
      "0" "[*11]" "0"
      "123" "[*11]" "1353"
      "118" "[/7]" "16"
      "16" "[/7]" "2"
      "101" "[1->8]" "808"
      "0" "[0->8]" "8"
      "123" "[oct]" "173"
      "173" "[oct]" "255"
      "26" "[bksp]" "2"
      "2" "[bksp]" "0"))
  (testing "Examples"
    (is (= 4268 (part1 "[9] [*9] [/2] [1->9] [oct] [bksp]")))))


(deftest part2-test
  (testing "Examples"
    (is (= 35332647 (part2 "[9] [*9] [/2] [1->9] [oct] [bksp]")))))
