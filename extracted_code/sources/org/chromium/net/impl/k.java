package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUrlRequest f53641b;

    public /* synthetic */ k(JavaUrlRequest javaUrlRequest, int i10) {
        this.f53640a = i10;
        this.f53641b = javaUrlRequest;
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run */
    public final void mo79run() {
        switch (this.f53640a) {
            case 0:
                this.f53641b.lambda$fireOpenConnection$7();
                break;
            default:
                this.f53641b.lambda$fireGetHeaders$4();
                break;
        }
    }
}
