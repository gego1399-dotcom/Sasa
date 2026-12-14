package gl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h0 extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f45616j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ InterfaceC3448j f45617k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ int f45618l;
    public final /* synthetic */ i0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, Continuation continuation) {
        super(3, continuation);
        this.m = i0Var;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        h0 h0Var = new h0(this.m, (Continuation) obj3);
        h0Var.f45617k = (InterfaceC3448j) obj;
        h0Var.f45618l = intValue;
        return h0Var.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007f, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        if (dl.J.l(Long.MAX_VALUE, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (dl.J.l(0, r7) == r0) goto L32;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f45616j
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L36
            if (r1 == r6) goto L32
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L32
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            gl.j r1 = r7.f45617k
            kotlin.ResultKt.a(r8)
            goto L74
        L26:
            gl.j r1 = r7.f45617k
            kotlin.ResultKt.a(r8)
            goto L64
        L2c:
            gl.j r1 = r7.f45617k
            kotlin.ResultKt.a(r8)
            goto L57
        L32:
            kotlin.ResultKt.a(r8)
            goto L82
        L36:
            kotlin.ResultKt.a(r8)
            gl.j r1 = r7.f45617k
            int r8 = r7.f45618l
            if (r8 <= 0) goto L4a
            gl.c0 r8 = gl.c0.f45596a
            r7.f45616j = r6
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L82
            goto L81
        L4a:
            r7.f45617k = r1
            r7.f45616j = r5
            r5 = 0
            java.lang.Object r8 = dl.J.l(r5, r7)
            if (r8 != r0) goto L57
            goto L81
        L57:
            gl.c0 r8 = gl.c0.f45597b
            r7.f45617k = r1
            r7.f45616j = r4
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L64
            goto L81
        L64:
            r7.f45617k = r1
            r7.f45616j = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = dl.J.l(r3, r7)
            if (r8 != r0) goto L74
            goto L81
        L74:
            gl.c0 r8 = gl.c0.f45598c
            r3 = 0
            r7.f45617k = r3
            r7.f45616j = r2
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L82
        L81:
            return r0
        L82:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
