<div align="center">

# clean.tv

**debloater, otimizador e controle adb via wi-fi para android tv — direto do celular, sem precisar de pc.**

![Platform](https://img.shields.io/badge/platform-android-09090b?style=flat-square&logo=android&logoColor=white)
![Capacitor](https://img.shields.io/badge/capacitor-6.x-09090b?style=flat-square&logo=capacitor&logoColor=white)
![ADB](https://img.shields.io/badge/protocol-adb%20tcp%20(dadb)-09090b?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-09090b?style=flat-square)

</div>

---

## sobre

O **clean.tv** é um aplicativo Android minimalista inspirado no *CleanMyTV* que se conecta diretamente à sua Android TV ou Google TV pela rede Wi-Fi usando sockets TCP nativos (`dadb`). Sem cabos, sem servidor intermediário e sem depender de computador.

## funcionalidades

- **conexão adb direta via wi-fi:** geração e armazenamento automático de chaves RSA direto no celular.
- **debloater (cleanmytv):** lista curada de apps pré-instalados (Google TV, Xiaomi, TCL e parceiros) com classificação de segurança e desativação em lote.
- **ações de 1 clique:** limpeza profunda de cache (`pm trim-caches`), aceleração de animações (`0.5x`), ativação do AdGuard DNS e reboot limpo.
- **otimização de sistema:** controle de escalas de animação, DNS Privado (AdGuard, Cloudflare, Quad9) e encerramento de processos em segundo plano.
- **controle remoto + teclado:** D-pad completo, volume, envio de texto longo direto para a TV e abertura instantânea de links.
- **terminal adb shell:** console interativo para executar qualquer comando personalizado.

## como preparar sua tv

1. Na sua Android TV / Google TV, vá em **Configurações → Sistema → Sobre**.
2. Clique **7 vezes** em **Número da versão (Build)** até ativar as *Opções do desenvolvedor*.
3. Volte e abra **Opções do desenvolvedor**.
4. Ative **Depuração USB** e/ou **Depuração de rede (Wi-Fi)**.
5. Anote o endereço **IP** da TV em *Configurações → Rede e Internet*.
6. Abra o **clean.tv** no celular, digite o IP, toque em **conectar** e aceite o popup de autorização na tela da TV.

## como gerar o apk (sem pc)

Este repositório usa **GitHub Actions** para compilar o APK automaticamente na nuvem:

1. Faça um fork ou suba os arquivos deste repositório para sua conta no GitHub.
2. Acesse a aba **Actions** do repositório.
3. Clique no workflow **Build Android APK** (ou acione manualmente em **Run workflow**).
4. Ao finalizar (~3 minutos), role até **Artifacts** e baixe o arquivo **`clean-tv-apk`**.
5. Extraia o `.zip` no celular e instale o `app-debug.apk`.

## arquitetura

```text
www/index.html        → interface web (html/css/js dark minimalista)
native/AdbPlugin.java → ponte nativa capacitor usando dev.mobile:dadb
.github/workflows/    → build automático do apk via gradle na nuvem
