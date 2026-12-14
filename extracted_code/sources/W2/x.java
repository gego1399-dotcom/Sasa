package W2;

import C2.P;
import android.net.Uri;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.InterfaceC1548A;
import c3.i0;
import java.util.ArrayList;
import javax.net.SocketFactory;
import z2.AbstractC5399z;
import z2.C5395v;
import z2.C5398y;
import z2.Q;

/* loaded from: classes3.dex */
public final class x extends AbstractC1557a {

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC1027d f17440h;

    /* renamed from: i, reason: collision with root package name */
    public final String f17441i = "AndroidXMedia3/1.9.2";

    /* renamed from: j, reason: collision with root package name */
    public final Uri f17442j;

    /* renamed from: k, reason: collision with root package name */
    public final SocketFactory f17443k;

    /* renamed from: l, reason: collision with root package name */
    public long f17444l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17445o;

    /* renamed from: p, reason: collision with root package name */
    public C5398y f17446p;

    static {
        AbstractC5399z.a("media3.exoplayer.rtsp");
    }

    public x(C5398y c5398y, InterfaceC1027d interfaceC1027d, SocketFactory socketFactory) {
        this.f17446p = c5398y;
        this.f17440h = interfaceC1027d;
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        String scheme = uri.getScheme();
        if (scheme != null && za.f.O("rtspt", scheme)) {
            uri = Uri.parse("rtsp" + uri.toString().substring(5));
        }
        this.f17442j = uri;
        this.f17443k = socketFactory;
        this.f17444l = -9223372036854775807L;
        this.f17445o = true;
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        return new t(bVar, this.f17440h, this.f17442j, new o(1, this), this.f17441i, this.f17443k);
    }

    @Override // c3.AbstractC1557a
    public final synchronized C5398y i() {
        return this.f17446p;
    }

    @Override // c3.AbstractC1557a
    public final void k() {
    }

    @Override // c3.AbstractC1557a
    public final void m(F2.F f6) {
        x();
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        t tVar = (t) interfaceC1548A;
        ArrayList arrayList = tVar.f17425e;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            s sVar = (s) arrayList.get(i10);
            if (!sVar.f17419e) {
                sVar.f17416b.e(null);
                sVar.f17417c.D();
                sVar.f17419e = true;
            }
        }
        P.h(tVar.f17424d);
        tVar.f17436r = true;
    }

    @Override // c3.AbstractC1557a
    public final void s() {
    }

    @Override // c3.AbstractC1557a
    public final synchronized void w(C5398y c5398y) {
        this.f17446p = c5398y;
    }

    public final void x() {
        Q i0Var = new i0(this.f17444l, this.m, this.n, i());
        if (this.f17445o) {
            i0Var = new u(i0Var);
        }
        n(i0Var);
    }
}
