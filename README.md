# 🎵 Sistema de Streaming de Música

Sistema orientado a objetos desenvolvido em Java que simula uma plataforma de streaming de música com diferentes tipos de usuários, playlists, recomendações e controles de reprodução.

---

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como parte do **Checkpoint 5 / CP6** da disciplina de Programação Orientada a Objetos, com o objetivo de demonstrar o uso de:

- Interfaces
- Classes abstratas e herança
- Polimorfismo
- Organização em pacotes
- Boas práticas de código limpo (Clean Code)

---

## 🗂️ Estrutura do Projeto

```
src/
└── br/com/streaming/
    ├── servico/
    │   ├── Reproduzivel.java       # Interface para itens reproduzíveis
    │   ├── Baixavel.java           # Interface para itens baixáveis
    │   └── GeradorRecomendacoes.java # Lógica de recomendação por gênero
    ├── util/
    │   ├── FormatadorTempo.java    # Formata segundos em MM:SS ou HH:MM:SS
    │   └── Validador.java          # Valida email, nome, duração e tamanho
    ├── modelo/
    │   ├── ItemReproducao.java     # Classe abstrata base
    │   ├── Musica.java             # Implementa Reproduzivel e Baixavel
    │   ├── Playlist.java           # Coleção de músicas, implementa Reproduzivel
    │   ├── Usuario.java            # Classe abstrata de usuário
    │   ├── UsuarioFree.java        # Plano gratuito com anúncios
    │   └── UsuarioPremium.java     # Plano premium com downloads
    └── principal/
        └── StreamingMusica.java    # Classe principal com o método main
```

---

## 🧩 Diagrama de Classes (Resumo)

```
ItemReproducao (abstract)
    ├── Musica         implements Reproduzivel, Baixavel
    └── Playlist       implements Reproduzivel

Usuario (abstract)
    ├── UsuarioFree
    └── UsuarioPremium

Interfaces:
    Reproduzivel  →  reproduzir(), pausar(), parar(), isReproduzindo()
    Baixavel      →  baixar(), isBaixado(), getTamanhoMB()
```

---

## ⚙️ Funcionalidades

- **Usuário Free**: ouve músicas com anúncios, cria playlists, sem downloads
- **Usuário Premium**: ouve sem anúncios, faz downloads offline (até 500), cria playlists
- **Playlist**: adiciona/remove músicas, reproduz todas em sequência, exibe duração total
- **Recomendações**: sugere músicas baseadas no histórico de gêneros do usuário
- **Validações**: e-mail, nome, duração e tamanho de arquivo validados na entrada
- **Formatação de tempo**: exibe duração no formato `MM:SS` ou `HH:MM:SS`

---

## ▶️ Como Executar

### Pré-requisitos
- Java JDK 11 ou superior

### Compilar

```bash
# Na raiz do projeto
javac -d out -sourcepath src src/br/com/streaming/principal/StreamingMusica.java
```

### Executar

```bash
java -cp out br.com.streaming.principal.StreamingMusica
```

---

## 🖥️ Exemplo de Saída

```
===========================================
     SISTEMA DE STREAMING DE MUSICA
===========================================

Catalogo carregado com 6 musicas.

===========================================
  USUARIO FREE - Joao
===========================================

Usuario: Joao Silva (FREE)
   Email: joao@email.com
   Playlists: 0
   Musicas ouvidas: 0
   Downloads: nao disponivel no plano Free
   Anuncios exibidos: 0

>>> Joao ouve musicas (com anuncios):
[ANUNCIO #1] Assine o Premium e ouca sem anuncios!
Reproduzindo: Blinding Lights - The Weeknd (03:20)
...
```

---

## 📐 Conceitos de POO Aplicados

| Conceito | Onde foi aplicado |
|---|---|
| **Abstração** | `ItemReproducao`, `Usuario` (classes abstratas) |
| **Herança** | `Musica`, `Playlist` → `ItemReproducao` / `UsuarioFree`, `UsuarioPremium` → `Usuario` |
| **Polimorfismo** | `Reproduzivel` usado para `Musica` e `Playlist` de forma uniforme |
| **Interfaces** | `Reproduzivel`, `Baixavel` |
| **Encapsulamento** | Atributos privados com getters/setters controlados |
| **Pacotes** | Organização em `modelo`, `servico`, `util`, `principal` |

---

## 👨‍💻 Autor

Desenvolvido para fins acadêmicos — Checkpoint de Programação Orientada a Objetos.
