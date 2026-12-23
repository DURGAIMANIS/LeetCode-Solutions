            (SELECT COUNT(*)
             FROM Confirmations c2
             WHERE s.user_id = c2.user_id
               AND c2.action = 'confirmed')
            /
            (SELECT COUNT(*)
             FROM Confirmations c2
             WHERE s.user_id = c2.user_id),
            0
        ),
        2
    ) AS 'confirmation_rate'
FROM Signups s
order by confirmation_rate;
