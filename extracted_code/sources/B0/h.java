package B0;

import y.AbstractC5272o;
import y.z;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final z f1366a;

    static {
        q qVar = d.f1341e;
        int i10 = qVar.f1336c;
        e eVar = new e(qVar, qVar, 1);
        int i11 = qVar.f1336c;
        l lVar = d.f1357x;
        int i12 = (lVar.f1336c << 6) | i11;
        g gVar = new g(qVar, lVar, 0);
        int i13 = (i11 << 6) | lVar.f1336c;
        g gVar2 = new g(lVar, qVar, 0);
        z zVar = AbstractC5272o.f57939a;
        z zVar2 = new z();
        zVar2.h(i10 | (i10 << 6), eVar);
        zVar2.h(i12, gVar);
        zVar2.h(i13, gVar2);
        f1366a = zVar2;
    }
}
