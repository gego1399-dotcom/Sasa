package K2;

import I2.C0486d;
import c3.C1550C;
import com.adjust.sdk.network.ErrorCodes;

/* renamed from: K2.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0552q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0557w f9035b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0486d f9036c;

    public /* synthetic */ RunnableC0552q(C0557w c0557w, C0486d c0486d, int i10) {
        this.f9034a = i10;
        this.f9035b = c0557w;
        this.f9036c = c0486d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9034a) {
            case 0:
                C0557w c0557w = this.f9035b;
                C0486d c0486d = this.f9036c;
                synchronized (c0486d) {
                }
                I2.C c2 = c0557w.f9056b;
                String str = C2.P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a h6 = dVar.h((C1550C) dVar.f8147d.f56810e);
                dVar.l(h6, 1013, new J2.c(h6, c0486d, 17));
                break;
            default:
                C0557w c0557w2 = this.f9035b;
                C0486d c0486d2 = this.f9036c;
                I2.C c4 = c0557w2.f9056b;
                String str2 = C2.P.f2293a;
                J2.d dVar2 = c4.f6940a.f7011t;
                J2.a k10 = dVar2.k();
                dVar2.l(k10, ErrorCodes.IO_EXCEPTION, new J2.c(k10, c0486d2, 14));
                break;
        }
    }
}
