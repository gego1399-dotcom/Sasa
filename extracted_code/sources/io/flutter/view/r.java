package io.flutter.view;

import android.view.Choreographer;

/* loaded from: classes.dex */
public final class r implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public long f47618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f47619b;

    public r(s sVar, long j10) {
        this.f47619b = sVar;
        this.f47618a = j10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        long nanoTime = System.nanoTime() - j10;
        long j11 = nanoTime < 0 ? 0L : nanoTime;
        s sVar = this.f47619b;
        sVar.f47623b.onVsync(j11, sVar.f47622a, this.f47618a);
        sVar.f47624c = this;
    }
}
