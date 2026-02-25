# Linguagem Onipresente (Ubiquitous Language)

A **Linguagem Onipresente** é o dicionário de termos comuns utilizado por toda a equipe (desenvolvedores e especialistas de domínio) no contexto do **Sistema de Gestão de Eventos**.

## Termos Principais

- **Evento**: Um acontecimento organizado que possui data, localização, capacidade máxima (Vagas) e regras de participação.
- **Organizador**: O usuário responsável por criar, gerenciar e monitorar um Evento.
- **Participante**: O usuário do sistema que deseja se inscrever ou já está inscrito em um Evento.
- **Inscrição**: O vínculo entre um Participante e um Evento. Uma Inscrição possui um status (Pendente, Confirmada, Cancelada, Lista de Espera).
- **Vaga**: O espaço disponível para uma Inscrição em um Evento. O número de vagas disponíveis diminui à medida que Inscrições são confirmadas.
- **Lote de Inscrição (Lote)**: Uma janela de tempo e/ou um número limitado de vagas atrelados a um preço e regras específicas de ingresso para um Evento.
- **Lista de Espera**: Fila em que novos Participantes aguardam a liberação de vagas após os lotes do Evento atingirem sua capacidade máxima. Inscrições canceladas movem o próximo da Lista de Espera para inscrição ativa automaticamente.
- **Política de Cancelamento (Política de Reembolso)**: Conjunto de regras que define se e quanto de multa será aplicada, ou de reembolso será concedido, caso uma Inscrição seja cancelada.
- **Pagamento**: Processamento financeiro da taxa atrelada a uma Inscrição. Pode aplicar descontos, multas e ter estorno/reembolso parcial.
- **Cupom de Desconto**: Código promocional com regras específicas aplicado para diminuir o custo de um Pagamento de uma Inscrição.
- **Certificado**: Documento oficial emitido e gerado automaticamente para um Participante atestando sua participação/presença num Evento (dependendo de regras de presença mínima).
- **Notificação**: Aviso emitido a um Organizado ou Participante, disparado por mudanças de status na Inscrição, Pagamento ou mudanças nas regras do Evento.
