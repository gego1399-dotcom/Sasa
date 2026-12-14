package k9;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class a extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f50551j;

    /* renamed from: k, reason: collision with root package name */
    public int f50552k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f50553l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(j jVar, Continuation continuation, int i10) {
        super(1, continuation);
        this.f50551j = i10;
        this.f50553l = jVar;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f50551j) {
            case 0:
                return new a(this.f50553l, continuation, 0);
            default:
                return new a(this.f50553l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f50551j) {
            case 0:
                return new a(this.f50553l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new a(this.f50553l, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.f50551j
            switch(r0) {
                case 0: goto L67;
                default: goto L5;
            }
        L5:
            k9.j r0 = r8.f50553l
            com.checkout.components.interfaces.component.StoredCardSubmitHandler r1 = r0.f50585c
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r8.f50552k
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L2f
            if (r3 == r6) goto L2b
            if (r3 == r5) goto L27
            if (r3 != r4) goto L1f
            kotlin.ResultKt.a(r9)
            goto L64
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L27:
            kotlin.ResultKt.a(r9)
            goto L54
        L2b:
            kotlin.ResultKt.a(r9)
            goto L41
        L2f:
            kotlin.ResultKt.a(r9)
            m9.i r9 = r0.f50592j
            if (r9 == 0) goto L44
            kotlin.jvm.functions.Function1 r9 = r9.f51729a
            r8.f50552k = r6
            java.lang.Object r9 = r9.invoke(r8)
            if (r9 != r2) goto L41
            goto L66
        L41:
            m9.j r9 = (m9.j) r9
            goto L45
        L44:
            r9 = r7
        L45:
            if (r9 == 0) goto L57
            boolean r0 = r9.f51731a
            if (r0 != 0) goto L57
            r8.f50552k = r5
            java.lang.Object r9 = r1.showNewCardFormErrors(r8)
            if (r9 != r2) goto L54
            goto L66
        L54:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L66
        L57:
            if (r9 == 0) goto L5b
            java.lang.String r7 = r9.f51732b
        L5b:
            r8.f50552k = r4
            java.lang.Object r9 = r1.submitNewCard(r7, r8)
            if (r9 != r2) goto L64
            goto L66
        L64:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L66:
            return r2
        L67:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f50552k
            r2 = 1
            if (r1 == 0) goto L7e
            if (r1 != r2) goto L76
            kotlin.ResultKt.a(r9)
            goto L8e
        L76:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L7e:
            kotlin.ResultKt.a(r9)
            k9.j r9 = r8.f50553l
            com.checkout.components.interfaces.component.StoredCardSubmitHandler r9 = r9.f50585c
            r8.f50552k = r2
            java.lang.Object r9 = r9.tokenizeNewCard(r8)
            if (r9 != r0) goto L8e
            goto L90
        L8e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
