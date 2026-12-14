package org.chromium.net.impl;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUrlRequest f53628b;

    public /* synthetic */ g(JavaUrlRequest javaUrlRequest, int i10) {
        this.f53627a = i10;
        this.f53628b = javaUrlRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53627a) {
            case 0:
                this.f53628b.lambda$fireDisconnect$13();
                break;
            case 1:
                this.f53628b.lambda$start$2();
                break;
            case 2:
                this.f53628b.lambda$closeResponseChannel$14();
                break;
            default:
                this.f53628b.lambda$enterUserErrorState$3();
                break;
        }
    }
}
