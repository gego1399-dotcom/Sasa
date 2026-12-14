package xi;

import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class q extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public long f57624j;

    /* renamed from: k, reason: collision with root package name */
    public int f57625k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3790m f57626l;
    public final /* synthetic */ byte[] m;
    public final /* synthetic */ int n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3796t f57627o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C3790m c3790m, byte[] bArr, int i10, InterfaceC3796t interfaceC3796t, Continuation continuation) {
        super(2, continuation);
        this.f57626l = c3790m;
        this.m = bArr;
        this.n = i10;
        this.f57627o = interfaceC3796t;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f57626l, this.m, this.n, this.f57627o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r7 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (io.ktor.utils.io.J.s(r5, r6.m, r6.n, r6) == r0) goto L20;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f57625k
            r2 = 3
            r3 = 2
            r4 = 1
            io.ktor.utils.io.m r5 = r6.f57626l
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            long r0 = r6.f57624j
            kotlin.ResultKt.a(r7)
            goto L56
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            kotlin.ResultKt.a(r7)
            goto L44
        L25:
            kotlin.ResultKt.a(r7)
            goto L39
        L29:
            kotlin.ResultKt.a(r7)
            r6.f57625k = r4
            byte[] r7 = r6.m
            int r1 = r6.n
            java.lang.Object r7 = io.ktor.utils.io.J.s(r5, r7, r1, r6)
            if (r7 != r0) goto L39
            goto L54
        L39:
            r6.f57625k = r3
            io.ktor.utils.io.t r7 = r6.f57627o
            java.lang.Object r7 = io.ktor.utils.io.J.e(r7, r5, r6)
            if (r7 != r0) goto L44
            goto L54
        L44:
            java.lang.Number r7 = (java.lang.Number) r7
            long r3 = r7.longValue()
            r6.f57624j = r3
            r6.f57625k = r2
            java.lang.Object r7 = r5.i(r6)
            if (r7 != r0) goto L55
        L54:
            return r0
        L55:
            r0 = r3
        L56:
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
