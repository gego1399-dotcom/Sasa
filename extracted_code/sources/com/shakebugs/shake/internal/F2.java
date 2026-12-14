package com.shakebugs.shake.internal;

/* loaded from: classes4.dex */
public final class F2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40085a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2801w f40086b;

    public /* synthetic */ F2(C2801w c2801w, int i10) {
        this.f40085a = i10;
        this.f40086b = c2801w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f40085a) {
            case 0:
                String a2 = C2762l1.a();
                C2801w c2801w = this.f40086b;
                c2801w.d(a2);
                c2801w.a(a2);
                c2801w.c(a2);
                break;
            default:
                String a10 = C2762l1.a();
                C2801w c2801w2 = this.f40086b;
                c2801w2.b(a10);
                c2801w2.e(a10);
                c2801w2.f(a10);
                break;
        }
    }
}
