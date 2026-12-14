package com.checkout.components.core;

import C8.a;
import G8.n;
import K8.c;
import K8.d;
import a8.C1134b;
import a8.InterfaceC1133a;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.api.CheckoutComponents;
import com.checkout.components.interfaces.component.CheckoutComponentConfiguration;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.insight.Constants;
import com.checkout.components.interfaces.model.PaymentSessionResponse;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import t8.AbstractC4864c;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u001aH\u0081@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068AX\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/checkout/components/core/CheckoutComponentsFactory;", "", "Lcom/checkout/components/interfaces/component/CheckoutComponentConfiguration;", "config", "", "mobileSessionId", "La8/a;", "coreDIComponent", "LC8/a;", "insightFactory", "<init>", "(Lcom/checkout/components/interfaces/component/CheckoutComponentConfiguration;Ljava/lang/String;La8/a;LC8/a;)V", "(Lcom/checkout/components/interfaces/component/CheckoutComponentConfiguration;)V", "paymentSessionId", "LK8/c;", "createPaymentSessionlessLogger", "(Lcom/checkout/components/interfaces/component/CheckoutComponentConfiguration;Ljava/lang/String;)LK8/c;", "publicKey", "Lcom/checkout/components/interfaces/model/PaymentSessionResponse;", "paymentSession", "", "validateConfiguration", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/PaymentSessionResponse;)V", "Lcom/checkout/components/interfaces/api/CheckoutComponents;", "create", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LG8/n;", "fetchPaymentSessionAndCreateCheckoutComponents$core_standardRelease", "(LG8/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPaymentSessionAndCreateCheckoutComponents", "Lcom/checkout/components/interfaces/component/CheckoutComponentConfiguration;", "Ljava/lang/String;", "La8/a;", "getCoreDIComponent$core_standardRelease", "()La8/a;", "LC8/a;", "logging", "LK8/c;", "getLogging$core_standardRelease", "()LK8/c;", "setLogging$core_standardRelease", "(LK8/c;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutComponentsFactory {
    public static final int $stable = 8;
    private final CheckoutComponentConfiguration config;
    private final InterfaceC1133a coreDIComponent;
    private final a insightFactory;
    private c logging;
    private final String mobileSessionId;

    public CheckoutComponentsFactory(CheckoutComponentConfiguration config, String mobileSessionId, InterfaceC1133a coreDIComponent, a insightFactory) {
        Intrinsics.d(config, "config");
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(coreDIComponent, "coreDIComponent");
        Intrinsics.d(insightFactory, "insightFactory");
        this.config = config;
        this.mobileSessionId = mobileSessionId;
        this.coreDIComponent = coreDIComponent;
        this.insightFactory = insightFactory;
    }

    private final c createPaymentSessionlessLogger(CheckoutComponentConfiguration config, String paymentSessionId) {
        a aVar = this.insightFactory;
        String publicKey = config.getPublicKey();
        String str = this.mobileSessionId;
        Context context = config.getContext();
        d dVar = new d(paymentSessionId, "", "", o.h(Constants.FORCE_LOGS_ENABLED), null);
        Environment environment = (Environment) ((C1134b) this.coreDIComponent).f19844d.get();
        aVar.getClass();
        return a.a(publicKey, str, context, dVar, environment, false);
    }

    private final void validateConfiguration(String publicKey, PaymentSessionResponse paymentSession) {
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.CONFIGURATION_INVALID;
        AbstractC4864c.e(publicKey, checkoutErrorCode, "PublicKey cannot be blank.", this.mobileSessionId, paymentSession.getId());
        AbstractC4864c.e(paymentSession.getId(), checkoutErrorCode, "PaymentSessionResponse 'id' cannot be blank.", this.mobileSessionId, paymentSession.getId());
        AbstractC4864c.e(paymentSession.getSecret(), checkoutErrorCode, "PaymentSessionResponse 'secret' cannot be blank.", this.mobileSessionId, paymentSession.getId());
    }

    public final Object create(Continuation<? super CheckoutComponents> continuation) {
        CheckoutComponentConfiguration checkoutComponentConfiguration = this.config;
        if (!(checkoutComponentConfiguration instanceof n)) {
            throw new NoWhenBranchMatchedException();
        }
        validateConfiguration(((n) checkoutComponentConfiguration).f5616b, ((n) checkoutComponentConfiguration).f5621g);
        return fetchPaymentSessionAndCreateCheckoutComponents$core_standardRelease((n) this.config, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0090, code lost:
    
        if (r2 == r4) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchPaymentSessionAndCreateCheckoutComponents$core_standardRelease(G8.n r34, kotlin.coroutines.Continuation<? super com.checkout.components.interfaces.api.CheckoutComponents> r35) {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.core.CheckoutComponentsFactory.fetchPaymentSessionAndCreateCheckoutComponents$core_standardRelease(G8.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: getCoreDIComponent$core_standardRelease, reason: from getter */
    public final InterfaceC1133a getCoreDIComponent() {
        return this.coreDIComponent;
    }

    /* renamed from: getLogging$core_standardRelease, reason: from getter */
    public final c getLogging() {
        return this.logging;
    }

    public final void setLogging$core_standardRelease(c cVar) {
        this.logging = cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CheckoutComponentsFactory(com.checkout.components.interfaces.component.CheckoutComponentConfiguration r11) {
        /*
            r10 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.d(r11, r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            W2.o r6 = new W2.o
            com.checkout.components.interfaces.Environment r1 = r11.getEnvironment()
            r6.<init>(r1)
            c8.a r7 = new c8.a
            java.lang.String r1 = r11.getPublicKey()
            com.checkout.components.interfaces.Environment r2 = r11.getEnvironment()
            com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r3 = r11.getAppearance()
            r7.<init>(r1, r2, r3)
            a4.a r3 = new a4.a
            r1 = 16
            r3.<init>(r1)
            a4.a r4 = new a4.a
            r1 = 23
            r4.<init>(r1)
            a4.a r5 = new a4.a
            r1 = 22
            r5.<init>(r1)
            a4.a r8 = new a4.a
            r1 = 15
            r8.<init>(r1)
            a4.a r9 = new a4.a
            r1 = 20
            r9.<init>(r1)
            a8.b r2 = new a8.b
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            C8.a r1 = new C8.a
            r1.<init>()
            r10.<init>(r11, r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.core.CheckoutComponentsFactory.<init>(com.checkout.components.interfaces.component.CheckoutComponentConfiguration):void");
    }
}
