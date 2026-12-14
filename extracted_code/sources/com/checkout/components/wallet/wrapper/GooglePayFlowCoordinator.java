package com.checkout.components.wallet.wrapper;

import android.content.Context;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.l0;
import androidx.lifecycle.n0;
import com.checkout.components.interfaces.component.FlowCoordinator;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.wallet.ErrorMessages;
import com.checkout.components.wallet.googlepay.GooglePayLifecycleObserver;
import i.AbstractC3615b;
import i.InterfaceC3622i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t2.C4843a;
import v2.C5016b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;", "Lcom/checkout/components/interfaces/component/FlowCoordinator;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "", "", "handleActivityResult", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "Li/b;", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/wallet/PaymentData;", "getPaymentDataLauncher$wallet_standardRelease", "()Li/b;", "getPaymentDataLauncher", "Lkotlin/Function1;", "Lcom/checkout/components/interfaces/error/CheckoutError;", "a", "Lkotlin/jvm/functions/Function1;", "getErrorCallback$wallet_standardRelease", "()Lkotlin/jvm/functions/Function1;", "setErrorCallback$wallet_standardRelease", "(Lkotlin/jvm/functions/Function1;)V", "errorCallback", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayFlowCoordinator implements FlowCoordinator {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1 errorCallback;

    /* renamed from: b, reason: collision with root package name */
    private final GooglePayLifecycleObserver f26566b;

    /* JADX WARN: Multi-variable type inference failed */
    public GooglePayFlowCoordinator(Context context, Function2 handleActivityResult) {
        Intrinsics.d(context, "context");
        Intrinsics.d(handleActivityResult, "handleActivityResult");
        Function1 function1 = this.errorCallback;
        try {
            if (!(context instanceof n0) || !(context instanceof InterfaceC3622i) || !(context instanceof InterfaceC1349x)) {
                throw new CheckoutError.Integration(ErrorMessages.INVALID_CONTEXT_PROVIDED, CheckoutErrorCode.CONFIGURATION_INVALID, new CheckoutErrorDetails.Integration("", "", null));
            }
            n0 n0Var = (n0) context;
            boolean z5 = n0Var instanceof InterfaceC1337k;
            GooglePayLifecycleObserver googlePayLifecycleObserver = new GooglePayLifecycleObserver(new l0(n0Var.getViewModelStore(), z5 ? ((InterfaceC1337k) n0Var).getDefaultViewModelProviderFactory() : C5016b.f56609a, z5 ? ((InterfaceC1337k) n0Var).getDefaultViewModelCreationExtras() : C4843a.f55088b), ((InterfaceC3622i) context).getActivityResultRegistry(), handleActivityResult);
            this.f26566b = googlePayLifecycleObserver;
            ((InterfaceC1349x) context).getLifecycle().a(googlePayLifecycleObserver);
        } catch (CheckoutError e10) {
            if (function1 != null) {
                function1.invoke(e10);
            }
            throw e10;
        }
    }

    public final Function1<CheckoutError, Unit> getErrorCallback$wallet_standardRelease() {
        return this.errorCallback;
    }

    public final AbstractC3615b getPaymentDataLauncher$wallet_standardRelease() {
        return this.f26566b.getPaymentDataLauncher$wallet_standardRelease();
    }

    public final void setErrorCallback$wallet_standardRelease(Function1<? super CheckoutError, Unit> function1) {
        this.errorCallback = function1;
    }
}
