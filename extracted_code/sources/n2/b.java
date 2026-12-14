package N2;

import C2.z;
import C3.g;
import E6.v;
import G2.f;
import H3.k;
import M2.j;
import M2.m;
import d3.C2854e;
import d3.C2861l;
import hd.J;
import k3.n;

/* loaded from: classes3.dex */
public final class b extends z {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f10496h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10497i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f10498j;

    public b(f fVar, int i10, m mVar) {
        this.f10496h = fVar;
        this.f10497i = i10;
        this.f10498j = mVar;
    }

    @Override // C2.z
    public final Object c() {
        m mVar = this.f10498j;
        J j10 = mVar.f10111b;
        j jVar = mVar.f10114e;
        if (jVar == null) {
            return null;
        }
        androidx.media3.common.b bVar = mVar.f10110a;
        String str = bVar.m;
        v vVar = k.f6149a0;
        n nVar = (str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new E3.n(vVar, 32) : new g(vVar, 2);
        C2854e c2854e = new C2854e(nVar, this.f10497i, bVar);
        try {
            jVar.getClass();
            j d7 = mVar.d();
            if (d7 != null) {
                j a2 = jVar.a(d7, ((M2.b) j10.get(0)).f10059a);
                f fVar = this.f10496h;
                if (a2 == null) {
                    new C2861l(fVar, io.sentry.config.a.t(mVar, ((M2.b) j10.get(0)).f10059a, jVar, 0), mVar.f10110a, 0, null, c2854e).b();
                } else {
                    d7 = a2;
                }
                new C2861l(fVar, io.sentry.config.a.t(mVar, ((M2.b) j10.get(0)).f10059a, d7, 0), mVar.f10110a, 0, null, c2854e).b();
            }
            nVar.release();
            return c2854e.a();
        } catch (Throwable th2) {
            c2854e.f41754a.release();
            throw th2;
        }
    }
}
