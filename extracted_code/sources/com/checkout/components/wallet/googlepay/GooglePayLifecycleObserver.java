package com.checkout.components.wallet.googlepay;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.l0;
import com.checkout.components.wallet.wrapper.GooglePayViewModel;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import i.AbstractC3615b;
import i.AbstractC3621h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/checkout/components/wallet/googlepay/GooglePayLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/l0;", "viewModelProvider", "Li/h;", "registry", "Lkotlin/Function2;", "", "", "", "handleActivityResult", "<init>", "(Landroidx/lifecycle/l0;Li/h;Lkotlin/jvm/functions/Function2;)V", "Landroidx/lifecycle/x;", "owner", SystemEvent.STATE_APP_LAUNCHED, "(Landroidx/lifecycle/x;)V", "Li/b;", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/wallet/PaymentData;", "getPaymentDataLauncher$wallet_standardRelease", "()Li/b;", "getPaymentDataLauncher", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayLifecycleObserver implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final l0 f26535a;

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC3621h f26536b;

    /* renamed from: c, reason: collision with root package name */
    private final Function2 f26537c;

    /* renamed from: d, reason: collision with root package name */
    private GooglePayViewModel f26538d;

    public GooglePayLifecycleObserver(l0 viewModelProvider, AbstractC3621h registry, Function2 handleActivityResult) {
        Intrinsics.d(viewModelProvider, "viewModelProvider");
        Intrinsics.d(registry, "registry");
        Intrinsics.d(handleActivityResult, "handleActivityResult");
        this.f26535a = viewModelProvider;
        this.f26536b = registry;
        this.f26537c = handleActivityResult;
    }

    public final AbstractC3615b getPaymentDataLauncher$wallet_standardRelease() {
        GooglePayViewModel googlePayViewModel = this.f26538d;
        if (googlePayViewModel != null) {
            return googlePayViewModel.getPaymentDataLauncher$wallet_standardRelease();
        }
        Intrinsics.k("googlePayViewModel");
        throw null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(InterfaceC1349x owner) {
        Intrinsics.d(owner, "owner");
        GooglePayViewModel googlePayViewModel = (GooglePayViewModel) this.f26535a.b(GooglePayViewModel.class);
        this.f26538d = googlePayViewModel;
        googlePayViewModel.registerPaymentDataLauncher$wallet_standardRelease(this.f26536b, this.f26537c);
    }
}
