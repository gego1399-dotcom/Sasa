package jb;

import com.huawei.hms.flutter.map.constants.Param;
import h1.AbstractC3533l;
import ve.C5056a;

/* loaded from: classes3.dex */
public final class c implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f49974a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f49975b = new se.c("eventsDroppedCount", AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f49976c = new se.c(Param.REASON, AbstractC3533l.n(AbstractC3533l.m(ve.e.class, new C5056a(3))));

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        mb.d dVar = (mb.d) obj;
        se.e eVar = (se.e) obj2;
        eVar.d(f49975b, dVar.f51765a);
        eVar.f(f49976c, dVar.f51766b);
    }
}
