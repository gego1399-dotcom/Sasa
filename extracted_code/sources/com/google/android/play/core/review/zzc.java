package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import tc.C4874j;

/* loaded from: classes3.dex */
final class zzc extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4874j f31509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(Handler handler, C4874j c4874j) {
        super(handler);
        this.f31509a = c4874j;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f31509a.d(null);
    }
}
