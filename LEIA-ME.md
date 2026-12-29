# Seguraí: projeto para iPhone e Android

## O que precisa
Node.js 22+, Android Studio e, para iPhone, um Mac com Xcode. Não há servidor nem custo de IA.

## 1. Abrir o app
    npm install
    npx cap sync
    npx cap open ios      # ou: npx cap open android

## 2. Publicar a política de privacidade (GitHub Pages)
1. Crie um repositório público novo, por exemplo `segurai-privacidade`.
2. Envie o arquivo `docs/index.html` para a raiz (Add file > Upload files).
3. Settings > Pages > Deploy from a branch > main / (root) > Save.
4. O link será `https://SEU-USUARIO.github.io/segurai-privacidade/`. Use-o nas lojas.

Faça a revisão jurídica e tire o aviso de rascunho antes de divulgar o link.

## 3. Antes de enviar às lojas
- [ ] Testar em aparelhos reais, inclusive a notificação
- [ ] Capturas de tela e textos das lojas
- [ ] Faixa etária
- [ ] Trocar o appId `br.com.grupomova.segurai`, se quiser (não dá para mudar depois de publicar)
