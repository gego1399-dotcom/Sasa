package v9;

import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.PaymentState;
import gl.InterfaceC3448j;
import gl.l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class k implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56744a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R9.q f56745b;

    public /* synthetic */ k(R9.q qVar, int i10) {
        this.f56744a = i10;
        this.f56745b = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof v9.i
            if (r0 == 0) goto L13
            r0 = r9
            v9.i r0 = (v9.i) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            v9.i r0 = new v9.i
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f56740k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            R9.q r3 = r7.f56745b
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem r8 = r0.f56739j
            kotlin.ResultKt.a(r9)
            goto L4d
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.a(r9)
            dl.C r9 = r3.f13912P
            com.shakebugs.shake.internal.V r2 = new com.shakebugs.shake.internal.V
            r6 = 27
            r2.<init>(r3, r8, r5, r6)
            r0.f56739j = r8
            r0.m = r4
            java.lang.Object r9 = dl.J.C(r9, r2, r0)
            if (r9 != r1) goto L4d
            return r1
        L4d:
            kotlin.Result r9 = (kotlin.Result) r9
            if (r9 == 0) goto Lcf
            java.lang.Object r9 = r9.getValue()
            boolean r0 = kotlin.Result.m72isFailureimpl(r9)
            if (r0 == 0) goto L5c
            r9 = r5
        L5c:
            com.checkout.components.interfaces.model.CardMetadata r9 = (com.checkout.components.interfaces.model.CardMetadata) r9
            if (r9 == 0) goto Lcf
            com.checkout.components.interfaces.data.PrimitiveStateRepository r0 = r3.f13906J
            W7.h r1 = new W7.h
            r2 = 24
            r1.<init>(r2, r8, r9)
            r0.update(r1)
            F9.b r0 = r3.f13907K
            if (r0 == 0) goto L7b
            kotlin.jvm.functions.Function1 r0 = r0.f5003e
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r0.invoke(r9)
            com.checkout.components.interfaces.model.CallbackResult r0 = (com.checkout.components.interfaces.model.CallbackResult) r0
            goto L7c
        L7b:
            r0 = r5
        L7c:
            boolean r1 = r0 instanceof com.checkout.components.interfaces.model.CallbackResult.Rejected
            if (r1 == 0) goto Lcf
            com.checkout.components.interfaces.model.CallbackResult$Rejected r0 = (com.checkout.components.interfaces.model.CallbackResult.Rejected) r0
            java.lang.String r0 = r0.getErrorMessage()
            java.lang.String r9 = r9.getScheme()
            java.lang.String r8 = r8.getId()
            java.lang.String r1 = "cardScheme"
            kotlin.jvm.internal.Intrinsics.d(r9, r1)
            java.lang.String r1 = "unsupportedCardId"
            kotlin.jvm.internal.Intrinsics.d(r8, r1)
            if (r0 == 0) goto La4
            boolean r1 = kotlin.text.StringsKt.G1(r0)
            if (r1 != 0) goto La1
            goto La2
        La1:
            r0 = r5
        La2:
            if (r0 != 0) goto Lc3
        La4:
            O8.a r0 = r3.f13917z
            java.lang.String r9 = za.i.e0(r9)
            com.checkout.components.ui.model.CardScheme r9 = za.i.q0(r9)
            if (r9 == 0) goto Lb4
            java.lang.String r5 = r9.name()
        Lb4:
            if (r5 != 0) goto Lb8
            java.lang.String r5 = ""
        Lb8:
            java.lang.String[] r9 = new java.lang.String[]{r5}
            r1 = 2131952023(0x7f130197, float:1.9540477E38)
            java.lang.String r0 = r0.b(r1, r9)
        Lc3:
            com.checkout.components.interfaces.data.PrimitiveStateFlowRepository r9 = r3.f13905I
            B.a r1 = new B.a
            r2 = 11
            r1.<init>(r8, r3, r0, r2)
            r9.update(r1)
        Lcf:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.k.a(com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        switch (this.f56744a) {
            case 0:
                break;
            case 1:
                this.f56745b.f13905I.update((PrimitiveStateFlowRepository) obj);
                break;
            case 2:
                String message = (String) obj;
                Intrinsics.d(message, "message");
                R9.q qVar = this.f56745b;
                PrimitiveStateFlowRepository primitiveStateFlowRepository = qVar.f13905I;
                F9.i iVar = (F9.i) qVar.f13913Q.getValue();
                F9.i iVar2 = null;
                if (iVar != null) {
                    W9.p pVar = qVar.f13898B.f5034b;
                    iVar2 = F9.i.a(iVar, null, W9.p.a(pVar, null, Y9.d.a(pVar.f17849b, androidx.compose.runtime.d.j(message)), 1), false, null, 2043);
                }
                primitiveStateFlowRepository.update((PrimitiveStateFlowRepository) iVar2);
                break;
            default:
                PaymentState paymentState = (PaymentState) obj;
                if (paymentState instanceof PaymentState.Declined) {
                    l0 l0Var = ((N9.b) this.f56745b.f13908L).f10595a;
                    do {
                        value = l0Var.getValue();
                    } while (!l0Var.h(value, ((PaymentState.Declined) paymentState).getReason()));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
