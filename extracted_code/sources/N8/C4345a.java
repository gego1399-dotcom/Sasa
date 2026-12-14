package n8;

import T0.C0929t0;
import T0.Z0;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import p9.C4573g;
import p9.C4574h;
import p9.C4575i;
import p9.InterfaceC4576j;

/* renamed from: n8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4345a implements PaymentMethodComponent {

    /* renamed from: a, reason: collision with root package name */
    public final p8.d f52173a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f52174b = LazyKt.lazy(new com.deliveryhero.perseus.e(19, this));

    public C4345a(p8.d dVar) {
        this.f52173a = dVar;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1056191604);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            AbstractC2205j0.g(this.f52173a.f53880k, c3507s, 8);
            ((k) this.f52174b.getValue()).a(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(i10, 7, this);
        }
    }

    public final PaymentMethodComponent a() {
        p8.d dVar = this.f52173a;
        InterfaceC4576j q5 = dVar.f53878i.q();
        if (q5 instanceof C4573g) {
            return (PaymentMethodComponent) dVar.f53870a.get(((C4573g) q5).f53944a);
        }
        if ((q5 instanceof C4575i) || Intrinsics.areEqual(q5, C4574h.f53945a)) {
            return (PaymentMethodComponent) dVar.f53870a.get(PaymentMethodName.INSTANCE.getStoredCard());
        }
        if (q5 == null) {
            return (PaymentMethodComponent) CollectionsKt.I(((k) this.f52174b.getValue()).f52219a.f53870a.values());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void b() {
        p8.d dVar = this.f52173a;
        Function2 function2 = dVar.f53875f.f5630e;
        if (function2 != null) {
            CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.METHOD_NOT_SUPPORTED;
            K8.b bVar = dVar.f53876g;
            function2.invoke(this, new CheckoutError.Integration("tokenize() is supported only when card payment is supported", checkoutErrorCode, new CheckoutErrorDetails.Integration(bVar.f9096a, bVar.f9097b, bVar.f9098c)));
        }
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final ComponentName getName() {
        CheckoutRememberMe checkoutRememberMe = this.f52173a.f53877h;
        return com.bumptech.glide.d.H(checkoutRememberMe != null ? checkoutRememberMe.currentScreen() : null, ComponentName.Flow.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isAvailable(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof V7.A
            if (r0 == 0) goto L13
            r0 = r5
            V7.A r0 = (V7.A) r0
            int r1 = r0.f16773l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16773l = r1
            goto L18
        L13:
            V7.A r0 = new V7.A
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f16771j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16773l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            p8.d r5 = r4.f52173a
            com.checkout.components.rememberme.CheckoutRememberMe r5 = r5.f53877h
            if (r5 == 0) goto L43
            r0.f16773l = r3
            java.lang.Object r5 = r5.checkPrefilledData(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.C4345a.isAvailable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final boolean isPayButtonRequired() {
        PaymentMethodComponent a2 = a();
        if (a2 != null) {
            return a2.isPayButtonRequired();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.Validatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isValid(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof V7.B
            if (r0 == 0) goto L13
            r0 = r5
            V7.B r0 = (V7.B) r0
            int r1 = r0.f16776l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16776l = r1
            goto L18
        L13:
            V7.B r0 = new V7.B
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f16774j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16776l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.checkout.components.interfaces.api.PaymentMethodComponent r5 = r4.a()
            if (r5 == 0) goto L4a
            r0.f16776l = r3
            java.lang.Object r5 = r5.isValid(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L4b
        L4a:
            r5 = 0
        L4b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.C4345a.isValid(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setViewCompositionStrategy(Z0.f15345a);
        c0929t0.setContent(new C4557b(true, -2033877350, new m7.e(1, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final Object submit(Continuation continuation) {
        PaymentMethodComponent paymentMethodComponent;
        p8.d dVar = this.f52173a;
        Map map = dVar.f53870a;
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
                if (Intrinsics.areEqual(key, companion.getCard()) || Intrinsics.areEqual(entry.getKey(), companion.getStoredCard())) {
                    CheckoutRememberMe checkoutRememberMe = dVar.f53877h;
                    com.checkout.components.rememberme.model.f currentScreen = checkoutRememberMe != null ? checkoutRememberMe.currentScreen() : null;
                    if (Intrinsics.areEqual(currentScreen, com.checkout.components.rememberme.model.a.INSTANCE) || currentScreen == null) {
                        PaymentMethodComponent a2 = a();
                        if (a2 != null) {
                            Object submit = a2.submit(continuation);
                            return submit == Bj.h.getCOROUTINE_SUSPENDED() ? submit : Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(currentScreen, com.checkout.components.rememberme.model.d.INSTANCE) && (paymentMethodComponent = (PaymentMethodComponent) dVar.f53870a.get(companion.getCard())) != null) {
                        Object submit2 = paymentMethodComponent.submit(continuation);
                        return submit2 == Bj.h.getCOROUTINE_SUSPENDED() ? submit2 : Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        b();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.Tokenizable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tokenize(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof V7.D
            if (r0 == 0) goto L13
            r0 = r8
            V7.D r0 = (V7.D) r0
            int r1 = r0.f16782l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16782l = r1
            goto L18
        L13:
            V7.D r0 = new V7.D
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f16780j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16782l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)
            goto L80
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L31:
            kotlin.ResultKt.a(r8)
            p8.d r8 = r7.f52173a
            java.util.Map r8 = r8.f53870a
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L3f
            goto L83
        L3f:
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L47:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L83
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            com.checkout.components.interfaces.model.PaymentMethodName$Companion r5 = com.checkout.components.interfaces.model.PaymentMethodName.INSTANCE
            com.checkout.components.interfaces.model.PaymentMethodName r6 = r5.getCard()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L71
            java.lang.Object r2 = r2.getKey()
            com.checkout.components.interfaces.model.PaymentMethodName r4 = r5.getStoredCard()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto L47
        L71:
            com.checkout.components.interfaces.api.PaymentMethodComponent r8 = r7.a()
            if (r8 == 0) goto L86
            r0.f16782l = r3
            java.lang.Object r8 = r8.tokenize(r0)
            if (r8 != r1) goto L80
            return r1
        L80:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L83:
            r7.b()
        L86:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.C4345a.tokenize(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
        Map map = this.f52173a.f53870a;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Map.Entry) it.next()).getKey(), PaymentMethodName.INSTANCE.getGooglePay())) {
                    PaymentMethodComponent a2 = a();
                    if (a2 != null) {
                        a2.update(updateDetails);
                        return;
                    }
                    return;
                }
            }
        }
        b();
    }
}
