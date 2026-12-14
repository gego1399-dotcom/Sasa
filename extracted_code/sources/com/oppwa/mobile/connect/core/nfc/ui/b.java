package com.oppwa.mobile.connect.core.nfc.ui;

import android.content.DialogInterface;
import com.shakebugs.shake.internal.AbstractC2791t;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39470a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39471b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f39470a = i10;
        this.f39471b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f39470a) {
            case 0:
                ((NfcCardReaderActivity) this.f39471b).a(dialogInterface);
                break;
            default:
                AbstractC2791t.a((AbstractC2791t) this.f39471b, dialogInterface);
                break;
        }
    }
}
