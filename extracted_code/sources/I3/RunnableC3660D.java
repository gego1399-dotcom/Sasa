package i3;

import C2.P;
import I2.C0486d;
import I2.I;
import K2.C0557w;
import c3.C1550C;

/* renamed from: i3.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3660D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0557w f46683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0486d f46684c;

    public /* synthetic */ RunnableC3660D(C0557w c0557w, C0486d c0486d, int i10) {
        this.f46682a = i10;
        this.f46683b = c0557w;
        this.f46684c = c0486d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46682a) {
            case 0:
                C0557w c0557w = this.f46683b;
                C0486d c0486d = this.f46684c;
                I2.C c2 = c0557w.f9056b;
                String str = P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1015, new J2.c(k10, c0486d, 21));
                break;
            default:
                C0557w c0557w2 = this.f46683b;
                C0486d c0486d2 = this.f46684c;
                synchronized (c0486d2) {
                }
                I2.C c4 = c0557w2.f9056b;
                String str2 = P.f2293a;
                I i10 = c4.f6940a;
                J2.d dVar2 = i10.f7011t;
                J2.a h6 = dVar2.h((C1550C) dVar2.f8147d.f56810e);
                dVar2.l(h6, 1020, new Ch.d(h6, (Object) c0486d2, 17));
                i10.f6975W = null;
                break;
        }
    }
}
