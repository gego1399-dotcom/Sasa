package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import android.os.Build;

/* loaded from: classes3.dex */
public final class P2 implements Y2 {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f31910a;

    public P2(ContentResolver contentResolver) {
        this.f31910a = contentResolver;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final V2 a(Exception exc) {
        int i10 = Build.VERSION.SDK_INT;
        Z1 w6 = C2376a2.w();
        w6.b();
        ((C2376a2) w6.f31925b).y(16);
        int i11 = i10 > 34 ? 59 : 58;
        w6.b();
        ((C2376a2) w6.f31925b).z(i11);
        return AbstractC2550t6.p(this, (C2376a2) w6.e());
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final int b() {
        return 17;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final C2557u4 c(C2501o1 c2501o1) {
        return new C2557u4(new S7.f(this, null, 5));
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final boolean d() {
        return true;
    }
}
