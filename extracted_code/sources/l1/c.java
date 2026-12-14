package l1;

import Kj.o;
import android.graphics.Typeface;
import dc.C2914i0;
import h1.AbstractC3530i;
import h1.C3520F;
import h1.C3531j;
import h1.InterfaceC3521G;
import h1.p;
import h1.s;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f51187a;

    public /* synthetic */ c(d dVar) {
        this.f51187a = dVar;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        d dVar = this.f51187a;
        InterfaceC3521G b7 = ((C3531j) dVar.f51192e).b((AbstractC3530i) obj, (s) obj2, ((h1.o) obj3).f46059a, ((p) obj4).f46060a);
        if (b7 instanceof C3520F) {
            Object obj5 = ((C3520F) b7).f46027a;
            Intrinsics.b(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        C2914i0 c2914i0 = new C2914i0(b7, dVar.f51197j);
        dVar.f51197j = c2914i0;
        Object obj6 = c2914i0.f42132d;
        Intrinsics.b(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
