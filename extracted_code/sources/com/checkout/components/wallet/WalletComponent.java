package com.checkout.components.wallet;

import B.F;
import T0.C0929t0;
import W7.p;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.component.BasePaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.wallet.GooglePayMediator;
import com.checkout.components.wallet.common.CurrencyExtensionsKt;
import com.checkout.components.wallet.data.model.Currency;
import com.checkout.components.wallet.ui.WalletComponentViewRenderer;
import com.checkout.components.wallet.ui.model.WalletComponentConfig;
import com.checkout.components.wallet.wrapper.GooglePayFlowCoordinator;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dl.J;
import dl.W;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import il.o;
import io.sentry.SentryEvent;
import kl.C4061e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u000bH\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020\u000bH\u0001¢\u0006\u0004\b'\u0010!R!\u0010/\u001a\u00020)8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010!\u001a\u0004\b,\u0010-R\"\u00106\u001a\u0004\u0018\u0001008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010!\u001a\u0004\b3\u00104R\u001a\u0010<\u001a\u0002078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/checkout/components/wallet/WalletComponent;", "Lcom/checkout/components/interfaces/component/BasePaymentMethodComponent;", "Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;", "config", "Lcom/checkout/components/wallet/GooglePayMediator$Companion$Factory;", "mediatorFactory", "<init>", "(Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;Lcom/checkout/components/wallet/GooglePayMediator$Companion$Factory;)V", "(Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;)V", "Lcom/checkout/components/interfaces/error/CheckoutError;", UiComponentContainer.RESULT_ERROR, "", "handleCoordinatorError", "(Lcom/checkout/components/interfaces/error/CheckoutError;)V", "", "isAvailable", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Render", "(Lh0/o;I)V", "tokenize", "submit", "isValid", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "updateDetails", "update", "(Lcom/checkout/components/interfaces/model/UpdateDetails;)V", "Lkotlin/Pair;", "", "Lcom/checkout/components/wallet/data/model/Currency;", "validateUpdateDetails$wallet_standardRelease", "(Lcom/checkout/components/interfaces/model/UpdateDetails;)Lkotlin/Pair;", "validateUpdateDetails", "invokePaymentAttempt$wallet_standardRelease", "()V", "invokePaymentAttempt", "Landroid/view/View;", "container", "provideView", "(Landroid/view/View;)Landroid/view/View;", "handleComponentNotChecked$wallet_standardRelease", "handleComponentNotChecked", "Lcom/checkout/components/wallet/ui/WalletComponentViewRenderer;", "b", "Lkotlin/Lazy;", "getRenderer$wallet_standardRelease", "()Lcom/checkout/components/wallet/ui/WalletComponentViewRenderer;", "getRenderer$wallet_standardRelease$annotations", "renderer", "Lcom/checkout/components/wallet/GooglePayMediator;", "c", "Lcom/checkout/components/wallet/GooglePayMediator;", "getMediator$wallet_standardRelease", "()Lcom/checkout/components/wallet/GooglePayMediator;", "getMediator$wallet_standardRelease$annotations", "mediator", "Lcom/checkout/components/interfaces/model/ComponentName;", "d", "Lcom/checkout/components/interfaces/model/ComponentName;", "getName", "()Lcom/checkout/components/interfaces/model/ComponentName;", "name", "Companion", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WalletComponent extends BasePaymentMethodComponent {
    public static final int $stable = 8;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private final WalletComponentConfig f26456a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Lazy renderer;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GooglePayMediator mediator;

    /* renamed from: d, reason: collision with root package name */
    private final PaymentMethodName f26459d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletComponent(WalletComponentConfig config, GooglePayMediator.Companion.Factory mediatorFactory) {
        super(config.getComponentCallback());
        Intrinsics.d(config, "config");
        Intrinsics.d(mediatorFactory, "mediatorFactory");
        this.f26456a = config;
        this.renderer = LazyKt.lazy(new com.deliveryhero.perseus.e(12, this));
        this.mediator = mediatorFactory.create(new p(21, this));
        GooglePayFlowCoordinator googlePayFlowCoordinator = config.getGooglePayFlowCoordinator();
        if (googlePayFlowCoordinator != null) {
            googlePayFlowCoordinator.setErrorCallback$wallet_standardRelease(new e(this));
        }
        this.f26459d = PaymentMethodName.INSTANCE.getGooglePay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(WalletComponent walletComponent, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        walletComponent.Render(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getMediator$wallet_standardRelease$annotations() {
    }

    public static /* synthetic */ void getRenderer$wallet_standardRelease$annotations() {
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2115322962);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            AbstractC2205j0.g(this.f26456a.getHostActivityProvider$wallet_standardRelease(), c3507s, 8);
            getRenderer$wallet_standardRelease().Render(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(i10, 5, this);
        }
    }

    /* renamed from: getMediator$wallet_standardRelease, reason: from getter */
    public final GooglePayMediator getMediator() {
        return this.mediator;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public ComponentName getName() {
        return this.f26459d;
    }

    public final WalletComponentViewRenderer getRenderer$wallet_standardRelease() {
        return (WalletComponentViewRenderer) this.renderer.getValue();
    }

    public final void handleComponentNotChecked$wallet_standardRelease() {
        K8.a logDetails = this.f26456a.getLogDetails();
        Intrinsics.d(logDetails, "<this>");
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.COMPONENT_IS_AVAILABLE_NOT_CHECKED;
        K8.b bVar = (K8.b) logDetails;
        ComponentName componentName = bVar.f9098c;
        CheckoutError.Integration integration = new CheckoutError.Integration("Use 'isAvailable' method to ensure that you can use component " + componentName, checkoutErrorCode, new CheckoutErrorDetails.Integration(bVar.f9096a, bVar.f9097b, componentName));
        K8.c.b(this.f26456a.getLogger(), integration, null, 6);
        Function2 function2 = getComponentCallback().f5630e;
        if (function2 != null) {
            function2.invoke(this, integration);
        }
    }

    public final void handleCoordinatorError(CheckoutError error) {
        Intrinsics.d(error, "error");
        Function2 function2 = getComponentCallback().f5630e;
        if (function2 != null) {
            function2.invoke(this, error);
        }
    }

    public final void invokePaymentAttempt$wallet_standardRelease() {
        C4061e c4061e = W.f42970a;
        J.x(J.b(o.f47249a), null, null, new g(this, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        if (((java.lang.Boolean) r5).booleanValue() != true) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isAvailable(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.checkout.components.wallet.h
            if (r0 == 0) goto L13
            r0 = r5
            com.checkout.components.wallet.h r0 = (com.checkout.components.wallet.h) r0
            int r1 = r0.f26541c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26541c = r1
            goto L18
        L13:
            com.checkout.components.wallet.h r0 = new com.checkout.components.wallet.h
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f26539a
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f26541c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.checkout.components.wallet.GooglePayMediator r5 = r4.mediator
            if (r5 == 0) goto L4a
            r0.f26541c = r3
            java.lang.Object r5 = r5.isGooglePayReady(r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != r3) goto L4a
            goto L4b
        L4a:
            r3 = 0
        L4b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.wallet.WalletComponent.isAvailable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.Validatable
    public Object isValid(Continuation<? super Boolean> continuation) {
        return Boolean.FALSE;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, -94830484, new F(28, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public Object submit(Continuation<? super Unit> continuation) {
        Function2 function2 = getComponentCallback().f5630e;
        if (function2 != null) {
            function2.invoke(this, com.checkout.components.interfaces.error.a.d(this.f26456a.getLogDetails()));
        }
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.Tokenizable
    public Object tokenize(Continuation<? super Unit> continuation) {
        Function2 function2 = getComponentCallback().f5630e;
        if (function2 != null) {
            function2.invoke(this, com.checkout.components.interfaces.error.a.d(this.f26456a.getLogDetails()));
        }
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
        Pair<String, Currency> validateUpdateDetails$wallet_standardRelease = validateUpdateDetails$wallet_standardRelease(updateDetails);
        if (validateUpdateDetails$wallet_standardRelease == null) {
            return;
        }
        String str = (String) validateUpdateDetails$wallet_standardRelease.f50799a;
        Currency currency = (Currency) validateUpdateDetails$wallet_standardRelease.f50800b;
        GooglePayMediator googlePayMediator = this.mediator;
        if (googlePayMediator != null) {
            googlePayMediator.update(str, currency);
        }
        Function1<UpdateDetails, Unit> onUpdateDetails$wallet_standardRelease = this.f26456a.getOnUpdateDetails$wallet_standardRelease();
        if (onUpdateDetails$wallet_standardRelease != null) {
            onUpdateDetails$wallet_standardRelease.invoke(updateDetails);
        }
    }

    public final Pair<String, Currency> validateUpdateDetails$wallet_standardRelease(UpdateDetails updateDetails) {
        Currency currency;
        Intrinsics.d(updateDetails, "updateDetails");
        String currency2 = updateDetails.getCurrency();
        if (currency2 == null || (currency = CurrencyExtensionsKt.toCurrency(currency2)) == null) {
            currency = CurrencyExtensionsKt.toCurrency(this.f26456a.getPaymentSession().getCurrency());
        }
        String message = ErrorMessages.INSTANCE.createUpdateDetailsParameterInvalidMessage(updateDetails.getAmount(), currency);
        if (updateDetails.getAmount() <= 0) {
            Function2 function2 = getComponentCallback().f5630e;
            if (function2 != null) {
                K8.a logDetails = this.f26456a.getLogDetails();
                Intrinsics.d(logDetails, "<this>");
                Intrinsics.d(message, "message");
                function2.invoke(this, new CheckoutError.Validation(message, CheckoutErrorCode.UPDATE_PARAMETER_INVALID, com.checkout.components.interfaces.error.a.e(logDetails, null)));
                return null;
            }
        } else if (currency == Currency.UNKNOWN) {
            K8.a logDetails2 = this.f26456a.getLogDetails();
            Intrinsics.d(logDetails2, "<this>");
            CheckoutError.PaymentMethod paymentMethod = new CheckoutError.PaymentMethod(ErrorMessages.INVALID_CURRENCY, CheckoutErrorCode.CONFIGURATION_INVALID, com.checkout.components.interfaces.error.a.e(logDetails2, null));
            K8.c.b(this.f26456a.getLogger(), paymentMethod, null, 6);
            Function2 function22 = getComponentCallback().f5630e;
            if (function22 != null) {
                function22.invoke(this, paymentMethod);
                return null;
            }
        } else {
            try {
                return new Pair<>(CurrencyExtensionsKt.getFormattedAmount(updateDetails.getAmount(), currency), currency);
            } catch (Exception e10) {
                String message2 = "Failed to format amount " + updateDetails.getAmount() + " for currency " + currency + ": " + e10.getMessage();
                Function2 function23 = getComponentCallback().f5630e;
                if (function23 != null) {
                    K8.a logDetails3 = this.f26456a.getLogDetails();
                    Intrinsics.d(logDetails3, "<this>");
                    Intrinsics.d(message2, "message");
                    function23.invoke(this, new CheckoutError.Validation(message2, CheckoutErrorCode.UPDATE_PARAMETER_INVALID, com.checkout.components.interfaces.error.a.e(logDetails3, null)));
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalletComponentViewRenderer a(WalletComponent walletComponent) {
        return new WalletComponentViewRenderer(walletComponent.f26456a, walletComponent.mediator, new j(walletComponent), new k(walletComponent), walletComponent);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001J'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJK\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/wallet/WalletComponent$Companion;", "", "Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "component", "Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;", "config", "", "errorMessage", "", "handlePaymentAttemptError$wallet_standardRelease", "(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;Ljava/lang/String;)V", "handlePaymentAttemptError", "LK8/c;", SentryEvent.JsonKeys.LOGGER, "LK8/a;", "logDetails", "Lkotlin/Function2;", "Lcom/checkout/components/interfaces/error/CheckoutError;", "onError", "(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;LK8/c;LK8/a;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final void handlePaymentAttemptError$wallet_standardRelease(PaymentMethodComponent component, K8.c logger, K8.a logDetails, Function2 onError, String errorMessage) {
            Intrinsics.d(component, "component");
            Intrinsics.d(logger, "logger");
            Intrinsics.d(logDetails, "logDetails");
            Intrinsics.d(errorMessage, "errorMessage");
            CheckoutError.PaymentMethod paymentMethod = new CheckoutError.PaymentMethod(errorMessage, CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED, com.checkout.components.interfaces.error.a.e(logDetails, null));
            K8.c.b(logger, paymentMethod, null, 6);
            if (onError != null) {
                onError.invoke(component, paymentMethod);
            }
        }

        public final void handlePaymentAttemptError$wallet_standardRelease(PaymentMethodComponent component, WalletComponentConfig config, String errorMessage) {
            Intrinsics.d(component, "component");
            Intrinsics.d(config, "config");
            Intrinsics.d(errorMessage, "errorMessage");
            handlePaymentAttemptError$wallet_standardRelease(component, config.getLogger(), config.getLogDetails(), config.getComponentCallback().f5630e, errorMessage);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WalletComponent(WalletComponentConfig config) {
        this(config, new GooglePayMediator.Companion.Factory(config));
        Intrinsics.d(config, "config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(WalletComponent walletComponent, String errorMessage) {
        Intrinsics.d(errorMessage, "errorMessage");
        C4061e c4061e = W.f42970a;
        J.x(J.b(o.f47249a), null, null, new i(walletComponent, errorMessage, null), 3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(WalletComponent walletComponent, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            walletComponent.Render(c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
