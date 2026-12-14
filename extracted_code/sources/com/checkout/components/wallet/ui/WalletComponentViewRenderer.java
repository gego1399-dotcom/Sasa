package com.checkout.components.wallet.ui;

import B.C0174z0;
import D9.g;
import com.checkout.components.wallet.GooglePayMediator;
import com.checkout.components.wallet.WalletComponent;
import com.checkout.components.wallet.common.ButtonOptionsMapperKt;
import com.checkout.components.wallet.ui.model.WalletComponentConfig;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/checkout/components/wallet/ui/WalletComponentViewRenderer;", "", "Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;", "config", "Lcom/checkout/components/wallet/GooglePayMediator;", "mediator", "Lkotlin/Function0;", "", "onClick", "onRenderError", "Lcom/checkout/components/wallet/WalletComponent;", "walletComponent", "<init>", "(Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;Lcom/checkout/components/wallet/GooglePayMediator;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/checkout/components/wallet/WalletComponent;)V", "Render", "(Lh0/o;I)V", "availableMediatorOrNull$wallet_standardRelease", "()Lcom/checkout/components/wallet/GooglePayMediator;", "availableMediatorOrNull", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WalletComponentViewRenderer {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final WalletComponentConfig f26544a;

    /* renamed from: b, reason: collision with root package name */
    private final GooglePayMediator f26545b;

    /* renamed from: c, reason: collision with root package name */
    private final Function0 f26546c;

    /* renamed from: d, reason: collision with root package name */
    private final Function0 f26547d;

    /* renamed from: e, reason: collision with root package name */
    private final WalletComponent f26548e;

    public WalletComponentViewRenderer(WalletComponentConfig config, GooglePayMediator googlePayMediator, Function0<Unit> onClick, Function0<Unit> onRenderError, WalletComponent walletComponent) {
        Intrinsics.d(config, "config");
        Intrinsics.d(onClick, "onClick");
        Intrinsics.d(onRenderError, "onRenderError");
        Intrinsics.d(walletComponent, "walletComponent");
        this.f26544a = config;
        this.f26545b = googlePayMediator;
        this.f26546c = onClick;
        this.f26547d = onRenderError;
        this.f26548e = walletComponent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(WalletComponentViewRenderer walletComponentViewRenderer, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        walletComponentViewRenderer.Render(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    public final void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Unit unit;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1950431738);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            GooglePayMediator availableMediatorOrNull$wallet_standardRelease = availableMediatorOrNull$wallet_standardRelease();
            if (availableMediatorOrNull$wallet_standardRelease == null) {
                c3507s.W(-1300565309);
                c3507s.p(false);
                unit = null;
            } else {
                c3507s.W(-1300565308);
                a(availableMediatorOrNull$wallet_standardRelease, c3507s, (i11 << 3) & 112);
                c3507s.p(false);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.f26547d.invoke();
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new g(i10, 6, this);
        }
    }

    public final GooglePayMediator availableMediatorOrNull$wallet_standardRelease() {
        GooglePayMediator googlePayMediator = this.f26545b;
        if (googlePayMediator == null || googlePayMediator.isGooglePayReady$wallet_standardRelease().getValue() == null) {
            return null;
        }
        return googlePayMediator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(WalletComponentViewRenderer walletComponentViewRenderer, GooglePayMediator googlePayMediator, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        walletComponentViewRenderer.a(googlePayMediator, interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void a(GooglePayMediator googlePayMediator, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Function1 function1;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1521517280);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(googlePayMediator) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            if (this.f26544a.getShouldInvokeOnReady$wallet_standardRelease() && (function1 = this.f26544a.getComponentCallback().f5626a) != null) {
                function1.invoke(this.f26548e);
            }
            PayButtonViewKt.m16PayButtonViewFU0evQE((String) googlePayMediator.getAllowedPaymentMethods$wallet_standardRelease().getValue(), this.f26544a.getPaymentStateFlow(), this.f26544a.m20getErrorTextColor0d7_KjU(), this.f26546c, ButtonOptionsMapperKt.toButtonTheme(this.f26544a.getButtonTheme$wallet_standardRelease()), ButtonOptionsMapperKt.toButtonType(this.f26544a.getButtonType$wallet_standardRelease()), c3507s, 0, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, googlePayMediator, i10, 12);
        }
    }
}
