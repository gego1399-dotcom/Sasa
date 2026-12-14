package W7;

import A.B;
import A.F;
import B.C0133e0;
import B.C0134f;
import B.C0164u0;
import D.C0230c;
import Ig.M;
import Rd.A0;
import Rh.C;
import V7.C1001f;
import V7.C1004i;
import V7.K;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Base64;
import com.checkout.components.card.CardComponent;
import com.checkout.components.core.common.components.DynamicCheckoutCardScannerProvider;
import com.checkout.components.core.data.remote.CardCvvTokenizeApi;
import com.checkout.components.core.model.PaymentDataJson;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$Card;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$GooglePay;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$RememberMe;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$StoredCard;
import com.checkout.components.core.ui.FlowComponentFactory;
import com.checkout.components.interfaces.api.CheckoutComponents;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.StandaloneComponent;
import com.checkout.components.interfaces.api.StandaloneComponentFactory;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.GooglePayResponseStatus;
import com.checkout.components.interfaces.model.PayRequestPayload;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.Phone;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import com.checkout.components.interfaces.model.StandaloneComponentName;
import com.checkout.components.interfaces.model.paymentsession.PaymentMethod;
import com.checkout.components.interfaces.model.paymentsession.PaymentSession;
import com.checkout.components.interfaces.model.paymentsession.PaymentSessionSubmissionResult;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.CheckoutRememberMeFactory;
import com.checkout.components.wallet.WalletComponent;
import com.checkout.components.wallet.WalletComponentFactory;
import de.C2959j;
import dl.G;
import dl.G0;
import dl.J;
import dl.W;
import fa.AbstractC3293h;
import gl.InterfaceC3432T;
import gl.a0;
import gl.l0;
import h8.C3556b;
import i8.C3705a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k8.C4024a;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import q9.C4651b;
import r8.C4700a;
import r8.C4702c;
import r9.C4709g;
import r9.C4711i;
import t8.AbstractC4864c;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class k implements CheckoutComponents, StandaloneComponentFactory {

    /* renamed from: A, reason: collision with root package name */
    public final p8.c f17648A;

    /* renamed from: B, reason: collision with root package name */
    public final LinkedHashMap f17649B;

    /* renamed from: C, reason: collision with root package name */
    public final C4479d f17650C;

    /* renamed from: D, reason: collision with root package name */
    public final l0 f17651D;

    /* renamed from: E, reason: collision with root package name */
    public final ConcurrentHashMap f17652E;

    /* renamed from: F, reason: collision with root package name */
    public CardComponent f17653F;

    /* renamed from: G, reason: collision with root package name */
    public String f17654G;

    /* renamed from: H, reason: collision with root package name */
    public final Context f17655H;

    /* renamed from: I, reason: collision with root package name */
    public final Lazy f17656I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f17657J;

    /* renamed from: K, reason: collision with root package name */
    public final Lazy f17658K;

    /* renamed from: L, reason: collision with root package name */
    public final il.d f17659L;

    /* renamed from: M, reason: collision with root package name */
    public final W2.o f17660M;

    /* renamed from: N, reason: collision with root package name */
    public final a f17661N;

    /* renamed from: O, reason: collision with root package name */
    public final z f17662O;

    /* renamed from: P, reason: collision with root package name */
    public final C4711i f17663P;

    /* renamed from: Q, reason: collision with root package name */
    public final J8.a f17664Q;

    /* renamed from: R, reason: collision with root package name */
    public final Lazy f17665R;

    /* renamed from: S, reason: collision with root package name */
    public final Lazy f17666S;

    /* renamed from: T, reason: collision with root package name */
    public final Lazy f17667T;

    /* renamed from: U, reason: collision with root package name */
    public CheckoutRememberMe f17668U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f17669V;

    /* renamed from: a, reason: collision with root package name */
    public final G8.n f17670a;

    /* renamed from: b, reason: collision with root package name */
    public final PaymentSession f17671b;

    /* renamed from: c, reason: collision with root package name */
    public final C4702c f17672c;

    /* renamed from: d, reason: collision with root package name */
    public final C4700a f17673d;

    /* renamed from: e, reason: collision with root package name */
    public final M f17674e;

    /* renamed from: f, reason: collision with root package name */
    public final C4910c f17675f;

    /* renamed from: g, reason: collision with root package name */
    public final FlowComponentFactory f17676g;

    /* renamed from: h, reason: collision with root package name */
    public final WalletComponentFactory f17677h;

    /* renamed from: i, reason: collision with root package name */
    public final X7.a f17678i;

    /* renamed from: j, reason: collision with root package name */
    public final C4651b f17679j;

    /* renamed from: k, reason: collision with root package name */
    public final Jf.b f17680k;

    /* renamed from: l, reason: collision with root package name */
    public final Jf.b f17681l;
    public final CardCvvTokenizeApi m;
    public final Ig.r n;

    /* renamed from: o, reason: collision with root package name */
    public final Jf.b f17682o;

    /* renamed from: p, reason: collision with root package name */
    public final Jf.b f17683p;

    /* renamed from: q, reason: collision with root package name */
    public final Jf.b f17684q;

    /* renamed from: r, reason: collision with root package name */
    public final u f17685r;

    /* renamed from: s, reason: collision with root package name */
    public final C2959j f17686s;

    /* renamed from: t, reason: collision with root package name */
    public final CheckoutRememberMeFactory f17687t;
    public final ie.i u;

    /* renamed from: v, reason: collision with root package name */
    public final Jf.b f17688v;

    /* renamed from: w, reason: collision with root package name */
    public final C3705a f17689w;

    /* renamed from: x, reason: collision with root package name */
    public final C3556b f17690x;

    /* renamed from: y, reason: collision with root package name */
    public final c f17691y;

    /* renamed from: z, reason: collision with root package name */
    public final DynamicCheckoutCardScannerProvider f17692z;

    /* JADX WARN: Multi-variable type inference failed */
    public k(G8.n nVar, PaymentSession paymentSession, C4702c payPaymentSessionUseCase, C4700a createPaymentContextUseCase, M moshi, L8.a styleMapper, C4910c c4910c, C4651b redirectDelegateFactory, Jf.b bVar, Jf.b bVar2, Jf.b bVar3, CardCvvTokenizeApi cardCvvTokenizeApi, Ig.r errorResponseAdapter, Jf.b bVar4, Jf.b bVar5, Jf.b bVar6, Jf.b bVar7, C2959j c2959j, CheckoutRememberMeFactory rememberMeFactory, Jf.b bVar8, C3705a c3705a, C3556b c3556b, c cVar, DynamicCheckoutCardScannerProvider dynamicCheckoutCardScannerProvider) {
        Lazy lazy;
        C4711i c4711i;
        FlowComponentFactory.Companion.getClass();
        lazy = FlowComponentFactory.INSTANCE$delegate;
        FlowComponentFactory flowComponentFactory = (FlowComponentFactory) lazy.getValue();
        WalletComponentFactory walletComponentFactory = WalletComponentFactory.INSTANCE.getINSTANCE();
        u uVar = new u(c4910c, nVar, cardCvvTokenizeApi, errorResponseAdapter);
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        il.d b7 = J.b(A0.L(d7, ExecutorC4060d.f50774b));
        ie.i iVar = new ie.i(14);
        Intrinsics.d(paymentSession, "paymentSession");
        Intrinsics.d(payPaymentSessionUseCase, "payPaymentSessionUseCase");
        Intrinsics.d(createPaymentContextUseCase, "createPaymentContextUseCase");
        Intrinsics.d(moshi, "moshi");
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(flowComponentFactory, "flowComponentFactory");
        Intrinsics.d(walletComponentFactory, "walletComponentFactory");
        Intrinsics.d(redirectDelegateFactory, "redirectDelegateFactory");
        Intrinsics.d(cardCvvTokenizeApi, "cardCvvTokenizeApi");
        Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
        Intrinsics.d(rememberMeFactory, "rememberMeFactory");
        this.f17670a = nVar;
        this.f17671b = paymentSession;
        this.f17672c = payPaymentSessionUseCase;
        this.f17673d = createPaymentContextUseCase;
        this.f17674e = moshi;
        this.f17675f = c4910c;
        this.f17676g = flowComponentFactory;
        this.f17677h = walletComponentFactory;
        this.f17678i = X7.a.f18310a;
        this.f17679j = redirectDelegateFactory;
        this.f17680k = bVar2;
        this.f17681l = bVar3;
        this.m = cardCvvTokenizeApi;
        this.n = errorResponseAdapter;
        this.f17682o = bVar4;
        this.f17683p = bVar5;
        this.f17684q = bVar6;
        this.f17685r = uVar;
        this.f17686s = c2959j;
        this.f17687t = rememberMeFactory;
        this.u = iVar;
        this.f17688v = bVar8;
        this.f17689w = c3705a;
        this.f17690x = c3556b;
        this.f17691y = cVar;
        this.f17692z = dynamicCheckoutCardScannerProvider;
        this.f17648A = (p8.c) styleMapper.a(nVar.f5620f);
        this.f17649B = new LinkedHashMap();
        this.f17650C = new C4479d(5);
        this.f17651D = a0.c(PaymentState.Default.INSTANCE);
        this.f17652E = new ConcurrentHashMap();
        Context context = nVar.f5615a;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(Q8.b.b(getComponentLocale()));
        Unit unit = Unit.INSTANCE;
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.c(createConfigurationContext, "createConfigurationContext(...)");
        this.f17655H = createConfigurationContext;
        Lazy lazy2 = LazyKt.lazy(new U.l(5, bVar, this));
        this.f17656I = lazy2;
        Lazy lazy3 = LazyKt.lazy(new d(this, 6));
        this.f17657J = lazy3;
        Lazy lazy4 = LazyKt.lazy(new d(this, 7));
        this.f17658K = lazy4;
        this.f17659L = J.b(b7.f47216a.plus(new j(this)));
        W2.o oVar = new W2.o(3, new C1001f(1, this, k.class, "updatePaymentState", "updatePaymentState$core_standardRelease(Lcom/checkout/components/interfaces/model/PaymentState;Ljava/lang/String;)V", 0, 0));
        this.f17660M = oVar;
        Object value = lazy4.getValue();
        Intrinsics.c(value, "getValue(...)");
        this.f17661N = new a(new C0230c(1, this, k.class, "resetPaymentStateFor", "resetPaymentStateFor(Ljava/lang/String;)V", 0, 11), new C1004i(4, this, k.class, "submitComponentPayment", "submitComponentPayment$core_standardRelease(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;Lcom/checkout/components/interfaces/component/ComponentCallback;Lcom/checkout/components/interfaces/model/PayRequestPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 1), oVar, c2959j, b7, (String) value, c4910c);
        Object value2 = lazy4.getValue();
        Intrinsics.c(value2, "getValue(...)");
        String str = null;
        Object[] objArr = 0;
        String str2 = ((Boolean) lazy2.getValue()).booleanValue() ? (String) value2 : null;
        this.f17662O = new z(new C0230c(1, this, k.class, "resetPaymentStateFor", "resetPaymentStateFor(Ljava/lang/String;)V", 0, 9), new C1004i(4, this, k.class, "submitComponentPayment", "submitComponentPayment$core_standardRelease(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;Lcom/checkout/components/interfaces/component/ComponentCallback;Lcom/checkout/components/interfaces/model/PayRequestPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 0), oVar, c2959j, b7, str2 == null ? "" : str2, c4910c);
        if (((Boolean) lazy3.getValue()).booleanValue() && ((Boolean) lazy2.getValue()).booleanValue()) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            c4711i = new C4711i(applicationContext);
        } else {
            c4711i = null;
        }
        this.f17663P = c4711i;
        this.f17664Q = new J8.a(context);
        this.f17665R = LazyKt.lazy(new d(this, 8));
        boolean z5 = false;
        Object[] objArr2 = 0;
        this.f17666S = LazyKt.lazy(new d(this, 0 == true ? 1 : 0));
        this.f17667T = LazyKt.lazy(new d(this, 1));
        this.f17669V = bVar7.f8489a;
        J.x((G) c2959j.f42404c, null, null, new C0133e0(c2959j, objArr == true ? 1 : 0, 13), 3);
        if (c4711i != null) {
            Context context2 = c4711i.f54544a;
            if (c4711i.f54548e) {
                return;
            }
            try {
                str = v.h.d(context2, CollectionsKt.emptyList(), false);
            } catch (Exception unused) {
            }
            if (str == null) {
                return;
            }
            C4709g c4709g = new C4709g(objArr2 == true ? 1 : 0, c4711i);
            try {
                z5 = v.h.a(context2, str, c4709g);
            } catch (Exception unused2) {
            }
            c4711i.f54548e = z5;
            if (z5) {
                c4711i.f54547d = c4709g;
            }
        }
    }

    public static final String h(k kVar) {
        Object value = kVar.f17658K.getValue();
        Intrinsics.c(value, "getValue(...)");
        return (String) value;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:23|24))(3:25|26|(1:28))|12|(1:14)(2:18|(1:20)(2:21|22))|15|16))|36|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        r9 = com.checkout.components.interfaces.error.CheckoutErrorCode.BASE64_ENCODING_FAILED;
        r8 = r8.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        if (r8 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        r8 = "Encountered an exception during payment submission";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        r1 = new com.checkout.components.interfaces.error.CheckoutError.Integration(r8, r9, new com.checkout.components.interfaces.error.CheckoutErrorDetails.Integration(r0.f55395b, r5.f17670a.f5621g.getId(), r6.getName()));
        r5.u(com.checkout.components.interfaces.model.PaymentState.Default.INSTANCE, r6.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
        K8.c.b(r0, r1, null, 4);
        r5 = r7.f5630e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b8, code lost:
    
        if (r5 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        r5.invoke(r6, r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:11:0x002b, B:12:0x004d, B:14:0x0053, B:18:0x0061, B:20:0x0065, B:21:0x007c, B:22:0x0081, B:26:0x003c), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:11:0x002b, B:12:0x004d, B:14:0x0053, B:18:0x0061, B:20:0x0065, B:21:0x007c, B:22:0x0081, B:26:0x003c), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(W7.k r5, com.checkout.components.interfaces.api.PaymentMethodComponent r6, G8.o r7, android.support.v4.media.session.a r8, kotlin.jvm.functions.Function2 r9, Cj.c r10) {
        /*
            u8.c r0 = r5.f17675f
            boolean r1 = r10 instanceof V7.C0999d
            if (r1 == 0) goto L15
            r1 = r10
            V7.d r1 = (V7.C0999d) r1
            int r2 = r1.n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.n = r2
            goto L1a
        L15:
            V7.d r1 = new V7.d
            r1.<init>(r5, r10)
        L1a:
            java.lang.Object r10 = r1.f16837l
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.n
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            G8.o r7 = r1.f16836k
            com.checkout.components.interfaces.api.PaymentMethodComponent r6 = r1.f16835j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Exception -> L2f
            goto L4d
        L2f:
            r8 = move-exception
            goto L82
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.a(r10)
            java.lang.String r8 = r5.m(r8)     // Catch: java.lang.Exception -> L2f
            r1.f16835j = r6     // Catch: java.lang.Exception -> L2f
            r1.f16836k = r7     // Catch: java.lang.Exception -> L2f
            r1.n = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r10 = r9.invoke(r8, r1)     // Catch: java.lang.Exception -> L2f
            if (r10 != r2) goto L4d
            return r2
        L4d:
            com.checkout.components.interfaces.model.ApiCallResult r10 = (com.checkout.components.interfaces.model.ApiCallResult) r10     // Catch: java.lang.Exception -> L2f
            boolean r8 = r10 instanceof com.checkout.components.interfaces.model.ApiCallResult.Failure     // Catch: java.lang.Exception -> L2f
            if (r8 == 0) goto L61
            com.checkout.components.interfaces.model.PaymentState$Default r8 = com.checkout.components.interfaces.model.PaymentState.Default.INSTANCE     // Catch: java.lang.Exception -> L2f
            com.checkout.components.interfaces.model.ComponentName r9 = r6.getName()     // Catch: java.lang.Exception -> L2f
            java.lang.String r9 = r9.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String()     // Catch: java.lang.Exception -> L2f
            r5.u(r8, r9)     // Catch: java.lang.Exception -> L2f
            goto Lbd
        L61:
            boolean r8 = r10 instanceof com.checkout.components.interfaces.model.ApiCallResult.Success     // Catch: java.lang.Exception -> L2f
            if (r8 == 0) goto L7c
            com.checkout.components.interfaces.model.PaymentState$InProgress r8 = com.checkout.components.interfaces.model.PaymentState.InProgress.INSTANCE     // Catch: java.lang.Exception -> L2f
            com.checkout.components.interfaces.model.ComponentName r9 = r6.getName()     // Catch: java.lang.Exception -> L2f
            java.lang.String r9 = r9.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String()     // Catch: java.lang.Exception -> L2f
            r5.u(r8, r9)     // Catch: java.lang.Exception -> L2f
            com.checkout.components.interfaces.model.ApiCallResult$Success r10 = (com.checkout.components.interfaces.model.ApiCallResult.Success) r10     // Catch: java.lang.Exception -> L2f
            com.checkout.components.interfaces.model.paymentsession.PaymentSessionSubmissionResult r8 = r10.getPaymentSessionSubmissionResult()     // Catch: java.lang.Exception -> L2f
            r5.g(r6, r7, r8)     // Catch: java.lang.Exception -> L2f
            goto Lbd
        L7c:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L2f
            r8.<init>()     // Catch: java.lang.Exception -> L2f
            throw r8     // Catch: java.lang.Exception -> L2f
        L82:
            com.checkout.components.interfaces.error.CheckoutErrorCode r9 = com.checkout.components.interfaces.error.CheckoutErrorCode.BASE64_ENCODING_FAILED
            java.lang.String r8 = r8.getMessage()
            if (r8 != 0) goto L8c
            java.lang.String r8 = "Encountered an exception during payment submission"
        L8c:
            com.checkout.components.interfaces.error.CheckoutErrorDetails$Integration r10 = new com.checkout.components.interfaces.error.CheckoutErrorDetails$Integration
            java.lang.String r1 = r0.f55395b
            G8.n r2 = r5.f17670a
            com.checkout.components.interfaces.model.PaymentSessionResponse r2 = r2.f5621g
            java.lang.String r2 = r2.getId()
            com.checkout.components.interfaces.model.ComponentName r3 = r6.getName()
            r10.<init>(r1, r2, r3)
            com.checkout.components.interfaces.error.CheckoutError$Integration r1 = new com.checkout.components.interfaces.error.CheckoutError$Integration
            r1.<init>(r8, r9, r10)
            com.checkout.components.interfaces.model.PaymentState$Default r8 = com.checkout.components.interfaces.model.PaymentState.Default.INSTANCE
            com.checkout.components.interfaces.model.ComponentName r9 = r6.getName()
            java.lang.String r9 = r9.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String()
            r5.u(r8, r9)
            r5 = 4
            r8 = 0
            K8.c.b(r0, r1, r8, r5)
            kotlin.jvm.functions.Function2 r5 = r7.f5630e
            if (r5 == 0) goto Lbd
            r5.invoke(r6, r1)
        Lbd:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.i(W7.k, com.checkout.components.interfaces.api.PaymentMethodComponent, G8.o, android.support.v4.media.session.a, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(W7.k r17, com.checkout.components.interfaces.api.PaymentMethodComponent r18, G8.o r19, android.support.v4.media.session.a r20, java.lang.String r21, Cj.c r22) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.j(W7.k, com.checkout.components.interfaces.api.PaymentMethodComponent, G8.o, android.support.v4.media.session.a, java.lang.String, Cj.c):java.lang.Object");
    }

    public final G8.o a(G8.p pVar) {
        G8.o oVar;
        if (pVar == null || (oVar = pVar.f5636b) == null) {
            oVar = this.f17670a.f5624j;
        }
        Continuation continuation = null;
        if (oVar != null) {
            Function2 function2 = oVar.f5634i;
            if (function2 != null) {
                oVar = new G8.o(oVar.f5626a, oVar.f5627b, oVar.f5628c, oVar.f5629d, oVar.f5630e, oVar.f5631f, oVar.f5632g, oVar.f5633h, new F(this, function2, continuation, 16));
            }
        } else {
            oVar = null;
        }
        if (oVar != null) {
            return oVar;
        }
        G8.o oVar2 = G8.o.f5625j;
        return G8.o.f5625j;
    }

    public final K8.b b(ComponentName componentName) {
        return new K8.b(this.f17675f.f55395b, this.f17671b.getId(), componentName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0175, code lost:
    
        if (r12 == null) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.checkout.components.card.CardComponent c(G8.o r36, boolean r37, G8.p r38, boolean r39, U.m r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.c(G8.o, boolean, G8.p, boolean, U.m, boolean):com.checkout.components.card.CardComponent");
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final PaymentMethodComponent create(ComponentName.Flow componentName, G8.p pVar) {
        PhoneNetworkEntity phone;
        int collectionSizeOrDefault;
        Intrinsics.d(componentName, "componentName");
        LinkedHashMap linkedHashMap = this.f17649B;
        boolean isEmpty = linkedHashMap.isEmpty();
        G8.n nVar = this.f17670a;
        if (isEmpty) {
            List<PaymentMethod> paymentMethods = this.f17671b.getPaymentMethods();
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(paymentMethods, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = paymentMethods.iterator();
            while (it.hasNext()) {
                arrayList.add(new PaymentMethodName(((PaymentMethod) it.next()).getType()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                if (!Intrinsics.areEqual((PaymentMethodName) obj, PaymentMethodName.INSTANCE.getRememberMe())) {
                    arrayList2.add(obj);
                }
            }
            Map map = (Map) this.f17666S.getValue();
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                PaymentMethodName paymentMethodName = (PaymentMethodName) obj2;
                PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
                if (Intrinsics.areEqual(paymentMethodName, companion.getCard()) || Intrinsics.areEqual(paymentMethodName, companion.getGooglePay()) || map.containsKey(paymentMethodName.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String()) || (Intrinsics.areEqual(paymentMethodName, companion.getStoredCard()) && r())) {
                    arrayList3.add(obj2);
                }
            }
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                PaymentMethodName paymentMethodName2 = (PaymentMethodName) obj3;
                d(paymentMethodName2, pVar == null ? (G8.p) nVar.f5622h.get(paymentMethodName2) : pVar, false, false);
            }
        }
        G8.o a2 = a(pVar);
        q1.t b7 = AbstractC4864c.b(getComponentLocale());
        Map map2 = nVar.f5619e;
        Phone phone2 = null;
        Map map3 = map2 != null ? (Map) map2.get(getComponentLocale()) : null;
        K8.b b8 = b(ComponentName.Flow.INSTANCE);
        PaymentMethod e10 = e();
        String email = e10 != null ? e10.getEmail() : null;
        PaymentMethod e11 = e();
        if (e11 != null && (phone = e11.getPhone()) != null) {
            phone2 = new Phone(phone.getCountryCode(), phone.getNumber());
        }
        return this.f17676g.create$core_standardRelease(new p8.d(linkedHashMap, this.f17648A, this.f17655H, b7, map3, a2, b8, f(AbstractC4864c.a(pVar, this.f17680k, email, phone2, k()), a2, this.f17688v.f8489a), this.f17650C, this.f17675f, this.f17664Q, k()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04b5  */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v5, types: [m9.k] */
    /* JADX WARN: Type inference failed for: r32v9 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4, types: [m9.k] */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4, types: [m9.k] */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r35v4, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r35v6 */
    /* JADX WARN: Type inference failed for: r36v3 */
    /* JADX WARN: Type inference failed for: r36v4, types: [Kj.n] */
    /* JADX WARN: Type inference failed for: r36v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.checkout.components.interfaces.api.PaymentMethodComponent d(com.checkout.components.interfaces.model.PaymentMethodName r45, G8.p r46, boolean r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 1683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.d(com.checkout.components.interfaces.model.PaymentMethodName, G8.p, boolean, boolean):com.checkout.components.interfaces.api.PaymentMethodComponent");
    }

    public final PaymentMethod e() {
        Object obj;
        Iterator<T> it = this.f17671b.getPaymentMethods().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((PaymentMethod) obj).getType(), PaymentMethodName.INSTANCE.getRememberMe().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String())) {
                break;
            }
        }
        return (PaymentMethod) obj;
    }

    public final CheckoutRememberMe f(G8.v vVar, G8.o oVar, boolean z5) {
        Continuation continuation = null;
        if (!q()) {
            return null;
        }
        if (this.f17668U == null) {
            PaymentMethod e10 = e();
            boolean z6 = (e10 != null ? Intrinsics.areEqual(e10.getCaptureCvv(), Boolean.TRUE) : false) || this.f17681l.f8489a;
            PaymentMethod e11 = e();
            F9.c cVar = new F9.c(vVar.f5667a, vVar.f5668b, vVar.f5669c, vVar.f5670d, z5, z6, (e11 != null ? Intrinsics.areEqual(e11.getHidePrefilledData(), Boolean.TRUE) : false) || this.f17682o.f8489a, this.f17683p.f8489a);
            C0230c c0230c = new C0230c(1, this, k.class, "handleRememberMePayment", "handleRememberMePayment$core_standardRelease(Lcom/checkout/components/interfaces/model/PayRequestPayload$RememberMe;)V", 0, 12);
            PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
            PaymentMethodName rememberMe = companion.getRememberMe();
            W4.p pVar = new W4.p(3);
            PaymentSession paymentSession = this.f17671b;
            ArrayList a2 = AbstractC3293h.a(vVar, rememberMe, paymentSession, pVar);
            List<CardTypeName> list = vVar.f5670d;
            if (list == null) {
                list = CardTypeName.INSTANCE.getEntries();
            }
            List<CardTypeName> list2 = list;
            G8.n nVar = this.f17670a;
            Map map = nVar.f5619e;
            Map<ComponentTranslationKey, String> map2 = map != null ? (Map) map.get(getComponentLocale()) : null;
            Locale componentLocale = getComponentLocale();
            f fVar = new f(this, oVar, 1);
            f fVar2 = new f(this, oVar, 2);
            Function2 function2 = oVar.f5631f;
            K k10 = function2 != null ? new K(function2, null, 0) : null;
            Function2 function22 = oVar.f5634i;
            U.f fVar3 = function22 != null ? new U.f(this, function22, continuation, 2) : null;
            Function1 function1 = oVar.f5632g;
            F9.b bVar = new F9.b(fVar, fVar2, k10, fVar3, function1 != null ? new C0164u0(1, function1) : null);
            K8.b b7 = b(companion.getRememberMe());
            Locale componentLocale2 = getComponentLocale();
            Map map3 = nVar.f5619e;
            this.f17668U = this.f17687t.create(cVar, c0230c, a2, list2, this.f17651D, componentLocale, map2, this.f17655H, bVar, new g(this, oVar, 2), b7, this.f17675f, this.f17659L, Rj.J.K(this.f17655H, componentLocale2, map3 != null ? (Map) map3.get(getComponentLocale()) : null, nVar.f5620f, this.m, nVar.f5616b, this.n, this.f17675f, paymentSession.getId()));
        }
        CheckoutRememberMe checkoutRememberMe = this.f17668U;
        if (checkoutRememberMe != null) {
            return checkoutRememberMe;
        }
        Intrinsics.k("rememberMe");
        throw null;
    }

    public final void g(PaymentMethodComponent paymentMethodComponent, G8.o oVar, PaymentSessionSubmissionResult paymentSessionSubmissionResult) {
        try {
            if (this.f17690x != null) {
            }
            p(paymentMethodComponent, C3556b.b(paymentSessionSubmissionResult), oVar);
        } catch (Exception e10) {
            CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.SUBMISSION_PARSE_ERROR;
            String message = e10.getMessage();
            if (message == null) {
                message = "Failed to parse payment submission result";
            }
            C4910c c4910c = this.f17675f;
            CheckoutError.Integration integration = new CheckoutError.Integration(message, checkoutErrorCode, new CheckoutErrorDetails.Integration(c4910c.f55395b, this.f17670a.f5621g.getId(), paymentMethodComponent.getName()));
            String X10 = kotlin.jvm.internal.k.X(e10);
            u(PaymentState.Default.INSTANCE, paymentMethodComponent.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
            K8.c.b(c4910c, integration, X10, 4);
            Function2 function2 = oVar.f5630e;
            if (function2 != null) {
                function2.invoke(paymentMethodComponent, integration);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final Locale getComponentLocale() {
        Locale locale = this.f17670a.f5618d;
        if (locale != null) {
            return locale;
        }
        String locale2 = this.f17671b.getLocale();
        Intrinsics.d(locale2, "<this>");
        switch (locale2.hashCode()) {
            case -1274560964:
                if (locale2.equals("fil-PH")) {
                    return Locale.Fil.INSTANCE;
                }
                break;
            case 3121:
                if (locale2.equals("ar")) {
                    return Locale.Ar.INSTANCE;
                }
                break;
            case 3239:
                if (locale2.equals("el")) {
                    return Locale.El.INSTANCE;
                }
                break;
            case 95287255:
                if (locale2.equals("da-DK")) {
                    return Locale.Da.INSTANCE;
                }
                break;
            case 95406413:
                if (locale2.equals("de-DE")) {
                    return Locale.De.INSTANCE;
                }
                break;
            case 96598143:
                if (locale2.equals("en-GB")) {
                    return Locale.En.INSTANCE;
                }
                break;
            case 96747053:
                if (locale2.equals("es-ES")) {
                    return Locale.Es.INSTANCE;
                }
                break;
            case 97372685:
                if (locale2.equals("fi-FI")) {
                    return Locale.Fi.INSTANCE;
                }
                break;
            case 97640813:
                if (locale2.equals("fr-FR")) {
                    return Locale.Fr.INSTANCE;
                }
                break;
            case 99219825:
                if (locale2.equals("hi-IN")) {
                    return Locale.Hi.INSTANCE;
                }
                break;
            case 99994381:
                if (locale2.equals("id-ID")) {
                    return Locale.Id.INSTANCE;
                }
                break;
            case 100471053:
                if (locale2.equals("it-IT")) {
                    return Locale.It.INSTANCE;
                }
                break;
            case 100828572:
                if (locale2.equals("ja-JP")) {
                    return Locale.Ja.INSTANCE;
                }
                break;
            case 104135475:
                if (locale2.equals("ms-MY")) {
                    return Locale.Ms.INSTANCE;
                }
                break;
            case 104552570:
                if (locale2.equals("nb-NO")) {
                    return Locale.Nb.INSTANCE;
                }
                break;
            case 104850477:
                if (locale2.equals("nl-NL")) {
                    return Locale.Nl.INSTANCE;
                }
                break;
            case 106935917:
                if (locale2.equals("pt-PT")) {
                    return Locale.Pt.INSTANCE;
                }
                break;
            case 109766140:
                if (locale2.equals("sv-SE")) {
                    return Locale.Sv.INSTANCE;
                }
                break;
            case 110272621:
                if (locale2.equals("th-TH")) {
                    return Locale.Th.INSTANCE;
                }
                break;
            case 112149522:
                if (locale2.equals("vi-VN")) {
                    return Locale.Vi.INSTANCE;
                }
                break;
            case 115813226:
                if (locale2.equals("zh-CN")) {
                    return Locale.Zh.INSTANCE;
                }
                break;
            case 115813378:
                if (locale2.equals("zh-HK")) {
                    return Locale.ZhHk.INSTANCE;
                }
                break;
            case 115813762:
                if (locale2.equals("zh-TW")) {
                    return Locale.ZhTw.INSTANCE;
                }
                break;
        }
        return new Locale.Customised(locale2);
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final void handleActivityResult(int i10, String paymentData) {
        String str;
        C4910c c4910c = this.f17675f;
        Intrinsics.d(paymentData, "paymentData");
        G8.o componentCallback = this.f17677h.getComponentCallback();
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        Object obj = this.f17649B.get(companion.getGooglePay());
        Intrinsics.b(obj, "null cannot be cast to non-null type com.checkout.components.wallet.WalletComponent");
        WalletComponent walletComponent = (WalletComponent) obj;
        try {
            GooglePayResponseStatus fromCode = GooglePayResponseStatus.INSTANCE.fromCode(i10);
            try {
                if (fromCode == GooglePayResponseStatus.SUCCESS) {
                    J.x(this.f17659L, null, null, new C0134f(this, walletComponent, componentCallback, n(paymentData), null, 3), 3);
                    return;
                }
                u(PaymentState.Default.INSTANCE, companion.getGooglePay().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
                if (GooglePayResponseStatus.CANCELLED == fromCode) {
                    CheckoutError.PaymentMethod paymentMethod = new CheckoutError.PaymentMethod("Google Pay payment request was cancelled", CheckoutErrorCode.PAYMENT_CANCELLED, com.checkout.components.interfaces.error.a.e(b(companion.getGooglePay()), null));
                    Function2 function2 = componentCallback.f5630e;
                    if (function2 != null) {
                        function2.invoke(walletComponent, paymentMethod);
                        return;
                    }
                    return;
                }
                CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.PAYMENT_REQUEST_FAILED;
                if (fromCode == null || (str = fromCode.toString()) == null) {
                    str = "code: " + i10;
                }
                CheckoutError.PaymentMethod paymentMethod2 = new CheckoutError.PaymentMethod("Google Pay payment request failed with status: " + str, checkoutErrorCode, com.checkout.components.interfaces.error.a.e(b(companion.getGooglePay()), null));
                K8.c.b(c4910c, paymentMethod2, null, 6);
                Function2 function22 = componentCallback.f5630e;
                if (function22 != null) {
                    function22.invoke(walletComponent, paymentMethod2);
                }
            } catch (CheckoutError e10) {
                e = e10;
                CheckoutError checkoutError = e;
                u(PaymentState.Default.INSTANCE, PaymentMethodName.INSTANCE.getGooglePay().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
                K8.c.b(c4910c, checkoutError, null, 6);
                Function2 function23 = componentCallback.f5630e;
                if (function23 != null) {
                    function23.invoke(walletComponent, checkoutError);
                }
            }
        } catch (CheckoutError e11) {
            e = e11;
        }
    }

    public final boolean k() {
        return this.f17684q.f8489a && this.f17688v.f8489a;
    }

    public final k9.b l() {
        Object obj = this.f17649B.get(PaymentMethodName.INSTANCE.getStoredCard());
        if (obj instanceof k9.b) {
            return (k9.b) obj;
        }
        return null;
    }

    public final String m(android.support.v4.media.session.a aVar) {
        if (aVar == null) {
            return "";
        }
        try {
            byte[] bytes = s(aVar).getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "getBytes(...)");
            String encodeToString = Base64.encodeToString(bytes, 2);
            return encodeToString == null ? "" : encodeToString;
        } catch (Exception e10) {
            throw new Exception(C.p("Failed to encode payment request to base64 : ", kotlin.jvm.internal.w.f50902a.b(e10.getClass()).v()), e10);
        }
    }

    public final String n(String str) {
        PaymentDataJson paymentDataJson = (PaymentDataJson) this.f17674e.a(PaymentDataJson.class).fromJson(str);
        if (paymentDataJson != null) {
            return paymentDataJson.f25710a.f25712a.f25714a;
        }
        throw new CheckoutError.Internal("Invalid Google Pay payment data", CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED, com.checkout.components.interfaces.error.a.b(b(PaymentMethodName.INSTANCE.getGooglePay())));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(com.checkout.components.interfaces.api.PaymentMethodComponent r17, G8.o r18, com.checkout.components.interfaces.model.PayRequestPayload r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.o(com.checkout.components.interfaces.api.PaymentMethodComponent, G8.o, com.checkout.components.interfaces.model.PayRequestPayload, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(com.checkout.components.interfaces.api.PaymentMethodComponent r25, l8.b r26, G8.o r27) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.k.p(com.checkout.components.interfaces.api.PaymentMethodComponent, l8.b, G8.o):void");
    }

    public final boolean q() {
        List<PaymentMethod> paymentMethods = this.f17671b.getPaymentMethods();
        if ((paymentMethods instanceof Collection) && paymentMethods.isEmpty()) {
            return false;
        }
        Iterator<T> it = paymentMethods.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((PaymentMethod) it.next()).getType(), PaymentMethodName.INSTANCE.getRememberMe().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String())) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        List<PaymentMethod> paymentMethods = this.f17671b.getPaymentMethods();
        if ((paymentMethods instanceof Collection) && paymentMethods.isEmpty()) {
            return false;
        }
        Iterator<T> it = paymentMethods.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((PaymentMethod) it.next()).getType(), PaymentMethodName.INSTANCE.getStoredCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String())) {
                return !q() || k();
            }
        }
        return false;
    }

    public final String s(android.support.v4.media.session.a request) {
        String json;
        Intrinsics.d(request, "request");
        try {
            boolean z5 = request instanceof PayPaymentSessionRequest$Card;
            M m = this.f17674e;
            if (z5) {
                json = m.a(PayPaymentSessionRequest$Card.class).toJson(request);
            } else if (request instanceof PayPaymentSessionRequest$GooglePay) {
                json = m.a(PayPaymentSessionRequest$GooglePay.class).toJson(request);
            } else if (request instanceof PayPaymentSessionRequest$RememberMe) {
                json = m.a(PayPaymentSessionRequest$RememberMe.class).toJson(request);
            } else if (request instanceof C4024a) {
                json = m.a(C4024a.class).toJson(request);
            } else {
                if (!(request instanceof PayPaymentSessionRequest$StoredCard)) {
                    throw new NoWhenBranchMatchedException();
                }
                json = m.a(PayPaymentSessionRequest$StoredCard.class).toJson(request);
            }
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e10) {
            throw new Exception(B.m("Failed to serialize ", kotlin.jvm.internal.w.f50902a.b(request.getClass()).v(), " to JSON"), e10);
        }
    }

    public final Object t(PaymentMethodComponent paymentMethodComponent, G8.o oVar, PayRequestPayload payRequestPayload, Continuation continuation) {
        u(PaymentState.InProgress.INSTANCE, paymentMethodComponent.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
        Object o3 = o(paymentMethodComponent, oVar, payRequestPayload, continuation);
        return o3 == Bj.h.getCOROUTINE_SUSPENDED() ? o3 : Unit.INSTANCE;
    }

    public final void u(PaymentState state, String str) {
        Object value;
        l0 l0Var;
        Object value2;
        Object value3;
        l0 l0Var2;
        Object value4;
        l0 l0Var3;
        Object value5;
        Object value6;
        l0 l0Var4;
        Object value7;
        Intrinsics.d(state, "state");
        boolean z5 = state instanceof PaymentState.Declined;
        l0 l0Var5 = this.f17651D;
        ConcurrentHashMap concurrentHashMap = this.f17652E;
        if (!z5) {
            Collection<InterfaceC3432T> values = concurrentHashMap.values();
            Intrinsics.c(values, "<get-values>(...)");
            for (InterfaceC3432T interfaceC3432T : values) {
                Intrinsics.checkNotNull(interfaceC3432T);
                do {
                    l0Var = (l0) interfaceC3432T;
                    value2 = l0Var.getValue();
                } while (!l0Var.h(value2, state));
            }
            do {
                value = l0Var5.getValue();
            } while (!l0Var5.h(value, state));
            return;
        }
        PaymentState.Declined declined = (PaymentState.Declined) state;
        InterfaceC3432T interfaceC3432T2 = str != null ? (InterfaceC3432T) concurrentHashMap.get(str) : null;
        if (interfaceC3432T2 == null) {
            do {
                value3 = l0Var5.getValue();
            } while (!l0Var5.h(value3, declined));
            Collection<InterfaceC3432T> values2 = concurrentHashMap.values();
            Intrinsics.c(values2, "<get-values>(...)");
            for (InterfaceC3432T interfaceC3432T3 : values2) {
                Intrinsics.checkNotNull(interfaceC3432T3);
                do {
                    l0Var2 = (l0) interfaceC3432T3;
                    value4 = l0Var2.getValue();
                } while (!l0Var2.h(value4, PaymentState.Default.INSTANCE));
            }
            return;
        }
        do {
            l0Var3 = (l0) interfaceC3432T2;
            value5 = l0Var3.getValue();
        } while (!l0Var3.h(value5, declined));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (InterfaceC3432T interfaceC3432T4 : linkedHashMap.values()) {
            do {
                l0Var4 = (l0) interfaceC3432T4;
                value7 = l0Var4.getValue();
            } while (!l0Var4.h(value7, PaymentState.Default.INSTANCE));
        }
        do {
            value6 = l0Var5.getValue();
        } while (!l0Var5.h(value6, PaymentState.Default.INSTANCE));
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final PaymentMethodComponent create(PaymentMethodName componentName, G8.p pVar) {
        Intrinsics.d(componentName, "componentName");
        String paymentMethodName = componentName.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String();
        Intrinsics.d(paymentMethodName, "paymentMethodName");
        if (!Intrinsics.areEqual(paymentMethodName, PaymentMethodName.INSTANCE.getRememberMe().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String())) {
            List<PaymentMethod> paymentMethods = this.f17671b.getPaymentMethods();
            if (!(paymentMethods instanceof Collection) || !paymentMethods.isEmpty()) {
                Iterator<T> it = paymentMethods.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((PaymentMethod) it.next()).getType(), paymentMethodName)) {
                        if (!Intrinsics.areEqual(paymentMethodName, PaymentMethodName.INSTANCE.getStoredCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String()) || r()) {
                            Object obj = AbstractC4864c.f55144a;
                            if (((PaymentMethodName) ((Map) AbstractC4864c.f55145b.getValue()).get(paymentMethodName)) != null || ((Map) this.f17666S.getValue()).containsKey(paymentMethodName)) {
                                if (pVar == null) {
                                    pVar = (G8.p) this.f17670a.f5622h.get(componentName);
                                }
                                return d(componentName, pVar, true, true);
                            }
                        }
                    }
                }
            }
        }
        CheckoutError.Integration a2 = com.checkout.components.interfaces.error.a.a(b(componentName));
        K8.c.b(this.f17675f, a2, null, 6);
        throw a2;
    }

    @Override // com.checkout.components.interfaces.api.StandaloneComponentFactory
    public final StandaloneComponent create(StandaloneComponentName componentName) {
        Intrinsics.d(componentName, "componentName");
        return this.f17685r.create(componentName);
    }
}
