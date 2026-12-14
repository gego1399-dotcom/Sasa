package I;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.rememberme.di.DiComponent;
import f7.C3280a;
import h0.O0;
import h7.C3553a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p0.C4557b;
import u8.C4910c;

/* renamed from: I.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0473p implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6861c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6864f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6865g;

    public /* synthetic */ C0473p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10) {
        this.f6859a = i10;
        this.f6860b = obj;
        this.f6861c = obj2;
        this.f6862d = obj3;
        this.f6863e = obj4;
        this.f6864f = obj5;
        this.f6865g = obj6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f6859a) {
            case 0:
                Q0.b0[] b0VarArr = (Q0.b0[]) this.f6860b;
                List list = (List) this.f6861c;
                Q0.O o3 = (Q0.O) this.f6862d;
                kotlin.jvm.internal.u uVar = (kotlin.jvm.internal.u) this.f6863e;
                kotlin.jvm.internal.u uVar2 = (kotlin.jvm.internal.u) this.f6864f;
                C0474q c0474q = (C0474q) this.f6865g;
                Q0.a0 a0Var = (Q0.a0) obj;
                int length = b0VarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i11 < length) {
                    Q0.b0 b0Var = b0VarArr[i11];
                    Intrinsics.b(b0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC0471n.b(a0Var, b0Var, (Q0.L) list.get(i10), o3.getLayoutDirection(), uVar.f50900a, uVar2.f50900a, c0474q.f6866a);
                    i11++;
                    i10++;
                }
                return Unit.INSTANCE;
            case 1:
                V3.L l10 = (V3.L) this.f6860b;
                DiComponent diComponent = (DiComponent) this.f6861c;
                q1.t tVar = (q1.t) this.f6862d;
                Kj.p pVar = (Kj.p) this.f6863e;
                O0 o02 = (O0) this.f6864f;
                T9.d dVar = (T9.d) this.f6865g;
                V3.I NavHost = (V3.I) obj;
                Intrinsics.d(NavHost, "$this$NavHost");
                ArrayList arrayList = NavHost.f16597j;
                C4557b c4557b = new C4557b(true, -516145084, new J9.g(diComponent, l10, pVar, 1));
                List emptyList = CollectionsKt.emptyList();
                V3.Z z5 = NavHost.f16594g;
                z5.getClass();
                W3.j jVar = new W3.j((W3.i) z5.b(com.bumptech.glide.d.A(W3.i.class)), kotlin.jvm.internal.w.f50902a.b(com.checkout.components.rememberme.model.i.class), c4557b);
                Iterator it = emptyList.iterator();
                while (it.hasNext()) {
                    jVar.b((V3.A) it.next());
                }
                arrayList.add(jVar.a());
                C4557b c4557b2 = new C4557b(true, -875541119, new J9.m(o02, dVar, l10, diComponent, 0));
                List emptyList2 = CollectionsKt.emptyList();
                W3.p pVar2 = new W3.p((W3.o) z5.b(com.bumptech.glide.d.A(W3.o.class)), kotlin.jvm.internal.w.f50902a.b(com.checkout.components.rememberme.model.g.class), new u1.o(), c4557b2);
                Iterator it2 = emptyList2.iterator();
                while (it2.hasNext()) {
                    pVar2.b((V3.A) it2.next());
                }
                arrayList.add(pVar2.a());
                jc.g.R(NavHost, l10);
                jc.g.C(NavHost, l10, diComponent, tVar);
                return Unit.INSTANCE;
            case 2:
                return com.checkout.address.ui.navigation.a.a((V3.L) this.f6860b, (C3280a) this.f6861c, (O0) this.f6862d, (O0) this.f6863e, (T9.d) this.f6864f, (C3553a) this.f6865g, (V3.I) obj);
            default:
                q9.d dVar2 = (q9.d) this.f6860b;
                PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) this.f6861c;
                String str = (String) this.f6862d;
                K8.b bVar = (K8.b) this.f6863e;
                G8.o oVar = (G8.o) this.f6864f;
                String str2 = (String) this.f6865g;
                String errorStack = (String) obj;
                Intrinsics.d(errorStack, "errorStack");
                boolean w12 = StringsKt.w1(errorStack, "context=host_activity_unavailable", false);
                boolean w13 = StringsKt.w1(errorStack, "context=host_activity_finished", false);
                K8.c cVar = dVar2.f54322b;
                ((C4910c) cVar).i(K8.e.f9106d, new K8.f(paymentMethodComponent.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), paymentMethodComponent.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), str2, null, str, w12 ? "failed" : "abandoned", 72));
                q9.c cVar2 = Intrinsics.areEqual(str2, "3ds") ? q9.d.f54319k : q9.d.f54320l;
                CheckoutError.PaymentMethod paymentMethod = new CheckoutError.PaymentMethod(w12 ? cVar2.f54317c : (w13 || StringsKt.w1(errorStack, "context=user_cancelled", false)) ? cVar2.f54315a : StringsKt.w1(errorStack, "context=launch_failed", false) ? cVar2.f54318d : cVar2.f54316b, Intrinsics.areEqual(str2, "3ds") ? CheckoutErrorCode.CARD_AUTHENTICATION_FAILED : CheckoutErrorCode.REDIRECT_FAILED, com.checkout.components.interfaces.error.a.e(bVar, str));
                K8.c.b(cVar, paymentMethod, errorStack, 4);
                Function2 function2 = oVar.f5630e;
                if (function2 != null) {
                    function2.invoke(paymentMethodComponent, paymentMethod);
                }
                dVar2.f54323c.invoke(q9.e.f54331a);
                return Unit.INSTANCE;
        }
    }
}
