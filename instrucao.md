1. Execute o Projeto:
   - TrabalhoTbdApplication.java

2. Teste os Endpoints:
   - Primeiro, popule o banco: POST <http://localhost:8080/formandos/popular>
   - Buscar por curso: GET <http://localhost:8080/formandos/busca?filtro=Ciência%20da%20Computação>
   - Buscar por turma: GET <http://localhost:8080/formandos/busca?filtro=T2>
   - Relatório com Cache: GET <http://localhost:8080/formandos/relatorio/por-curso> (Na primeira vez, no console "Buscando do BANCO DE DADOS...". Se chamar de novo, verá "Buscando do CACHE (Redis)...".)
   - Paginação: GET <http://localhost:8080/formandos?page=0&size=2> (mostra a primeira página com 2 itens)
   - GET <http://localhost:8080/formandos?page=1&size=2> (mostra a segunda página com 2 itens)
   - Cache por Curso: GET <http://localhost:8080/formandos/curso/Ciência%20da%20Computação> (Similar ao relatório, a primeira chamada busca do banco e as seguintes buscam do cache);
