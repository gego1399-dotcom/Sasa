package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class E0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public long f4509j;

    /* renamed from: k, reason: collision with root package name */
    public int f4510k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ long f4511l;
    public final /* synthetic */ F0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(F0 f02, Continuation continuation) {
        super(2, continuation);
        this.m = f02;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        E0 e02 = new E0(this.m, continuation);
        e02.f4511l = ((q1.y) obj).f54267a;
        return e02;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j10 = ((q1.y) obj).f54267a;
        E0 e02 = new E0(this.m, (Continuation) obj2);
        e02.f4511l = j10;
        return e02.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if (r15 == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r14.f4510k
            r2 = 3
            r3 = 2
            r4 = 1
            F.F0 r5 = r14.m
            if (r1 == 0) goto L31
            if (r1 == r4) goto L2b
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            long r0 = r14.f4509j
            long r2 = r14.f4511l
            kotlin.ResultKt.a(r15)
            goto L73
        L1b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L23:
            long r3 = r14.f4509j
            long r6 = r14.f4511l
            kotlin.ResultKt.a(r15)
            goto L59
        L2b:
            long r6 = r14.f4511l
            kotlin.ResultKt.a(r15)
            goto L43
        L31:
            kotlin.ResultKt.a(r15)
            long r6 = r14.f4511l
            L0.d r15 = r5.f4520f
            r14.f4511l = r6
            r14.f4510k = r4
            java.lang.Object r15 = r15.b(r6, r14)
            if (r15 != r0) goto L43
            goto L70
        L43:
            q1.y r15 = (q1.y) r15
            long r8 = r15.f54267a
            long r8 = q1.y.d(r6, r8)
            r14.f4511l = r6
            r14.f4509j = r8
            r14.f4510k = r3
            java.lang.Object r15 = r5.a(r8, r14)
            if (r15 != r0) goto L58
            goto L70
        L58:
            r3 = r8
        L59:
            q1.y r15 = (q1.y) r15
            long r11 = r15.f54267a
            L0.d r8 = r5.f4520f
            long r9 = q1.y.d(r3, r11)
            r14.f4511l = r6
            r14.f4509j = r11
            r14.f4510k = r2
            r13 = r14
            java.lang.Object r15 = r8.a(r9, r11, r13)
            if (r15 != r0) goto L71
        L70:
            return r0
        L71:
            r2 = r6
            r0 = r11
        L73:
            q1.y r15 = (q1.y) r15
            long r4 = r15.f54267a
            long r0 = q1.y.d(r0, r4)
            long r0 = q1.y.d(r2, r0)
            q1.y r15 = new q1.y
            r15.<init>(r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: F.E0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
