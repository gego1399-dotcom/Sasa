package A;

import B.C0;
import B.I0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: A.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0045n extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f160c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4557b f161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f164g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f165h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f166i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045n(B.S s6, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, int i10) {
        super(2);
        this.f162e = s6;
        this.f163f = interfaceC4837r;
        this.f164g = e0Var;
        this.f165h = f0Var;
        this.f166i = str;
        this.f161d = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f160c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                Function1 function1 = (Function1) this.f164g;
                C0055y c0055y = (C0055y) this.f165h;
                I0 i02 = (I0) this.f162e;
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    Object K5 = c3507s.K();
                    Object obj3 = C3498n.f45850a;
                    if (K5 == obj3) {
                        K5 = (S) function1.invoke(c0055y);
                        c3507s.g0(K5);
                    }
                    S s6 = (S) K5;
                    C0 f6 = i02.f();
                    InterfaceC3475b0 interfaceC3475b0 = i02.f1018d;
                    Object a2 = f6.a();
                    Object obj4 = this.f163f;
                    boolean g8 = c3507s.g(Intrinsics.areEqual(a2, obj4));
                    Object K9 = c3507s.K();
                    if (g8 || K9 == obj3) {
                        K9 = Intrinsics.areEqual(i02.f().a(), obj4) ? f0.f127b : ((S) function1.invoke(c0055y)).f67b;
                        c3507s.g0(K9);
                    }
                    f0 f0Var = (f0) K9;
                    Object K10 = c3507s.K();
                    if (K10 == obj3) {
                        K10 = new C0051u(Intrinsics.areEqual(obj4, ((H0) interfaceC3475b0).getValue()));
                        c3507s.g0(K10);
                    }
                    C0051u c0051u = (C0051u) K10;
                    e0 e0Var = s6.f66a;
                    boolean h6 = c3507s.h(s6);
                    Object K11 = c3507s.K();
                    if (h6 || K11 == obj3) {
                        K11 = new C0039h(0, s6);
                        c3507s.g0(K11);
                    }
                    InterfaceC4837r b7 = androidx.compose.ui.layout.a.b((Kj.n) K11);
                    ((H0) c0051u.f202a).setValue(Boolean.valueOf(Intrinsics.areEqual(obj4, ((H0) interfaceC3475b0).getValue())));
                    InterfaceC4837r d7 = b7.d(c0051u);
                    I0 i03 = (I0) this.f162e;
                    boolean h10 = c3507s.h(obj4);
                    Object K12 = c3507s.K();
                    if (h10 || K12 == obj3) {
                        K12 = new C0040i(0, obj4);
                        c3507s.g0(K12);
                    }
                    Function1 function12 = (Function1) K12;
                    boolean f10 = c3507s.f(f0Var);
                    Object K13 = c3507s.K();
                    if (f10 || K13 == obj3) {
                        K13 = new C0041j(0, f0Var);
                        c3507s.g0(K13);
                    }
                    androidx.compose.animation.b.a(i03, function12, d7, e0Var, f0Var, (Function2) K13, p0.h.d(-143346359, new C0044m((SnapshotStateList) this.f166i, obj4, c0055y, this.f161d), c3507s), c3507s, 12582912);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                ((Number) obj2).intValue();
                androidx.compose.animation.b.b((B.S) this.f162e, (InterfaceC4837r) this.f163f, (e0) this.f164g, (f0) this.f165h, (String) this.f166i, this.f161d, (InterfaceC3500o) obj, C3474b.t(1572871));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045n(I0 i02, Object obj, Function1 function1, C0055y c0055y, SnapshotStateList snapshotStateList, C4557b c4557b) {
        super(2);
        this.f162e = i02;
        this.f163f = obj;
        this.f164g = function1;
        this.f165h = c0055y;
        this.f166i = snapshotStateList;
        this.f161d = c4557b;
    }
}
