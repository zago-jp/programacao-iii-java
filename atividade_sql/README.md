# Cadastro de livros com Java e MySQL

O [programa de console](Main.java) insere *Dom Casmurro* e *O Hobbit* e lista todos os livros da tabela. Na segunda execução sequencial, exemplos com o mesmo título, autor e ano são preservados. A carga roda em uma transação. Essa verificação é específica da demonstração e não garante exclusão mútua entre importações concorrentes. O cadastro normal ainda admite exemplares. O acesso ao banco fica em [LivroDAO.java](LivroDAO.java), que usa JDBC e parâmetros no comando de inserção.

## Preparar o banco

1. Com o MySQL em execução, abra [Biblioteca.sql](Biblioteca.sql) em um cliente SQL e execute o script uma vez para criar a base `biblioteca` e a tabela `livro`.
2. Configure o usuário e a senha no terminal que executará a aplicação. A URL padrão é `jdbc:mysql://localhost:3306/biblioteca`. Para usar outro servidor, defina também `BIBLIOTECA_DB_URL`.

No PowerShell, leia as credenciais na janela de autenticação:

```powershell
$credencial = Get-Credential -Message 'Conta do MySQL local'
$env:BIBLIOTECA_DB_USER = $credencial.UserName
$env:BIBLIOTECA_DB_PASSWORD = $credencial.GetNetworkCredential().Password
```

No Bash de Linux ou macOS:

```bash
read -r -p 'Usuário do MySQL: ' BIBLIOTECA_DB_USER
read -r -s -p 'Senha do MySQL: ' BIBLIOTECA_DB_PASSWORD
echo
export BIBLIOTECA_DB_USER BIBLIOTECA_DB_PASSWORD
```

## Compilar e executar

Com JDK 17 e Maven, entre em `atividade_sql` e execute os comandos abaixo no mesmo terminal em que configurou o ambiente. O Maven resolve o MySQL Connector/J a partir do [pom.xml](pom.xml).

```text
mvn compile
mvn exec:java
```

A saída começa com `=== LISTA DE LIVROS ===` após a inserção e a consulta concluírem.
