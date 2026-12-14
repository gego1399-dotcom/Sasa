package P;

import D.C0230c;
import Rj.InterfaceC0851g;
import a0.C1067V;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class p0 implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f11912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1067V f11913b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1.w f11914c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1.q f11917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D0 f11918g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f11919h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11920i;

    public p0(Z z5, C1067V c1067v, i1.w wVar, boolean z6, boolean z10, i1.q qVar, D0 d02, Function1 function1, int i10) {
        this.f11912a = z5;
        this.f11913b = c1067v;
        this.f11914c = wVar;
        this.f11915d = z6;
        this.f11916e = z10;
        this.f11917f = qVar;
        this.f11918g = d02;
        this.f11919h = function1;
        this.f11920i = i10;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(851809892);
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (K5 == w6) {
            K5 = new a0.b0();
            c3507s.g0(K5);
        }
        a0.b0 b0Var = (a0.b0) K5;
        Object K9 = c3507s.K();
        if (K9 == w6) {
            K9 = new M();
            c3507s.g0(K9);
        }
        Function1 function1 = this.f11919h;
        int i10 = this.f11920i;
        o0 o0Var = new o0(this.f11912a, this.f11913b, this.f11914c, this.f11915d, this.f11916e, b0Var, this.f11917f, this.f11918g, (M) K9, function1, i10);
        boolean h6 = c3507s.h(o0Var);
        Object K10 = c3507s.K();
        if (h6 || K10 == w6) {
            C0230c c0230c = new C0230c(1, o0Var, o0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 3);
            c3507s.g0(c0230c);
            K10 = c0230c;
        }
        InterfaceC4837r a2 = androidx.compose.ui.input.key.a.a((Function1) ((InterfaceC0851g) K10));
        c3507s.p(false);
        return a2;
    }
}
