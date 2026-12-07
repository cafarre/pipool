---
trigger: always_on
---

# Convencions del projecte PiPool

## Format dels commits
- Els missatges de commit han de seguir sempre el format:
  `v<versio_pom_xml>: <Descripció breu en català>`
- Exemple: `v4.2.4: Reconnexio automatica MQTT (ClientSub) i millora de logging al reinici per manca de heartbeat`

## Logs de producció
- Quan es demani revisar incidències o comportament en producció, consultar sempre els logs reals a la Raspberry Pi via SSH (`ssh pipool` a `/home/pi/pipool/logs/pipool.log` i `pipool.log.YYYY-MM-DD.0.gz`).
