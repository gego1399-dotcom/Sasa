package jb;

import h1.AbstractC3533l;
import ve.C5056a;

/* loaded from: classes3.dex */
public final class g implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final g f49984a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f49985b = new se.c("startMs", AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f49986c = new se.c("endMs", AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(2))));

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        mb.g gVar = (mb.g) obj;
        se.e eVar = (se.e) obj2;
        eVar.d(f49985b, gVar.f51772a);
        eVar.d(f49986c, gVar.f51773b);
    }
}
