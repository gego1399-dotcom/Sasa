package com.checkout.components.wallet.wrapper;

import androidx.lifecycle.f0;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.PaymentData;
import i.AbstractC3615b;
import i.AbstractC3621h;
import io.sentry.android.core.w0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import wc.C5098a;
import wc.C5099b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/checkout/components/wallet/wrapper/GooglePayViewModel;", "Landroidx/lifecycle/f0;", "<init>", "()V", "Li/h;", "registry", "Lkotlin/Function2;", "", "", "", "handleActivityResult", "registerPaymentDataLauncher$wallet_standardRelease", "(Li/h;Lkotlin/jvm/functions/Function2;)V", "registerPaymentDataLauncher", "Li/b;", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/wallet/PaymentData;", "getPaymentDataLauncher$wallet_standardRelease", "()Li/b;", "getPaymentDataLauncher", "Companion", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayViewModel extends f0 {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private AbstractC3615b f26567a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(GooglePayViewModel googlePayViewModel, Function2 function2, C5098a c5098a) {
        String str;
        Object obj = c5098a.f57009a;
        Status status = c5098a.f57010b;
        PaymentData paymentData = (PaymentData) obj;
        if (paymentData == null || (str = paymentData.f30997g) == null) {
            function2.invoke(Integer.valueOf(status.f28743a), "");
        } else {
            function2.invoke(Integer.valueOf(status.f28743a), str);
        }
    }

    public final AbstractC3615b getPaymentDataLauncher$wallet_standardRelease() {
        AbstractC3615b abstractC3615b = this.f26567a;
        if (abstractC3615b != null) {
            return abstractC3615b;
        }
        throw new IllegalStateException("PaymentDataLauncher is not initialised");
    }

    public final void registerPaymentDataLauncher$wallet_standardRelease(AbstractC3621h registry, Function2 handleActivityResult) {
        Intrinsics.d(registry, "registry");
        Intrinsics.d(handleActivityResult, "handleActivityResult");
        this.f26567a = registry.d("paymentDataLauncher", new C5099b(), new w0(3, this, handleActivityResult));
    }
}
