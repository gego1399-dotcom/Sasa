package androidx.compose.foundation.selection;

import D.X;
import G.j;
import Kj.n;
import a1.C1108h;
import c1.EnumC1547a;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f20790a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnumC1547a f20791b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f20792c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1108h f20793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f20794e;

    public c(X x10, C1108h c1108h, EnumC1547a enumC1547a, Function0 function0, boolean z5) {
        this.f20790a = x10;
        this.f20791b = enumC1547a;
        this.f20792c = z5;
        this.f20793d = c1108h;
        this.f20794e = function0;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(-1525724089);
        Object K5 = c3507s.K();
        if (K5 == C3498n.f45850a) {
            K5 = new j();
            c3507s.g0(K5);
        }
        j jVar = (j) K5;
        InterfaceC4837r d7 = androidx.compose.foundation.c.a(jVar, this.f20790a).d(new TriStateToggleableElement(this.f20791b, jVar, null, this.f20792c, this.f20793d, this.f20794e));
        c3507s.p(false);
        return d7;
    }
}
