package com.incognia.internal;

import android.telephony.PhoneStateListener;

/* loaded from: classes.dex */
public final class mNr extends PhoneStateListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G5G f37690b;

    public mNr(G5G g5g) {
        this.f37690b = g5g;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i10, String str) {
        this.f37690b.b(i10);
    }
}
