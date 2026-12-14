package nh;

import android.os.Handler;
import android.os.HandlerThread;
import i3.RunnableC3658B;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f53059a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53060b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f53061c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f53062d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC3658B f53063e;

    /* renamed from: f, reason: collision with root package name */
    public f f53064f;

    public g(String str, int i10) {
        this.f53059a = str;
        this.f53060b = i10;
    }

    public final synchronized void a(RunnableC3658B runnableC3658B) {
        HandlerThread handlerThread = new HandlerThread(this.f53059a, this.f53060b);
        this.f53061c = handlerThread;
        handlerThread.start();
        this.f53062d = new Handler(this.f53061c.getLooper());
        this.f53063e = runnableC3658B;
    }
}
