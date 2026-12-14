package S8;

import B.C0132e;
import C3.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import mi.K0;
import si.c;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f15051a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15052b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f15053c;

    public b(String str, String str2, a aVar) {
        h hVar = new h(14, false);
        hVar.f2541c = new K0(10);
        hVar.f2540b = 10;
        Unit unit = Unit.INSTANCE;
        c cVar = new c(hVar);
        this.f15051a = str;
        this.f15052b = str2;
        this.f15053c = LazyKt.lazy(new C0132e(26, aVar, cVar));
    }
}
