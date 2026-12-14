package V2;

import C2.P;
import F2.D;
import android.net.Uri;
import c3.C1575t;

/* loaded from: classes3.dex */
public final class v extends C2.z {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ G2.f f16533h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F2.l f16534i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ B f16535j;

    public v(B b7, G2.f fVar, F2.l lVar) {
        this.f16535j = b7;
        this.f16533h = fVar;
        this.f16534i = lVar;
    }

    @Override // C2.z
    public final Object c() {
        g3.r rVar = this.f16535j.f16434d;
        G2.f fVar = this.f16533h;
        D d7 = new D(fVar);
        C1575t.f23512b.getAndIncrement();
        d7.f4792b = 0L;
        F2.j jVar = new F2.j(d7, this.f16534i);
        try {
            jVar.a();
            Uri uri = fVar.f5485i;
            uri.getClass();
            Object k10 = rVar.k(uri, jVar);
            P.h(jVar);
            k10.getClass();
            return (q) k10;
        } catch (Throwable th2) {
            P.h(jVar);
            throw th2;
        }
    }
}
