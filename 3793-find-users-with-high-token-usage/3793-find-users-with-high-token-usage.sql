# Write your MySQL query statement below

SELECT user_id,
    COUNT(*) AS prompt_count,ROUND(AVG(tokens), 2) AS avg_tokens
FROM prompts
GROUP BY user_id having COUNT(*) >=3 and MAX(tokens) >AVG(tokens)
ORDER BY avg_tokens DESC, user_id ASC;
