select row_number() over (order by pontos asc), Nome, Pontos, Tempo, Nivel from Ranking



delete from dbo.Ranking Where id >= 1

select * from dbo.Ranking