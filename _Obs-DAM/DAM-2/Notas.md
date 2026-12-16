```mermaid title:"Acceso a Datos"
%% Persistence Journey - Modelo entidad-relacion propuesto
%% Formato Mermaid ER. Edita este fichero directamente.
%% Las tablas marcadas como apoyo son ampliaciones para resolver el modelo de clases.

erDiagram
    PARTIDA {
        INTEGER id_partida PK
        INTEGER id_personaje FK
        INTEGER id_dificultad FK
        INTEGER id_escena_actual FK
        TEXT estado
        INTEGER opciones_seleccionadas
        DATETIME fecha_inicio
        DATETIME fecha_fin
    }

    HISTORIAL {
        INTEGER id_historial PK
        INTEGER id_partida FK
        INTEGER secuencia
        INTEGER id_escena FK
        INTEGER id_opcion FK "NULL si no hubo decision"
        DATETIME fecha_hora
    }

    ESCENA {
        INTEGER id_escena PK
        INTEGER id_tipo_escena FK
        TEXT codigo
    }

    ESCENA_TEXTO {
        INTEGER id_escena PK "FK -> ESCENA"
        INTEGER id_idioma PK "FK -> IDIOMA"
        TEXT titulo
        TEXT descripcion
    }

    TIPO_ESCENA {
        INTEGER id_tipo_escena PK
        TEXT codigo
        TEXT nombre
        BOOLEAN es_final
        TEXT resultado_final "VICTORIA, DERROTA o NULL"
    }

    OPCION {
        INTEGER id_opcion PK
        INTEGER id_escena FK
        TEXT codigo
        INTEGER orden
    }

    OPCION_TEXTO {
        INTEGER id_opcion PK "FK -> OPCION"
        INTEGER id_idioma PK "FK -> IDIOMA"
        TEXT descripcion
        TEXT ayuda
    }

    DESTINO {
        INTEGER id_destino PK
        INTEGER id_opcion FK "UNIQUE: una ruta predeterminada por opcion"
        INTEGER id_escena_destino FK
    }

    CONDICION {
        INTEGER id_condicion PK
        TEXT codigo
        TEXT nombre
        TEXT tipo_dato "NUMERICO, TEXTO o REPUTACION"
        TEXT descripcion
    }

    OPCION_CONDICION {
        INTEGER id_opcion PK "FK -> OPCION"
        INTEGER id_condicion PK "FK -> CONDICION"
        TEXT operador "=, !=, >, >=, <, <="
        REAL valor_numerico
        TEXT valor_texto
        INTEGER id_reputacion FK "NULL salvo condicion de reputacion"
    }

    EFECTO {
        INTEGER id_efecto PK
        INTEGER id_tipo_efecto FK
        INTEGER id_condicion FK "NULL si no modifica una condicion"
        INTEGER id_objeto FK "NULL si no afecta a un objeto"
        INTEGER id_reputacion FK "NULL salvo cambio de reputacion"
        TEXT operacion
        REAL valor_numerico
        INTEGER cantidad
    }

    OPCION_EFECTO {
        INTEGER id_opcion PK "FK -> OPCION"
        INTEGER id_efecto PK "FK -> EFECTO"
        INTEGER orden_aplicacion
    }

    TIPO_EFECTO {
        INTEGER id_tipo_efecto PK
        TEXT codigo
        TEXT nombre
    }

    PERSONAJE {
        INTEGER id_personaje PK
        TEXT nombre
        TEXT genero
        TEXT caracteristica_principal
    }

    PERSONAJE_CONDICION {
        INTEGER id_personaje PK "FK -> PERSONAJE"
        INTEGER id_condicion PK "FK -> CONDICION"
        REAL valor_numerico
        TEXT valor_texto
        INTEGER id_reputacion FK "NULL salvo condicion de reputacion"
    }

    REPUTACION {
        INTEGER id_reputacion PK
        TEXT codigo
        TEXT nombre
        TEXT descripcion
    }

    OBJETO {
        INTEGER id_objeto PK
        TEXT codigo
        TEXT nombre
        TEXT descripcion
    }

    OPCION_OBJETO {
        INTEGER id_opcion PK "FK -> OPCION"
        INTEGER id_objeto PK "FK -> OBJETO"
        TEXT accion "REQUERIR, RECOGER, USAR o CONSUMIR"
        INTEGER cantidad
    }

    INVENTARIO {
        INTEGER id_personaje PK "FK -> PERSONAJE"
        INTEGER id_objeto PK "FK -> OBJETO"
        INTEGER cantidad
    }

    DIFICULTAD {
        INTEGER id_dificultad PK
        TEXT codigo
        TEXT nombre
        TEXT descripcion
    }

    IDIOMA {
        INTEGER id_idioma PK
        TEXT codigo
        TEXT nombre
    }

    PARTIDA ||--|| PERSONAJE : tiene
    DIFICULTAD ||--o{ PARTIDA : determina
    ESCENA ||--o{ PARTIDA : escena_actual

    PARTIDA ||--o{ HISTORIAL : contiene
    ESCENA ||--o{ HISTORIAL : escena_visitada
    OPCION o|--o{ HISTORIAL : opcion_elegida

    TIPO_ESCENA ||--o{ ESCENA : clasifica
    ESCENA ||--o{ ESCENA_TEXTO : tiene_textos
    IDIOMA ||--o{ ESCENA_TEXTO : idioma

    ESCENA ||--o{ OPCION : ofrece
    OPCION ||--o{ OPCION_TEXTO : tiene_textos
    IDIOMA ||--o{ OPCION_TEXTO : idioma
    OPCION ||--|| DESTINO : conduce_a
    ESCENA ||--o{ DESTINO : escena_destino

    OPCION ||--o{ OPCION_CONDICION : exige
    CONDICION ||--o{ OPCION_CONDICION : se_evalua
    OPCION ||--o{ OPCION_EFECTO : provoca
    EFECTO ||--o{ OPCION_EFECTO : se_aplica
    TIPO_EFECTO ||--o{ EFECTO : clasifica

    CONDICION ||--o{ PERSONAJE_CONDICION : estado_actual
    PERSONAJE ||--o{ PERSONAJE_CONDICION : posee_estados
    REPUTACION o|--o{ PERSONAJE_CONDICION : nivel_actual
    REPUTACION o|--o{ OPCION_CONDICION : nivel_exigido
    REPUTACION o|--o{ EFECTO : nivel_resultante
    CONDICION o|--o{ EFECTO : condicion_modificada
    OBJETO o|--o{ EFECTO : objeto_afectado

    OPCION ||--o{ OPCION_OBJETO : relaciona
    OBJETO ||--o{ OPCION_OBJETO : aparece_o_se_usa
    PERSONAJE ||--o{ INVENTARIO : tiene
    OBJETO ||--o{ INVENTARIO : se_guarda

```