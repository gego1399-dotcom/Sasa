package com.oppwa.mobile.connect.core.nfc.ui;

import android.content.Context;
import android.content.Intent;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;

/* loaded from: classes4.dex */
public class NfcCardReaderActivityResultContract extends j.b {
    @Override // j.b
    public Intent createIntent(Context context, Void r32) {
        return new Intent(context, (Class<?>) NfcCardReaderActivity.class);
    }

    @Override // j.b
    public CardDetails parseResult(int i10, Intent intent) {
        if (intent != null) {
            return (CardDetails) intent.getParcelableExtra("com.oppwa.mobile.connect.core.nfc.ui.EXTRA_CARD_DETAILS");
        }
        return null;
    }
}
