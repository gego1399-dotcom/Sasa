package com.checkout.components.wallet;

import A.B;
import B5.A;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.wallet.common.GooglePayMapper;
import com.checkout.components.wallet.data.model.Currency;
import com.checkout.components.wallet.data.model.RequiredPaymentInfo;
import com.checkout.components.wallet.data.repository.GooglePayRepositoryImpl;
import com.checkout.components.wallet.di.DaggerGooglePayComponent;
import com.checkout.components.wallet.wrapper.GooglePayFlowCoordinator;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.PaymentsClient;
import h0.InterfaceC3475b0;
import h0.O0;
import i.AbstractC3615b;
import i6.C3703e;
import io.sentry.SentryBaseEvent;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 A2\u00020\u0001:\u0001ABg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\f2\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010!H\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=¨\u0006B"}, d2 = {"Lcom/checkout/components/wallet/GooglePayMediator;", "", "Landroid/content/Context;", "context", "Lcom/checkout/components/interfaces/Environment;", SentryBaseEvent.JsonKeys.ENVIRONMENT, "Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;", "paymentInfo", "Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;", "googlePayFlowCoordinator", "Lkotlin/Function1;", "", "", "onError", "", "supportedCardSchemes", "Lcom/checkout/components/interfaces/model/CardTypeName;", "supportedCardTypes", "Lcom/checkout/components/wallet/GooglePayMediator$Companion$TaskHandler;", "taskHandler", "<init>", "(Landroid/content/Context;Lcom/checkout/components/interfaces/Environment;Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Lcom/checkout/components/wallet/GooglePayMediator$Companion$TaskHandler;)V", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/wallet/PaymentData;", "onComplete", "requestPayment$wallet_standardRelease", "(Lkotlin/jvm/functions/Function1;)V", "requestPayment", "formattedAmount", "Lcom/checkout/components/wallet/data/model/Currency;", "currency", "update", "(Ljava/lang/String;Lcom/checkout/components/wallet/data/model/Currency;)V", "Li/b;", "getPaymentDataLauncher", "()Li/b;", "payByGooglePay", "()V", "", "isGooglePayReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllowedPaymentMethods", "()Ljava/lang/String;", "Lcom/checkout/components/wallet/data/repository/GooglePayRepositoryImpl;", "repository", "Lcom/checkout/components/wallet/data/repository/GooglePayRepositoryImpl;", "getRepository", "()Lcom/checkout/components/wallet/data/repository/GooglePayRepositoryImpl;", "setRepository", "(Lcom/checkout/components/wallet/data/repository/GooglePayRepositoryImpl;)V", "Lcom/checkout/components/wallet/common/GooglePayMapper;", "mapper", "Lcom/checkout/components/wallet/common/GooglePayMapper;", "getMapper", "()Lcom/checkout/components/wallet/common/GooglePayMapper;", "setMapper", "(Lcom/checkout/components/wallet/common/GooglePayMapper;)V", "Lh0/O0;", "h", "Lh0/O0;", "isGooglePayReady$wallet_standardRelease", "()Lh0/O0;", "j", "getAllowedPaymentMethods$wallet_standardRelease", "allowedPaymentMethods", "Companion", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayMediator {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private RequiredPaymentInfo f26442a;

    /* renamed from: b, reason: collision with root package name */
    private final GooglePayFlowCoordinator f26443b;

    /* renamed from: c, reason: collision with root package name */
    private final Function1 f26444c;

    /* renamed from: d, reason: collision with root package name */
    private final List f26445d;

    /* renamed from: e, reason: collision with root package name */
    private final List f26446e;

    /* renamed from: f, reason: collision with root package name */
    private final Companion.TaskHandler f26447f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC3475b0 f26448g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC3475b0 f26449h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC3475b0 f26450i;

    /* renamed from: j, reason: collision with root package name */
    private final InterfaceC3475b0 f26451j;

    /* renamed from: k, reason: collision with root package name */
    private final Lazy f26452k;
    public GooglePayMapper mapper;
    public GooglePayRepositoryImpl repository;

    public GooglePayMediator(Context context, Environment environment, RequiredPaymentInfo paymentInfo, GooglePayFlowCoordinator googlePayFlowCoordinator, Function1<? super String, Unit> onError, List<String> list, List<? extends CardTypeName> list2, Companion.TaskHandler taskHandler) {
        Intrinsics.d(context, "context");
        Intrinsics.d(environment, "environment");
        Intrinsics.d(paymentInfo, "paymentInfo");
        Intrinsics.d(onError, "onError");
        Intrinsics.d(taskHandler, "taskHandler");
        this.f26442a = paymentInfo;
        this.f26443b = googlePayFlowCoordinator;
        this.f26444c = onError;
        this.f26445d = list;
        this.f26446e = list2;
        this.f26447f = taskHandler;
        InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(null);
        this.f26448g = j10;
        this.f26449h = j10;
        InterfaceC3475b0 j11 = androidx.compose.runtime.d.j("");
        this.f26450i = j11;
        this.f26451j = j11;
        ((com.checkout.components.wallet.di.a) DaggerGooglePayComponent.create()).inject(this);
        this.f26452k = LazyKt.lazy(new A(this, context, environment, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentsClient a(GooglePayMediator googlePayMediator, Context context, Environment environment) {
        return googlePayMediator.getRepository().createPaymentsClient(context, environment);
    }

    public final String getAllowedPaymentMethods() {
        try {
            return getMapper().toAllowedPaymentMethodsJsonString(this.f26442a.getCardParameters(), this.f26442a.getPublicKey(), this.f26445d, this.f26446e);
        } catch (Exception e10) {
            this.f26444c.invoke(a(ErrorMessages.BUTTON_RENDER_FAILED, e10));
            return null;
        }
    }

    public final O0 getAllowedPaymentMethods$wallet_standardRelease() {
        return this.f26451j;
    }

    public final GooglePayMapper getMapper() {
        GooglePayMapper googlePayMapper = this.mapper;
        if (googlePayMapper != null) {
            return googlePayMapper;
        }
        Intrinsics.k("mapper");
        throw null;
    }

    public final AbstractC3615b getPaymentDataLauncher() {
        GooglePayFlowCoordinator googlePayFlowCoordinator = this.f26443b;
        if (googlePayFlowCoordinator != null) {
            return googlePayFlowCoordinator.getPaymentDataLauncher$wallet_standardRelease();
        }
        return null;
    }

    public final GooglePayRepositoryImpl getRepository() {
        GooglePayRepositoryImpl googlePayRepositoryImpl = this.repository;
        if (googlePayRepositoryImpl != null) {
            return googlePayRepositoryImpl;
        }
        Intrinsics.k("repository");
        throw null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(1:21)(2:22|(1:24)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        r7.f26444c.invoke(a(com.checkout.components.wallet.ErrorMessages.BUTTON_READY_CHECK_FAILED, r8));
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isGooglePayReady(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.checkout.components.wallet.b
            if (r0 == 0) goto L13
            r0 = r8
            com.checkout.components.wallet.b r0 = (com.checkout.components.wallet.b) r0
            int r1 = r0.f26469g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26469g = r1
            goto L18
        L13:
            com.checkout.components.wallet.b r0 = new com.checkout.components.wallet.b
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f26467e
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f26469g
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r1 = r0.f26466d
            com.google.android.gms.tasks.Task r1 = (com.google.android.gms.tasks.Task) r1
            java.lang.Object r1 = r0.f26465c
            com.google.android.gms.wallet.IsReadyToPayRequest r1 = (com.google.android.gms.wallet.IsReadyToPayRequest) r1
            java.lang.Object r1 = r0.f26464b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f26463a
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Exception -> L39
            goto Lae
        L39:
            r8 = move-exception
            goto Lba
        L3c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L44:
            kotlin.ResultKt.a(r8)
            h0.b0 r8 = r7.f26449h
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
            if (r8 == 0) goto L56
            return r2
        L56:
            com.checkout.components.wallet.common.GooglePayMapper r8 = r7.getMapper()     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.data.model.RequiredPaymentInfo r2 = r7.f26442a     // Catch: java.lang.Exception -> L39
            com.checkout.components.interfaces.model.paymentsession.CardParameters r2 = r2.getCardParameters()     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.data.model.RequiredPaymentInfo r4 = r7.f26442a     // Catch: java.lang.Exception -> L39
            java.lang.String r4 = r4.getPublicKey()     // Catch: java.lang.Exception -> L39
            java.util.List r5 = r7.f26445d     // Catch: java.lang.Exception -> L39
            java.util.List r6 = r7.f26446e     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = r8.toAllowedPaymentMethodsJsonString(r2, r4, r5, r6)     // Catch: java.lang.Exception -> L39
            h0.b0 r2 = r7.f26450i     // Catch: java.lang.Exception -> L39
            r2.setValue(r8)     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.common.GooglePayMapper r8 = r7.getMapper()     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.data.model.RequiredPaymentInfo r2 = r7.f26442a     // Catch: java.lang.Exception -> L39
            java.util.List r4 = r7.f26445d     // Catch: java.lang.Exception -> L39
            java.util.List r5 = r7.f26446e     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = r8.createIsReadyToPayRequestJson(r2, r4, r5)     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.data.repository.GooglePayRepositoryImpl r2 = r7.getRepository()     // Catch: java.lang.Exception -> L39
            com.google.android.gms.wallet.IsReadyToPayRequest r8 = r2.createIsReadyToPayRequest(r8)     // Catch: java.lang.Exception -> L39
            kotlin.Lazy r2 = r7.f26452k     // Catch: java.lang.Exception -> L39
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L39
            com.google.android.gms.wallet.PaymentsClient r2 = (com.google.android.gms.wallet.PaymentsClient) r2     // Catch: java.lang.Exception -> L39
            com.google.android.gms.tasks.Task r8 = r2.c(r8)     // Catch: java.lang.Exception -> L39
            java.lang.String r2 = "isReadyToPay(...)"
            kotlin.jvm.internal.Intrinsics.c(r8, r2)     // Catch: java.lang.Exception -> L39
            com.checkout.components.wallet.GooglePayMediator$Companion$TaskHandler r2 = r7.f26447f     // Catch: java.lang.Exception -> L39
            r4 = 0
            r0.f26463a = r4     // Catch: java.lang.Exception -> L39
            r0.f26464b = r4     // Catch: java.lang.Exception -> L39
            r0.f26465c = r4     // Catch: java.lang.Exception -> L39
            r0.f26466d = r4     // Catch: java.lang.Exception -> L39
            r0.f26469g = r3     // Catch: java.lang.Exception -> L39
            java.lang.Object r8 = r2.awaitTask$wallet_standardRelease(r8, r0)     // Catch: java.lang.Exception -> L39
            if (r8 != r1) goto Lae
            return r1
        Lae:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L39
            boolean r0 = r8.booleanValue()     // Catch: java.lang.Exception -> L39
            h0.b0 r1 = r7.f26448g     // Catch: java.lang.Exception -> L39
            r1.setValue(r8)     // Catch: java.lang.Exception -> L39
            goto Lc6
        Lba:
            kotlin.jvm.functions.Function1 r0 = r7.f26444c
            java.lang.String r1 = "Error while checking if the Google Pay button is ready"
            java.lang.String r8 = a(r1, r8)
            r0.invoke(r8)
            r0 = 0
        Lc6:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.wallet.GooglePayMediator.isGooglePayReady(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final O0 isGooglePayReady$wallet_standardRelease() {
        return this.f26449h;
    }

    public final void payByGooglePay() {
        AbstractC3615b paymentDataLauncher = getPaymentDataLauncher();
        if (paymentDataLauncher != null) {
            requestPayment$wallet_standardRelease(new c(paymentDataLauncher));
        }
    }

    public final void requestPayment$wallet_standardRelease(Function1<? super Task, Unit> onComplete) {
        Intrinsics.d(onComplete, "onComplete");
        try {
            Task d7 = ((PaymentsClient) this.f26452k.getValue()).d(getRepository().createPaymentDataRequest(getMapper().toJson(this.f26442a, this.f26445d, this.f26446e)));
            d7.c(new C3703e(onComplete));
            Intrinsics.checkNotNull(d7);
        } catch (Exception e10) {
            this.f26444c.invoke(a(ErrorMessages.PAYMENT_REQUEST_FAILED, e10));
        }
    }

    public final void setMapper(GooglePayMapper googlePayMapper) {
        Intrinsics.d(googlePayMapper, "<set-?>");
        this.mapper = googlePayMapper;
    }

    public final void setRepository(GooglePayRepositoryImpl googlePayRepositoryImpl) {
        Intrinsics.d(googlePayRepositoryImpl, "<set-?>");
        this.repository = googlePayRepositoryImpl;
    }

    public final void update(String formattedAmount, Currency currency) {
        Intrinsics.d(formattedAmount, "formattedAmount");
        Intrinsics.d(currency, "currency");
        this.f26442a = RequiredPaymentInfo.copy$default(this.f26442a, null, new BigDecimal(formattedAmount), null, null, currency.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 function1, Task p02) {
        Intrinsics.d(p02, "p0");
        function1.invoke(p02);
    }

    private static String a(String str, Exception exc) {
        return B.n(str, " [", w.f50902a.b(exc.getClass()).v(), "]");
    }

    public /* synthetic */ GooglePayMediator(Context context, Environment environment, RequiredPaymentInfo requiredPaymentInfo, GooglePayFlowCoordinator googlePayFlowCoordinator, Function1 function1, List list, List list2, Companion.TaskHandler taskHandler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, environment, requiredPaymentInfo, googlePayFlowCoordinator, function1, list, list2, (i10 & 128) != 0 ? new Companion.TaskHandler() : taskHandler);
    }
}
