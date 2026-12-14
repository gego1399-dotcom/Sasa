package com.checkout.components.rememberme;

import Bj.h;
import F9.c;
import F9.i;
import I9.r;
import J9.u;
import J9.v;
import P9.a;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt;
import com.checkout.components.interfaces.model.paymentsession.AuthenticationHints;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.SelectedPaymentMethod;
import com.checkout.components.rememberme.model.SubmitAddCardPayload;
import com.checkout.components.rememberme.model.d;
import com.checkout.components.rememberme.model.f;
import com.shakebugs.shake.internal.V;
import gl.j0;
import gl.l0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import v6.C5027a;
import v9.AbstractC5042d;
import z9.C5405b;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0004\b\n\u0010\u001bJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0019H\u0086@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b+\u0010!J\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\bJ\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b0\u0010!R\u001a\u0010\u0003\u001a\u00020\u00028AX\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/checkout/components/rememberme/CheckoutRememberMe;", "LI9/r;", "Lcom/checkout/components/rememberme/di/DiComponent;", "di", "<init>", "(Lcom/checkout/components/rememberme/di/DiComponent;)V", "", "isSaveCardChecked", "()Z", "", "getCustomerJWTTokenOrShowError", "()Ljava/lang/String;", "isCustomerInfoValid", "email", "lookupAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "hints", "useSessionHints", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;)Z", "Lgl/j0;", "clientTokenFlow", "()Lgl/j0;", "Lkotlin/Function1;", "Lcom/checkout/components/interfaces/error/CheckoutError;", "", "onError", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "Lcom/checkout/components/interfaces/model/contact/Country;", "supportedCountries", "()Ljava/util/List;", "checkPrefilledData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LF9/c;", "configuration", "()LF9/c;", "Lcom/checkout/components/rememberme/model/f;", "currentScreen", "()Lcom/checkout/components/rememberme/model/f;", "Lcom/checkout/components/rememberme/model/SubmitAddCardPayload;", "getSubmitAddCardPayload", "()Lcom/checkout/components/rememberme/model/SubmitAddCardPayload;", "isValid", "isPayButtonRequired", "Lcom/checkout/components/rememberme/model/SelectedPaymentMethod;", "selectedPaymentMethod", "()Lcom/checkout/components/rememberme/model/SelectedPaymentMethod;", "submitSavedCard", "b", "Lcom/checkout/components/rememberme/di/DiComponent;", "getDi$rememberme_standardRelease", "()Lcom/checkout/components/rememberme/di/DiComponent;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutRememberMe extends r {
    public static final int $stable = 0;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DiComponent di;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckoutRememberMe(DiComponent di2) {
        super(di2);
        Intrinsics.d(di2, "di");
        this.di = di2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof v9.C5040b
            if (r0 == 0) goto L13
            r0 = r7
            v9.b r0 = (v9.C5040b) r0
            int r1 = r0.f56725l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56725l = r1
            goto L18
        L13:
            v9.b r0 = new v9.b
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f56723j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56725l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r7)
            goto L8d
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            kotlin.ResultKt.a(r7)
            com.checkout.components.rememberme.di.DiComponent r7 = r6.di
            com.checkout.components.interfaces.data.PrimitiveStateFlowRepository r7 = r7.walletScreenViewStateRepository()
            gl.j0 r7 = r7.getFlow()
            java.lang.Object r7 = r7.getValue()
            F9.i r7 = (F9.i) r7
            if (r7 != 0) goto L49
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L49:
            java.lang.String r2 = r7.f5044a
            java.util.List r7 = r7.f5052i
            java.util.Iterator r7 = r7.iterator()
        L51:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L69
            java.lang.Object r4 = r7.next()
            r5 = r4
            com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem r5 = (com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem) r5
            java.lang.String r5 = r5.getId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r5 == 0) goto L51
            goto L6a
        L69:
            r4 = 0
        L6a:
            com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem r4 = (com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem) r4
            if (r4 == 0) goto L9a
            boolean r7 = r4.getShowCvvInputField()
            if (r7 != r3) goto L9a
            com.checkout.components.rememberme.di.DiComponent r7 = r6.di
            p9.a r7 = r7.savedCardCvvComponents()
            java.util.LinkedHashMap r7 = r7.f53890c
            java.lang.Object r7 = r7.get(r2)
            com.checkout.components.interfaces.api.TokenizableComponent r7 = (com.checkout.components.interfaces.api.TokenizableComponent) r7
            if (r7 == 0) goto L94
            r0.f56725l = r3
            java.lang.Object r7 = r7.isValid(r0)
            if (r7 != r1) goto L8d
            return r1
        L8d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L95
        L94:
            r7 = 0
        L95:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L9a:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.rememberme.CheckoutRememberMe.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkPrefilledData(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof v9.C5038F
            if (r0 == 0) goto L13
            r0 = r5
            v9.F r0 = (v9.C5038F) r0
            int r1 = r0.f56719l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56719l = r1
            goto L18
        L13:
            v9.F r0 = new v9.F
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f56717j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56719l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L65
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.checkout.components.rememberme.di.DiComponent r5 = r4.di
            com.checkout.components.interfaces.data.PrimitiveStateRepository r5 = r5.hasInitialCheckedRepository()
            java.lang.Object r5 = r5.getState()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L70
            com.checkout.components.rememberme.di.DiComponent r5 = r4.di
            F9.c r5 = r5.config()
            if (r5 == 0) goto L55
            G8.u r5 = r5.f5004a
            if (r5 == 0) goto L55
            java.lang.String r5 = r5.f5665a
            goto L56
        L55:
            r5 = 0
        L56:
            com.checkout.components.rememberme.di.DiComponent r2 = r4.di
            P8.a r2 = r2.checkIsAccountAvailablePrefilledUseCase()
            r0.f56719l = r3
            java.lang.Object r5 = r2.a(r5, r0)
            if (r5 != r1) goto L65
            return r1
        L65:
            com.checkout.components.rememberme.di.DiComponent r5 = r4.di
            com.checkout.components.interfaces.data.PrimitiveStateRepository r5 = r5.hasInitialCheckedRepository()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.update(r0)
        L70:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.rememberme.CheckoutRememberMe.checkPrefilledData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final j0 clientTokenFlow() {
        return this.di.jwtTokenRepository().getFlow();
    }

    public final c configuration() {
        return this.di.config();
    }

    public final f currentScreen() {
        return this.di.screenRepository().getState();
    }

    public final String getCustomerJWTTokenOrShowError() {
        return this.di.saveCardViewStateRepository().d(null);
    }

    /* renamed from: getDi$rememberme_standardRelease, reason: from getter */
    public final DiComponent getDi() {
        return this.di;
    }

    public final SubmitAddCardPayload getSubmitAddCardPayload() {
        String str = (String) this.di.jwtTokenRepository().getFlow().getValue();
        if (str == null) {
            str = "";
        }
        i iVar = (i) this.di.walletScreenViewStateRepository().getFlow().getValue();
        return new SubmitAddCardPayload(str, iVar != null ? iVar.f5050g : false);
    }

    public final boolean isCustomerInfoValid() {
        l0 l0Var = this.di.saveCardViewStateRepository().f8410g;
        String str = (String) ((u) l0Var.getValue()).f8393c.f17818a.f18687a.f18689a.getValue();
        return str.length() > 0 && Q1.c.f12704a.matcher(str).matches() && v.c((String) ((u) l0Var.getValue()).f8394d.f17818a.f18687a.f18689a.getValue());
    }

    public final boolean isPayButtonRequired() {
        if (Intrinsics.areEqual(this.di.screenRepository().getState(), d.INSTANCE)) {
            c config = this.di.config();
            if (config != null ? Intrinsics.areEqual(config.f5005b, Boolean.FALSE) : false) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSaveCardChecked() {
        return ((u) this.di.saveCardViewStateRepository().f8410g.getValue()).f8391a;
    }

    public final Object isValid(Continuation<? super Boolean> continuation) {
        if (Intrinsics.areEqual(this.di.screenRepository().getState(), d.INSTANCE)) {
            int i10 = AbstractC5042d.f56729a[selectedPaymentMethod().ordinal()];
            if (i10 == 1) {
                return a(continuation);
            }
            if (i10 != 2 && i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Boolean.FALSE;
    }

    public final Object lookupAccount(String str, Continuation<? super Boolean> continuation) {
        c config = this.di.config();
        return !(config != null ? config.f5008e : true) ? Boolean.FALSE : com.bumptech.glide.d.k(str, new V(this, (Continuation) null, 26), continuation);
    }

    public final SelectedPaymentMethod selectedPaymentMethod() {
        i iVar = (i) this.di.walletScreenViewStateRepository().getFlow().getValue();
        String str = iVar != null ? iVar.f5044a : null;
        return Intrinsics.areEqual(str, "ADD_CARD_ITEM_ID") ? SelectedPaymentMethod.ADD_CARD : (str == null || StringsKt.G1(str)) ? SelectedPaymentMethod.NONE : SelectedPaymentMethod.SAVED_CARD;
    }

    public final Object submitSavedCard(Continuation<? super Unit> continuation) {
        Object a2;
        return (!PaymentStateExtensionsKt.isInProgressOrCompleted((PaymentState) this.di.paymentStateRepository().f59076b.f45566a.getValue()) && (a2 = this.di.submitSavedCardUseCase().a(new C5027a(6), continuation)) == h.getCOROUTINE_SUSPENDED()) ? a2 : Unit.INSTANCE;
    }

    public final List<Country> supportedCountries() {
        List list = a.f12400a;
        return a.f12400a;
    }

    public final boolean useSessionHints(String email, AuthenticationHints hints) {
        String id2;
        List<HintItem> items;
        Object value;
        Object value2;
        Object value3;
        Intrinsics.d(email, "email");
        Intrinsics.d(hints, "hints");
        c config = this.di.config();
        if (!(config != null ? config.f5008e : true) || (id2 = hints.getId()) == null) {
            return false;
        }
        if (StringsKt.G1(id2)) {
            id2 = null;
        }
        if (id2 == null || (items = hints.getItems()) == null) {
            return false;
        }
        List<HintItem> list = items.isEmpty() ? null : items;
        if (list == null) {
            return false;
        }
        C5405b c5405b = (C5405b) this.di.authInfoRepository();
        c5405b.getClass();
        l0 l0Var = c5405b.f59065a;
        do {
            value = l0Var.getValue();
        } while (!l0Var.h(value, email));
        l0 l0Var2 = c5405b.f59067c;
        do {
            value2 = l0Var2.getValue();
        } while (!l0Var2.h(value2, id2));
        l0 l0Var3 = c5405b.f59069e;
        do {
            value3 = l0Var3.getValue();
        } while (!l0Var3.h(value3, list));
        return true;
    }

    public final String getCustomerJWTTokenOrShowError(Function1<? super CheckoutError, Unit> onError) {
        Intrinsics.d(onError, "onError");
        return this.di.saveCardViewStateRepository().d(onError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a() {
        return Unit.INSTANCE;
    }
}
