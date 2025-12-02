# PARTE 1 – ANÁLISE CRÍTICA DE REQUISITOS

## Especificação fornecida ao QA:

**História do Produto:**
"Como cliente do e-commerce, quero poder cancelar pedidos com facilidade, para evitar transtornos."

**Critério de aceite:**
- O botão "Cancelar pedido" deve estar disponível na tela de detalhes do pedido.
- O cancelamento só pode ser feito antes do pedido ser entregue.

---

## ❶ Ambiguidade e lacunas

### Lacuna 1: Definição de "antes do pedido ser entregue"
**Pergunta ao PO:** O que exatamente significa "antes do pedido ser entregue"? O botão deve desaparecer quando o status muda para "Em trânsito", "Saiu para entrega" ou apenas quando o status é "Entregue"?

**Suposição adotada:** O botão ficará desabilitado quando o status do pedido mudar para "Em trânsito" ou posterior, e desaparecerá completamente quando o status for "Entregue".

---

### Lacuna 2: Comportamento após cancelamento
**Pergunta ao PO:** Após o cancelamento, o que acontece? O pedido deve ser removido da lista de pedidos? O status deve mudar para "Cancelado"? O cliente recebe reembolso automático ou precisa solicitar?

**Suposição adotada:** O status do pedido mudará para "Cancelado", o pedido permanecerá visível na lista com status cancelado, e o reembolso será processado automaticamente em até 5 dias úteis.

---

### Lacuna 3: Prazo para cancelamento
**Pergunta ao PO:** Existe um prazo máximo para cancelamento? Por exemplo, se o pedido foi feito há 30 dias mas ainda não foi entregue, o cliente ainda pode cancelar?

**Suposição adotada:** O cancelamento pode ser feito a qualquer momento antes da entrega, independente do tempo decorrido desde a compra.

---

### Lacuna 4: Confirmação e feedback ao usuário
**Pergunta ao PO:** Após clicar em "Cancelar pedido", deve haver uma confirmação? Qual mensagem deve ser exibida? O usuário precisa confirmar a ação ou o cancelamento é imediato?

**Suposição adotada:** Será exibido um modal de confirmação com a mensagem "Tem certeza que deseja cancelar este pedido?" e opções "Confirmar" e "Cancelar". Após confirmação, será exibida mensagem de sucesso: "Pedido cancelado com sucesso. O reembolso será processado em até 5 dias úteis."

---

### Lacuna 5: Permissões e casos especiais
**Pergunta ao PO:** Todos os tipos de pedido podem ser cancelados? Existem produtos ou serviços que não podem ser cancelados (ex: produtos personalizados, serviços já iniciados)? O que acontece se o pedido já estiver sendo preparado para envio?

**Suposição adotada:** Todos os pedidos podem ser cancelados antes da entrega, exceto produtos personalizados ou serviços já iniciados. Se o pedido estiver em "Preparando envio", o cancelamento ainda será permitido, mas uma mensagem informará que pode haver atraso no reembolso.

---

## ❷ Impacto técnico e de testes

### Impactos nos testes automatizados:

1. **Validação de estado do pedido:**
   - Necessário criar mocks ou dados de teste com diferentes status de pedido
   - Validar que o botão "Cancelar pedido" não aparece quando status = "Entregue"
   - Validar que o botão está desabilitado quando status = "Em trânsito" ou "Saiu para entrega"

2. **Testes de fluxo completo:**
   - Criar cenários que simulem diferentes estados do pedido
   - Testar transições de estado (ex: de "Confirmado" para "Cancelado")
   - Validar que após cancelamento, o status muda corretamente

3. **Validação técnica:**
   - Verificar se a API retorna corretamente o status do pedido
   - Validar que a requisição de cancelamento só é aceita quando status permite
   - Testar tratamento de erro quando tentar cancelar pedido já entregue

### Impactos nos testes manuais:

1. **Cenários de teste:**
   - Testar com pedidos em diferentes estados (Confirmado, Em trânsito, Entregue)
   - Validar comportamento visual do botão em cada estado
   - Testar fluxo completo de cancelamento e verificar reembolso

2. **Validação de regra de negócio:**
   - Criar pedidos de teste e aguardar diferentes estados
   - Validar que não é possível cancelar após entrega
   - Verificar mensagens e feedbacks ao usuário

### Como validar tecnicamente:

1. **Testes automatizados:**
   ```
   - GET /api/pedidos/{id} → Validar campo "status" e "podeCancelar"
   - POST /api/pedidos/{id}/cancelar → Deve retornar 200 se status permitir, 400 se não permitir
   - Validar que o botão só aparece quando podeCancelar = true
   ```

2. **Validação no front-end:**
   - Verificar atributo `disabled` do botão baseado no status
   - Validar que o botão não é renderizado quando status = "Entregue"
   - Testar interação com elementos condicionais

3. **Validação de integração:**
   - Criar pedidos de teste com diferentes status via API
   - Executar testes E2E que validem o comportamento completo
   - Validar sincronização entre front-end e back-end

4. **Dados de teste:**
   - Criar fixtures com pedidos em diferentes estados
   - Usar mocks para simular diferentes cenários
   - Validar com dados reais do ambiente de teste

