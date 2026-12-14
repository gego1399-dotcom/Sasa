package com.checkout.components.wallet;

import G8.o;
import com.checkout.components.wallet.WalletComponent;
import com.checkout.components.wallet.ui.model.WalletComponentConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class i extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletComponent f26542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26543b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WalletComponent walletComponent, String str, Continuation continuation) {
        super(2, continuation);
        this.f26542a = walletComponent;
        this.f26543b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f26542a, this.f26543b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new i(this.f26542a, this.f26543b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        WalletComponentConfig walletComponentConfig;
        WalletComponentConfig walletComponentConfig2;
        o componentCallback;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        WalletComponent.Companion companion = WalletComponent.INSTANCE;
        WalletComponent walletComponent = this.f26542a;
        walletComponentConfig = walletComponent.f26456a;
        K8.c logger = walletComponentConfig.getLogger();
        walletComponentConfig2 = this.f26542a.f26456a;
        K8.a logDetails = walletComponentConfig2.getLogDetails();
        componentCallback = this.f26542a.getComponentCallback();
        companion.handlePaymentAttemptError$wallet_standardRelease(walletComponent, logger, logDetails, componentCallback.f5630e, this.f26543b);
        return Unit.INSTANCE;
    }
}
