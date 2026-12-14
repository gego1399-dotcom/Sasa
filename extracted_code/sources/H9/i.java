package H9;

import I.AbstractC0467j;
import I.C0460c;
import I.C0465h;
import I.g0;
import I.i0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.foundation.layout.FillElement;
import b9.C1483C;
import d9.C2876h;
import e0.y1;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.q;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6243a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f6246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6248f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6249g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6250h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6251i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f6252j;

    public /* synthetic */ i(C2876h c2876h, c9.c cVar, boolean z5, Function0 function0, C1483C c1483c, C1483C c1483c2, C1483C c1483c3, boolean z6, Function1 function1, int i10) {
        this.f6247e = c2876h;
        this.f6248f = cVar;
        this.f6244b = z5;
        this.f6249g = function0;
        this.f6250h = c1483c;
        this.f6251i = c1483c2;
        this.f6252j = c1483c3;
        this.f6245c = z6;
        this.f6246d = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i iVar = this;
        int i10 = iVar.f6243a;
        Object obj3 = iVar.f6252j;
        Object obj4 = iVar.f6251i;
        Object obj5 = iVar.f6250h;
        Object obj6 = iVar.f6249g;
        Object obj7 = iVar.f6248f;
        Object obj8 = iVar.f6247e;
        switch (i10) {
            case 0:
                List list = (List) obj8;
                Z9.h hVar = (Z9.h) obj6;
                Function2 function2 = (Function2) obj5;
                y1 y1Var = (y1) obj4;
                O.f fVar = (O.f) obj3;
                List list2 = (List) obj7;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                boolean z5 = false;
                Object[] objArr = 0;
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
                    C0460c c0460c = AbstractC0467j.f6825a;
                    i0 a2 = g0.a(new C0465h(6, true, new Aj.c(5, objArr == true ? 1 : 0)), C4822c.f54980j, c3507s, 6);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
                    C0876k c0876k = InterfaceC0877l.f14859d0;
                    c0876k.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C0872i d7 = q.d(c0876k, c3507s, a2, c3507s, l10);
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        s.b(hashCode, c3507s, hashCode, d7);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    c3507s.W(-1455152346);
                    int size = list.size();
                    int i11 = 0;
                    while (i11 < size) {
                        int i12 = i11 + 1;
                        int i13 = size;
                        String valueOf = ((Number) list.get(i11)).intValue() == -1 ? "" : String.valueOf(((Number) list.get(i11)).intValue());
                        Function2 function22 = function2;
                        android.support.v4.media.session.a.b(valueOf, function22, iVar.f6246d, i11, iVar.f6244b, list, iVar.f6245c, y1Var, Ol.d.N(hVar, z5), fVar, list2, androidx.compose.ui.platform.a.a(C4834o.f54997a, "rm_otp_code_input_" + i12), c3507s, 6);
                        z5 = z5;
                        function2 = function22;
                        size = i13;
                        i11 = i12;
                        iVar = this;
                    }
                    c3507s.p(z5);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC5192a.c((C2876h) obj8, (c9.c) obj7, iVar.f6244b, (Function0) obj6, (C1483C) obj5, (C1483C) obj4, (C1483C) obj3, iVar.f6245c, iVar.f6246d, (InterfaceC3500o) obj, C3474b.t(49));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ i(List list, Z9.h hVar, Function2 function2, Function1 function1, boolean z5, boolean z6, y1 y1Var, O.f fVar, List list2) {
        this.f6247e = list;
        this.f6249g = hVar;
        this.f6250h = function2;
        this.f6246d = function1;
        this.f6244b = z5;
        this.f6245c = z6;
        this.f6251i = y1Var;
        this.f6252j = fVar;
        this.f6248f = list2;
    }
}
