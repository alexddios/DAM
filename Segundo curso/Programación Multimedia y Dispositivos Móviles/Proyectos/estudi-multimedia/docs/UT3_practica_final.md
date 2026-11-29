# UT3 · Pràctica final: Estudi Multimèdia

Mòdul 0489 · CFGS DAM (2n curs) · RA3: Integració de continguts multimèdia · Individual

Aplicació amb React Native + Expo SDK 58 (JavaScript) que integra imatges, àudio, vídeo i animacions.

## 1. Funcionalitats

| Codi | CA | Què ha de fer |
|---|---|---|
| F1 · Imatges | b, e | Galeria i càmera, permisos i fitxa de la imatge |
| F2 · Processament | c, d | Redimensionar, retallar i convertir a JPEG, PNG i WebP; mostrar dimensions i mida |
| F3 · Àudio | b, e, g | Gravar notes de veu, llista i reproducció; estat de gravació i reproducció |
| F4 · Vídeo | e, g | Vídeo local, remot i HLS; controls propis i errors |
| F5 · Animacions | f | Dues animacions amb inici, finalització i neteja |
| F6 · Qualitat | a, h | Documentar entorn, proves i limitacions |

## 2. Errors i comportament

Gestionar permisos denegats, recursos inexistents, formats incompatibles i operacions fallides.
Missatges comprensibles i, quan correspongui, acció per reintentar.

## 3. Lliurament a Classroom

- Repositori amb historial de commits coherent durant les sessions S1-S5.
- README: versió d'Expo i llibreries, execució, permisos i justificació, taula de proves
  (cas, emulador, dispositiu i resultat), limitacions i fonts/llicències dels recursos.
- Vídeo de demostració (màxim 3 minuts) en un dispositiu.
- Defensa a classe: demostració i petita modificació en directe.

## 4. Autoria

Cal explicar una funció del codi, fer un canvi petit en directe i provocar un error.
Es revisa l'historial de commits. La IA generativa no es pot usar per generar allò que s'avalua
sense autorització expressa.

## 5. Rúbrica

| CA | Suficient | Notable / Excel·lent |
|---|---|---|
| a | Explica Expo Go i development build | Justifica l'entorn de cada prova |
| b | Galeria, càmera i micròfon | Gestiona memòria cau i fitxers |
| c | Converteix a dos formats | Compara mides i justifica el format |
| d | Redimensiona i retalla | Encadena transformacions i valida |
| e | Permisos i errors bàsics | Resol tots els casos de prova |
| f | Una animació amb inici i final | Dues animacions, interpolació i neteja |
| g | Àudio i vídeo amb controls | Estats, esdeveniments i HLS |
| h | README i proves en emulador | Proves en dispositiu i limitacions |

Cada alumne ha d'acreditar individualment els criteris d'avaluació.
