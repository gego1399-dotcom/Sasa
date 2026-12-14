package m7;

import A.AbstractC0032a;
import I.AbstractC0471n;
import Q0.M;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.paymentmethods.BaseDeeplinkComponent;
import com.checkout.components.paymentmethods.BaseOtpComponent;
import com.checkout.components.paymentmethods.BaseRedirectComponent;
import h0.AbstractC3508t;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n8.C4345a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51655b;

    public /* synthetic */ e(int i10, Object obj) {
        this.f51654a = i10;
        this.f51655b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit provideView$lambda$18$lambda$17;
        Collection h02;
        int i10 = this.f51654a;
        C4834o c4834o = C4834o.f54997a;
        Object obj3 = this.f51655b;
        switch (i10) {
            case 0:
                provideView$lambda$18$lambda$17 = CardComponent.provideView$lambda$18$lambda$17((CardComponent) obj3, (InterfaceC3500o) obj, ((Integer) obj2).intValue());
                return provideView$lambda$18$lambda$17;
            case 1:
                C4345a c4345a = (C4345a) obj3;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    c4345a.Render(c3507s, 0);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 2:
                PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) obj3;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    paymentMethodComponent.Render(c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                return Unit.INSTANCE;
            case 3:
                BaseDeeplinkComponent baseDeeplinkComponent = (BaseDeeplinkComponent) obj3;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    M d7 = AbstractC0471n.d(C4822c.f54971a, false);
                    int hashCode = Long.hashCode(c3507s3.f45926T);
                    InterfaceC3489i0 l10 = c3507s3.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s3, c4834o);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s3.Z();
                    if (c3507s3.f45925S) {
                        c3507s3.k(c0874j);
                    } else {
                        c3507s3.j0();
                    }
                    C3474b.q(c3507s3, d7, C0876k.f14849f);
                    C3474b.q(c3507s3, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s3, hashCode, c0872i);
                    }
                    C3474b.q(c3507s3, c2, C0876k.f14847d);
                    baseDeeplinkComponent.Render(c3507s3, 0);
                    c3507s3.p(true);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
            case 4:
                BaseOtpComponent baseOtpComponent = (BaseOtpComponent) obj3;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    M d8 = AbstractC0471n.d(C4822c.f54971a, false);
                    int hashCode2 = Long.hashCode(c3507s4.f45926T);
                    InterfaceC3489i0 l11 = c3507s4.l();
                    InterfaceC4837r c4 = AbstractC4820a.c(c3507s4, c4834o);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j2 = C0876k.f14845b;
                    c3507s4.Z();
                    if (c3507s4.f45925S) {
                        c3507s4.k(c0874j2);
                    } else {
                        c3507s4.j0();
                    }
                    C3474b.q(c3507s4, d8, C0876k.f14849f);
                    C3474b.q(c3507s4, l11, C0876k.f14848e);
                    C0872i c0872i2 = C0876k.f14850g;
                    if (c3507s4.f45925S || !Intrinsics.areEqual(c3507s4.K(), Integer.valueOf(hashCode2))) {
                        AbstractC0032a.k(hashCode2, c3507s4, hashCode2, c0872i2);
                    }
                    C3474b.q(c3507s4, c4, C0876k.f14847d);
                    baseOtpComponent.Render(c3507s4, 0);
                    c3507s4.p(true);
                } else {
                    c3507s4.Q();
                }
                return Unit.INSTANCE;
            case 5:
                BaseRedirectComponent baseRedirectComponent = (BaseRedirectComponent) obj3;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o5;
                if (c3507s5.N(intValue5 & 1, (intValue5 & 3) != 2)) {
                    M d10 = AbstractC0471n.d(C4822c.f54971a, false);
                    int hashCode3 = Long.hashCode(c3507s5.f45926T);
                    InterfaceC3489i0 l12 = c3507s5.l();
                    InterfaceC4837r c10 = AbstractC4820a.c(c3507s5, c4834o);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j3 = C0876k.f14845b;
                    c3507s5.Z();
                    if (c3507s5.f45925S) {
                        c3507s5.k(c0874j3);
                    } else {
                        c3507s5.j0();
                    }
                    C3474b.q(c3507s5, d10, C0876k.f14849f);
                    C3474b.q(c3507s5, l12, C0876k.f14848e);
                    C0872i c0872i3 = C0876k.f14850g;
                    if (c3507s5.f45925S || !Intrinsics.areEqual(c3507s5.K(), Integer.valueOf(hashCode3))) {
                        AbstractC0032a.k(hashCode3, c3507s5, hashCode3, c0872i3);
                    }
                    C3474b.q(c3507s5, c10, C0876k.f14847d);
                    baseRedirectComponent.Render(c3507s5, 0);
                    c3507s5.p(true);
                } else {
                    c3507s5.Q();
                }
                return Unit.INSTANCE;
            case 6:
                r0.t tVar = (r0.t) obj3;
                Collection collection = (Set) obj;
                AtomicReference atomicReference = tVar.f54484b;
                while (true) {
                    Object obj4 = atomicReference.get();
                    if (obj4 == null) {
                        h02 = collection;
                    } else if (obj4 instanceof Set) {
                        h02 = CollectionsKt.listOf(obj4, collection);
                    } else {
                        if (!(obj4 instanceof List)) {
                            AbstractC3508t.d("Unexpected notification");
                            throw new KotlinNothingValueException();
                        }
                        h02 = CollectionsKt.h0((Collection) obj4, kotlin.collections.o.h(collection));
                    }
                    while (!atomicReference.compareAndSet(obj4, h02)) {
                        if (atomicReference.get() != obj4) {
                            break;
                        }
                    }
                    if (tVar.c()) {
                        tVar.f54483a.invoke(new com.deliveryhero.perseus.e(27, tVar));
                    }
                    return Unit.INSTANCE;
                    break;
                }
            default:
                si.d dVar = (si.d) obj3;
                String key = (String) obj;
                List values = (List) obj2;
                Intrinsics.d(key, "key");
                Intrinsics.d(values, "values");
                List list = Fi.t.f5242a;
                if (!Intrinsics.areEqual("Content-Length", key) && !Intrinsics.areEqual("Content-Type", key)) {
                    if (ri.k.f54639a.contains(key)) {
                        Iterator it = values.iterator();
                        while (it.hasNext()) {
                            dVar.invoke(key, (String) it.next());
                        }
                    } else {
                        dVar.invoke(key, CollectionsKt.T(values, Intrinsics.areEqual("Cookie", key) ? "; " : ",", null, null, null, 62));
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
        }
    }
}
