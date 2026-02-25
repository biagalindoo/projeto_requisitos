# Mapa de Histórias do Usuário (User Story Map)

Este mapa organiza as 16 funcionalidades não triviais levantadas para o desenvolvimento do **Sistema de Gestão de Eventos**.

## Épico 1: Gestão de Eventos (Pessoa 1)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU01 | Criação com Vagas Limites | Como **Organizador**, quero **criar um evento determinando um limite máximo de vagas**, para **controlar a superlotação e manter as inscrições limitadas.** | - O evento só recebe inscrições enquanto houver vagas.<br>- Após atingir o limite, inscrições vão para lista de espera ou são bloqueadas. |
| HU02 | Gestão de Lotes | Como **Organizador**, quero **definir múltiplos lotes com preços e prazos diferentes**, para **gerar escassez e promover inscrições antecipadas.** | - Os lotes trocam de status baseados em data ou capacidade vendida.<br>- A Inscrição assume automaticamente o preço do lote vigente. |
| HU03 | Atualização Segura de Regras | Como **Organizador**, quero **alterar regras do evento ou preços sem afetar os inscritos que já pagaram**, para **manter segurança jurídica e estabilidade do fluxo.** | - Alterações num lote não podem mudar faturas já criadas. |
| HU04 | Encerramento Automático | Como **Organizador**, quero que **o sistema encerre o recebimento de inscrições em lotes automaticamente (por data ou esgotamento)**, para **evitar sobrecargas de verificação manual.** | - Inscrições tentadas pós-vencimento devem ser devidamente negadas/processadas na Lista. |

## Épico 2: Inscrições e Vagas (Pessoa 2)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU05 | Validação de Regras (Inscrição) | Como **Participante**, quero que **o sistema valide automaticamente os pré-requisitos antes de confirmar a reserva da vaga (ex: idade e restrições configuradas)**. | - Se não cumprir os requisitos, a inscrição falha de forma explicativa. |
| HU06 | Sistema de Lista de Espera | Como **Participante**, quero **entrar na lista de espera caso o evento esteja cheio**, para **poder ser notificado e conseguir uma vaga se alguém desistir.** | - Um cancelamento puxa _automaticamente_ o primeiro da lista. |
| HU07 | Aprovação Manual | Como **Organizador**, quero **ter a opção de aprovar manualmente uma inscrição (curadoria)**, para **eventos com regras especiais de entrada.** | - A Inscrição fica em 'Pendente de Análise' e o pagamento é adiado até aprovação. |

## Épico 3: Pagamentos (Pessoa 3)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU08 | Cálculo Dinâmico | Como **Sistema**, quero **calcular dinamicamente a fatura de um Participante baseado no lote no momento da inscrição**. | - O valor deve ser imutável após gerar a cobrança, protegendo contra mudanças de lote. |
| HU09 | Multa por Atraso | Como **Sistema**, quero aplicar **multa percentual sobre faturas vencidas antes de permitir o cancelamento do pagamento**. | - Atrasos alteram o valor devido via regra de negócio e impedem a confirmação da Inscrição sem pagamento da multa. |

## Épico 4: Certificados (Pessoa 4)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU10 | Geração Automática de Certificados | Como **Participante**, quero **receber meu certificado em PDF por email assim que a participação no evento for atestada**. | - Só pode ser gerado se status for 'Confirmado/Concluído'. |
| HU11 | Condicionamento à Presença | Como **Organizador**, quero que o sistema **impeça a geração do certificado se o usuário não esteve presente/não atingiu presença mínima**. | - Cruzamento do registro do Participante com o check-in do evento. |

## Épico 5: Notificações (Pessoa 5)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU12 | Mudanças de Status de Inscrição | Como **Participante**, quero ser **notificado assim que minha inscrição mudar de status (ex: Pendente -> Confirmada)**. | - Emissão síncrona/assíncrona de email. |
| HU13 | Aviso à Lista de Espera | Como **Participante (Lista de Espera)**, quero ser **avisado IMEDIATAMENTE e automaticamente quando uma vaga me for destinada**. | - Receber email com link temporário (ex: 2h) de pagamento. |

## Épico 6: Relatórios, Cupons e Cancelamentos (Pessoa 6)
| ID | Título | História de Usuário (User Story) | Critérios de Aceite |
|---|---|---|---|
| HU14 | Cupons de Desconto Com Regras | Como **Organizador**, quero **criar cupons de desconto limitados em quantia, aplicáveis no checkout**. | - Cálculo deve usar Decorator para somar descontos e processar validação do Cupom. |
| HU15 | Reembolso de Acordo com Política | Como **Sistema**, quero **ler a Política de Cancelamento e devolver apenas o percentual de valor estipulado em caso de desistência (multa por cancelamento próximo ao evento)**. | - Se cancelou 1 dia antes, retém 50%. Se 10 antes, 0%. |
| HU16 | Cancelamento da Inscrição com Reembolso | Como **Participante**, quero **cancelar minha inscrição com base nas regras de aviso e pedir reembolso conforme a política**. | - Atualiza status, chama o domínio de Payment para estorno e libera vaga. |
