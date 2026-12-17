# language: pt
Funcionalidade: Monitoramento de Resíduos ESG
  Como um sistema de gestão ambiental
  Eu quero validar os alertas e a segurança da API
  Para garantir a governança e eficiência na coleta

  Cenário: Verificar alertas de pontos críticos
    Dado que a API está online e configurada com Basic Auth
    Quando eu fizer uma requisição GET para "/api/alerts"
    Então o status code deve ser 200
    E a resposta deve conter uma lista de alertas

  Cenário: Acesso negado sem autenticação
    Dado que eu não informe as credenciais de acesso
    Quando eu tentar acessar o endpoint "/api/alerts"
    Então o status code deve ser 401

  Cenário: Validar contrato do JSON de alertas
    Dado que a API retorna dados de monitoramento
    Quando eu consultar os alertas no endpoint "/api/alerts"
    Então o corpo da resposta deve validar contra o schema "alerts_schema.json"