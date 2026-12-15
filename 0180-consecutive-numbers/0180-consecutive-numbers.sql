# Write your MySQL query statement below
WITH Consecutive AS (
    SELECT
        id,
        num,
        LAG(num, 1) OVER (ORDER BY id) AS prev_1,
        LAG(num, 2) OVER (ORDER BY id) AS prev_2
    FROM Logs
)

SELECT DISTINCT num AS ConsecutiveNums
FROM Consecutive
WHERE num = prev_1
  AND prev_1 = prev_2;