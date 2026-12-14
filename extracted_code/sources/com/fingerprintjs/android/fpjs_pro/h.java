package com.fingerprintjs.android.fpjs_pro;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/h;", "Ljava/lang/Exception;", "Lkotlin/Exception;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class h extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final Error f26911a;

    public h(Error error) {
        super(error.f26870b);
        this.f26911a = error;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        Error error = this.f26911a;
        String v10 = kotlin.jvm.internal.w.f50902a.b(error.getClass()).v();
        String str = error.f26869a;
        return A.B.q(j0.f.p("FingerprintException(type=", v10, ", requestId=", str, ", description="), error.f26870b, ")");
    }
}
