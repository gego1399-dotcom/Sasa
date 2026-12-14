package M0;

import B.C0128c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class L extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9952j;

    /* renamed from: k, reason: collision with root package name */
    public int f9953k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f9954l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(long j10, N n, Continuation continuation) {
        super(2, continuation);
        this.f9952j = 0;
        this.f9954l = j10;
        this.m = n;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9952j) {
            case 0:
                return new L(this.f9954l, (N) this.m, continuation);
            case 1:
                return new L((C0128c) this.m, this.f9954l, continuation, 1);
            default:
                return new L((t1.h) this.m, this.f9954l, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f9952j) {
        }
        return ((L) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            int r0 = r12.f9952j
            long r1 = r12.f9954l
            java.lang.Object r3 = r12.m
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = 1
            switch(r0) {
                case 0: goto L61;
                case 1: goto L33;
                default: goto Lc;
            }
        Lc:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r6 = r12.f9953k
            if (r6 == 0) goto L20
            if (r6 != r5) goto L1a
            kotlin.ResultKt.a(r13)
            goto L30
        L1a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r4)
            throw r13
        L20:
            kotlin.ResultKt.a(r13)
            t1.h r3 = (t1.h) r3
            L0.d r13 = r3.f55034a
            r12.f9953k = r5
            java.lang.Object r13 = r13.b(r1, r12)
            if (r13 != r0) goto L30
            goto L32
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L32:
            return r0
        L33:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r6 = r12.f9953k
            if (r6 == 0) goto L47
            if (r6 != r5) goto L41
            kotlin.ResultKt.a(r13)
            goto L5e
        L41:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r4)
            throw r13
        L47:
            kotlin.ResultKt.a(r13)
            B.c r3 = (B.C0128c) r3
            z0.b r13 = new z0.b
            r13.<init>(r1)
            B.m0 r1 = a0.AbstractC1052F.f19437d
            r12.f9953k = r5
            r2 = 12
            java.lang.Object r13 = B.C0128c.c(r3, r13, r1, r12, r2)
            if (r13 != r0) goto L5e
            goto L60
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L60:
            return r0
        L61:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r6 = r12.f9953k
            r7 = 8
            r9 = 2
            if (r6 == 0) goto L7e
            if (r6 == r5) goto L7a
            if (r6 != r9) goto L74
            kotlin.ResultKt.a(r13)
            goto L95
        L74:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r4)
            throw r13
        L7a:
            kotlin.ResultKt.a(r13)
            goto L8c
        L7e:
            kotlin.ResultKt.a(r13)
            long r10 = r1 - r7
            r12.f9953k = r5
            java.lang.Object r13 = dl.J.l(r10, r12)
            if (r13 != r0) goto L8c
            goto Laf
        L8c:
            r12.f9953k = r9
            java.lang.Object r13 = dl.J.l(r7, r12)
            if (r13 != r0) goto L95
            goto Laf
        L95:
            M0.N r3 = (M0.N) r3
            dl.n r13 = r3.f9960c
            if (r13 == 0) goto Lad
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            M0.q r0 = new M0.q
            r0.<init>(r1)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m66constructorimpl(r0)
            r13.resumeWith(r0)
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.L.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(Object obj, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9952j = i10;
        this.m = obj;
        this.f9954l = j10;
    }
}
