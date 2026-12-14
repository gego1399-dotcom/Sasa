package K2;

import c3.C1550C;
import com.adjust.sdk.network.ErrorCodes;
import hd.AbstractC3588u;

/* loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9037a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9038b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9039c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9041e;

    public /* synthetic */ r(Object obj, int i10, long j10, long j11, int i11) {
        this.f9037a = i11;
        this.f9041e = obj;
        this.f9038b = i10;
        this.f9039c = j10;
        this.f9040d = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f9037a;
        Object obj = this.f9041e;
        switch (i10) {
            case 0:
                I2.C c2 = ((C0557w) obj).f9056b;
                String str = C2.P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1011, new J2.c(k10, this.f9038b, this.f9039c, this.f9040d));
                break;
            default:
                J2.d dVar2 = ((g3.c) obj).f45137b;
                vd.l lVar = dVar2.f8147d;
                J2.a h6 = dVar2.h(((hd.J) lVar.f56807b).isEmpty() ? null : (C1550C) AbstractC3588u.i((hd.J) lVar.f56807b));
                dVar2.l(h6, ErrorCodes.SSL_HANDSHAKE_EXCEPTION, new H3.n(h6, this.f9038b, this.f9039c, this.f9040d));
                break;
        }
    }
}
