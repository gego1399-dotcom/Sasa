package jb;

import h1.AbstractC3533l;
import ve.C5056a;

/* loaded from: classes3.dex */
public final class f implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final f f49981a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f49982b = new se.c("currentCacheSizeBytes", AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f49983c = new se.c("maxCacheSizeBytes", AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(2))));

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        mb.f fVar = (mb.f) obj;
        se.e eVar = (se.e) obj2;
        eVar.d(f49982b, fVar.f51770a);
        eVar.d(f49983c, fVar.f51771b);
    }
}
