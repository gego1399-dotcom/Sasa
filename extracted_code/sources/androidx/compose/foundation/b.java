package androidx.compose.foundation;

import D.X;
import G.j;
import Kj.n;
import a1.C1108h;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f20693a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20694b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1108h f20695c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f20696d;

    public b(X x10, boolean z5, C1108h c1108h, Function0 function0) {
        this.f20693a = x10;
        this.f20694b = z5;
        this.f20695c = c1108h;
        this.f20696d = function0;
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
        InterfaceC4837r d7 = c.a(jVar, this.f20693a).d(new ClickableElement(jVar, null, false, this.f20694b, null, this.f20695c, this.f20696d));
        c3507s.p(false);
        return d7;
    }
}
