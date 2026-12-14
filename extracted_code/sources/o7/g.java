package O7;

import O9.j;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.DisplayCvvConfiguration;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.ui.model.CardScheme;
import gl.InterfaceC3447i;
import gl.a0;
import gl.j0;
import gl.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public final Lazy f11185A;

    /* renamed from: B, reason: collision with root package name */
    public final Lazy f11186B;

    /* renamed from: a, reason: collision with root package name */
    public final U9.a f11187a;

    /* renamed from: b, reason: collision with root package name */
    public final U9.b f11188b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f11189c;

    /* renamed from: d, reason: collision with root package name */
    public final l0 f11190d = a0.c("");

    /* renamed from: e, reason: collision with root package name */
    public final l0 f11191e = a0.c("");

    /* renamed from: f, reason: collision with root package name */
    public final l0 f11192f = a0.c(CardScheme.UNKNOWN);

    /* renamed from: g, reason: collision with root package name */
    public final l0 f11193g = a0.c(CardScheme.CARTES_BANCAIRES);

    /* renamed from: h, reason: collision with root package name */
    public final l0 f11194h = a0.c(null);

    /* renamed from: i, reason: collision with root package name */
    public final l0 f11195i = a0.c(null);

    /* renamed from: j, reason: collision with root package name */
    public final l0 f11196j = a0.c("");

    /* renamed from: k, reason: collision with root package name */
    public final l0 f11197k;

    /* renamed from: l, reason: collision with root package name */
    public final l0 f11198l;
    public final l0 m;
    public final l0 n;

    /* renamed from: o, reason: collision with root package name */
    public final l0 f11199o;

    /* renamed from: p, reason: collision with root package name */
    public final l0 f11200p;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f11201q;

    /* renamed from: r, reason: collision with root package name */
    public final l0 f11202r;

    /* renamed from: s, reason: collision with root package name */
    public final l0 f11203s;

    /* renamed from: t, reason: collision with root package name */
    public final l0 f11204t;
    public final l0 u;

    /* renamed from: v, reason: collision with root package name */
    public final l0 f11205v;

    /* renamed from: w, reason: collision with root package name */
    public final l0 f11206w;

    /* renamed from: x, reason: collision with root package name */
    public final l0 f11207x;

    /* renamed from: y, reason: collision with root package name */
    public final l0 f11208y;

    /* renamed from: z, reason: collision with root package name */
    public final Lazy f11209z;

    public g(boolean z5, String str, U9.a aVar, U9.b bVar, j0 j0Var) {
        this.f11187a = aVar;
        this.f11188b = bVar;
        this.f11189c = j0Var;
        this.f11197k = a0.c(str);
        Boolean bool = Boolean.FALSE;
        this.f11198l = a0.c(bool);
        this.m = a0.c(bool);
        this.n = a0.c(bool);
        this.f11199o = a0.c(bool);
        this.f11200p = a0.c(bool);
        this.f11201q = a0.c(bool);
        this.f11202r = a0.c(Boolean.valueOf(z5));
        this.f11203s = a0.c(bool);
        this.f11204t = a0.c(Boolean.TRUE);
        this.u = a0.c("save_card_unchecked");
        this.f11205v = a0.c(null);
        this.f11206w = a0.c(bool);
        this.f11207x = a0.c("");
        this.f11208y = a0.c("");
        final int i10 = 0;
        this.f11209z = LazyKt.lazy(new Function0(this) { // from class: O7.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f11172b;

            {
                this.f11172b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                int i12 = 4;
                g gVar = this.f11172b;
                switch (i11) {
                    case 0:
                        l0 l0Var = gVar.f11199o;
                        l0 l0Var2 = gVar.f11202r;
                        l0 l0Var3 = gVar.n;
                        l0 l0Var4 = gVar.f11200p;
                        l0 l0Var5 = gVar.f11201q;
                        return new j(i12, new InterfaceC3447i[]{l0Var, l0Var2, l0Var3, l0Var4, l0Var5}, new m7.j(gVar, null));
                    case 1:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.f11198l, new f(gVar.u, 0), gVar.f11204t}, 1);
                    default:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.m}, 0);
                }
            }
        });
        final int i11 = 1;
        this.f11185A = LazyKt.lazy(new Function0(this) { // from class: O7.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f11172b;

            {
                this.f11172b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i11;
                int i12 = 4;
                g gVar = this.f11172b;
                switch (i112) {
                    case 0:
                        l0 l0Var = gVar.f11199o;
                        l0 l0Var2 = gVar.f11202r;
                        l0 l0Var3 = gVar.n;
                        l0 l0Var4 = gVar.f11200p;
                        l0 l0Var5 = gVar.f11201q;
                        return new j(i12, new InterfaceC3447i[]{l0Var, l0Var2, l0Var3, l0Var4, l0Var5}, new m7.j(gVar, null));
                    case 1:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.f11198l, new f(gVar.u, 0), gVar.f11204t}, 1);
                    default:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.m}, 0);
                }
            }
        });
        final int i12 = 2;
        this.f11186B = LazyKt.lazy(new Function0(this) { // from class: O7.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f11172b;

            {
                this.f11172b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i12;
                int i122 = 4;
                g gVar = this.f11172b;
                switch (i112) {
                    case 0:
                        l0 l0Var = gVar.f11199o;
                        l0 l0Var2 = gVar.f11202r;
                        l0 l0Var3 = gVar.n;
                        l0 l0Var4 = gVar.f11200p;
                        l0 l0Var5 = gVar.f11201q;
                        return new j(i122, new InterfaceC3447i[]{l0Var, l0Var2, l0Var3, l0Var4, l0Var5}, new m7.j(gVar, null));
                    case 1:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.f11198l, new f(gVar.u, 0), gVar.f11204t}, 1);
                    default:
                        return new d(new InterfaceC3447i[]{(InterfaceC3447i) gVar.f11209z.getValue(), gVar.m}, 0);
                }
            }
        });
    }

    public final DisplayCvvConfiguration a() {
        U9.a aVar = this.f11187a;
        ComponentName componentName = (ComponentName) aVar.f16187c.invoke();
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        if (Intrinsics.areEqual(componentName, companion.getCard())) {
            return aVar.f16185a;
        }
        if (Intrinsics.areEqual(componentName, companion.getRememberMe())) {
            return aVar.f16186b;
        }
        return null;
    }
}
