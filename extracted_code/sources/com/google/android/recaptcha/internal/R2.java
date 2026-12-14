package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class R2 implements Y2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31940a;

    public /* synthetic */ R2(int i10) {
        this.f31940a = i10;
    }

    public static final /* synthetic */ C2412e2 f(String str) {
        C2403d2 w6 = C2412e2.w();
        w6.g(str);
        return (C2412e2) w6.e();
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final int b() {
        switch (this.f31940a) {
            case 0:
                return 11;
            default:
                return 10;
        }
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final C2557u4 c(C2501o1 c2501o1) {
        switch (this.f31940a) {
            case 0:
                return new C2557u4(new S7.f(this, null, 6));
            default:
                return new C2557u4(new S7.f(this, null, 7));
        }
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final boolean d() {
        switch (this.f31940a) {
        }
        return true;
    }
}
