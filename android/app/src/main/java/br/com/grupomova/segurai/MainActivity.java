package br.com.grupomova.segurai;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Só trata o compartilhamento na primeira abertura, não ao recriar a tela
        if (savedInstanceState == null) fromShare(getIntent());
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        fromShare(intent);
        super.onNewIntent(intent);
    }

    // Transforma "Compartilhar > Seguraí" em um endereço que o app entende
    private void fromShare(Intent intent) {
        if (intent == null || !Intent.ACTION_SEND.equals(intent.getAction())) return;
        String text = intent.getStringExtra(Intent.EXTRA_TEXT);
        if (text == null) return;
        String subject = intent.getStringExtra(Intent.EXTRA_SUBJECT);
        if (subject != null && !text.contains(subject)) text = subject + " " + text;
        intent.setAction(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("segurai://novo?texto=" + Uri.encode(text)));
    }
}
