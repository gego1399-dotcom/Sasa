package com.checkout.components.wallet;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public Object f26530a;

    /* renamed from: b, reason: collision with root package name */
    public Object f26531b;

    /* renamed from: c, reason: collision with root package name */
    public int f26532c;

    /* renamed from: d, reason: collision with root package name */
    public int f26533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletComponent f26534e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WalletComponent walletComponent, Continuation continuation) {
        super(2, continuation);
        this.f26534e = walletComponent;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f26534e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new g(this.f26534e, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b5, code lost:
    
        if (dl.J.C(r8, r2, r7) == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f26533d
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r7.f26530a
            com.checkout.components.wallet.GooglePayMediator r0 = (com.checkout.components.wallet.GooglePayMediator) r0
            kotlin.ResultKt.a(r8)
            goto Lc0
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            int r1 = r7.f26532c
            java.lang.Object r6 = r7.f26531b
            com.checkout.components.wallet.GooglePayMediator r6 = (com.checkout.components.wallet.GooglePayMediator) r6
            java.lang.Object r6 = r7.f26530a
            com.checkout.components.wallet.WalletComponent r6 = (com.checkout.components.wallet.WalletComponent) r6
            kotlin.ResultKt.a(r8)
            goto L68
        L2f:
            kotlin.ResultKt.a(r8)
            com.checkout.components.wallet.WalletComponent r8 = r7.f26534e
            com.checkout.components.wallet.GooglePayMediator r8 = r8.getMediator()
            if (r8 == 0) goto Lbb
            com.checkout.components.wallet.WalletComponent r6 = r7.f26534e
            com.checkout.components.wallet.ui.model.WalletComponentConfig r8 = com.checkout.components.wallet.WalletComponent.access$getConfig$p(r6)
            gl.j0 r8 = r8.getPaymentStateFlow()
            java.lang.Object r8 = r8.getValue()
            com.checkout.components.interfaces.model.PaymentState r8 = (com.checkout.components.interfaces.model.PaymentState) r8
            boolean r8 = com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt.isInProgressOrCompleted(r8)
            if (r8 != 0) goto Lb8
            G8.o r8 = com.checkout.components.wallet.WalletComponent.access$getComponentCallback(r6)
            kotlin.jvm.functions.Function2 r8 = r8.f5634i
            if (r8 == 0) goto L72
            r7.f26530a = r6
            r7.f26531b = r5
            r7.f26532c = r2
            r7.f26533d = r4
            java.lang.Object r8 = r8.invoke(r6, r7)
            if (r8 != r0) goto L67
            goto Lb7
        L67:
            r1 = r2
        L68:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L73
            r2 = r4
            goto L73
        L72:
            r1 = r2
        L73:
            if (r2 == 0) goto L76
            goto Lb8
        L76:
            com.checkout.components.wallet.ui.model.WalletComponentConfig r8 = com.checkout.components.wallet.WalletComponent.access$getConfig$p(r6)
            gl.j0 r8 = r8.getPaymentStateFlow()
            java.lang.Object r8 = r8.getValue()
            com.checkout.components.interfaces.model.PaymentState r8 = (com.checkout.components.interfaces.model.PaymentState) r8
            boolean r8 = com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt.isInProgressOrCompleted(r8)
            if (r8 != 0) goto L95
            com.checkout.components.wallet.ui.model.WalletComponentConfig r8 = com.checkout.components.wallet.WalletComponent.access$getConfig$p(r6)
            com.checkout.components.interfaces.component.PaymentStateWriter r8 = r8.getPaymentStateWriter()
            r8.writeInProgress()
        L95:
            G8.o r8 = com.checkout.components.wallet.WalletComponent.access$getComponentCallback(r6)
            kotlin.jvm.functions.Function1 r8 = r8.f5628c
            if (r8 == 0) goto La0
            r8.invoke(r6)
        La0:
            kl.e r8 = dl.W.f42970a
            kl.d r8 = kl.ExecutorC4060d.f50774b
            com.checkout.components.wallet.f r2 = new com.checkout.components.wallet.f
            r2.<init>(r6, r5)
            r7.f26530a = r5
            r7.f26531b = r5
            r7.f26532c = r1
            r7.f26533d = r3
            java.lang.Object r8 = dl.J.C(r8, r2, r7)
            if (r8 != r0) goto Lc0
        Lb7:
            return r0
        Lb8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lbb:
            com.checkout.components.wallet.WalletComponent r8 = r7.f26534e
            r8.handleComponentNotChecked$wallet_standardRelease()
        Lc0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.wallet.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
