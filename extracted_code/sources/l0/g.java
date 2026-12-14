package L0;

import A.D;
import S0.AbstractC0882q;
import S0.I0;
import dl.G;
import dl.J;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class g extends AbstractC4836q implements I0, a {

    /* renamed from: o, reason: collision with root package name */
    public a f9530o;

    /* renamed from: p, reason: collision with root package name */
    public d f9531p;

    /* renamed from: q, reason: collision with root package name */
    public g f9532q;

    /* renamed from: r, reason: collision with root package name */
    public final String f9533r;

    public g(a aVar, d dVar) {
        this.f9530o = aVar;
        this.f9531p = dVar == null ? new d() : dVar;
        this.f9533r = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        d dVar = this.f9531p;
        dVar.f9520a = this;
        dVar.f9521b = null;
        this.f9532q = null;
        dVar.f9522c = new D(9, this);
        this.f9531p.f9523d = y0();
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbstractC0882q.s(this, new h(objectRef));
        g gVar = (g) ((I0) objectRef.f50892a);
        this.f9532q = gVar;
        d dVar = this.f9531p;
        dVar.f9521b = gVar;
        if (dVar.f9520a == this) {
            dVar.f9520a = null;
        }
    }

    @Override // L0.a
    public final long E(int i10, long j10, long j11) {
        long E10 = this.f9530o.E(i10, j10, j11);
        boolean z5 = this.n;
        g gVar = null;
        if (z5 && z5) {
            gVar = (g) AbstractC0882q.f(this);
        }
        g gVar2 = gVar;
        return C5364b.f(E10, gVar2 != null ? gVar2.E(i10, C5364b.f(j10, E10), C5364b.e(j11, E10)) : 0L);
    }

    public final G K0() {
        g gVar = this.n ? (g) AbstractC0882q.f(this) : null;
        G K02 = gVar != null ? gVar.K0() : null;
        if (K02 != null && J.v(K02)) {
            return K02;
        }
        G g8 = this.f9531p.f9523d;
        if (g8 != null) {
            return g8;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Override // S0.I0
    public final Object g() {
        return this.f9533r;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // L0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(long r11, long r13, kotlin.coroutines.Continuation r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof L0.e
            if (r0 == 0) goto L14
            r0 = r15
            L0.e r0 = (L0.e) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.n = r1
        L12:
            r6 = r0
            goto L1c
        L14:
            L0.e r0 = new L0.e
            Cj.c r15 = (Cj.c) r15
            r0.<init>(r10, r15)
            goto L12
        L1c:
            java.lang.Object r15 = r6.f9526l
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.n
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 == r2) goto L3a
            if (r1 != r7) goto L32
            long r11 = r6.f9524j
            kotlin.ResultKt.a(r15)
            goto L85
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            long r13 = r6.f9525k
            long r11 = r6.f9524j
            kotlin.ResultKt.a(r15)
            goto L58
        L42:
            kotlin.ResultKt.a(r15)
            L0.a r1 = r10.f9530o
            r6.f9524j = r11
            r6.f9525k = r13
            r6.n = r2
            r2 = r11
            r4 = r13
            java.lang.Object r15 = r1.j(r2, r4, r6)
            if (r15 != r0) goto L56
            goto L83
        L56:
            r11 = r2
            r13 = r4
        L58:
            q1.y r15 = (q1.y) r15
            long r8 = r15.f54267a
            boolean r15 = r10.n
            if (r15 == 0) goto L6d
            r1 = 0
            if (r15 == 0) goto L6f
            if (r15 == 0) goto L6f
            S0.I0 r15 = S0.AbstractC0882q.f(r10)
            r1 = r15
            L0.g r1 = (L0.g) r1
            goto L6f
        L6d:
            L0.g r1 = r10.f9532q
        L6f:
            if (r1 == 0) goto L8b
            long r2 = q1.y.e(r11, r8)
            long r4 = q1.y.d(r13, r8)
            r6.f9524j = r8
            r6.n = r7
            java.lang.Object r15 = r1.j(r2, r4, r6)
            if (r15 != r0) goto L84
        L83:
            return r0
        L84:
            r11 = r8
        L85:
            q1.y r15 = (q1.y) r15
            long r13 = r15.f54267a
            r8 = r11
            goto L8d
        L8b:
            r13 = 0
        L8d:
            long r11 = q1.y.e(r8, r13)
            q1.y r13 = new q1.y
            r13.<init>(r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.g.j(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // L0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k0(long r9, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof L0.f
            if (r0 == 0) goto L13
            r0 = r11
            L0.f r0 = (L0.f) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L1a
        L13:
            L0.f r0 = new L0.f
            Cj.c r11 = (Cj.c) r11
            r0.<init>(r8, r11)
        L1a:
            java.lang.Object r11 = r0.f9528k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            long r9 = r0.f9527j
            kotlin.ResultKt.a(r11)
            goto L78
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            long r9 = r0.f9527j
            kotlin.ResultKt.a(r11)
            goto L5c
        L3e:
            kotlin.ResultKt.a(r11)
            boolean r11 = r8.n
            r2 = 0
            if (r11 == 0) goto L4f
            if (r11 == 0) goto L4f
            S0.I0 r11 = S0.AbstractC0882q.f(r8)
            r2 = r11
            L0.g r2 = (L0.g) r2
        L4f:
            if (r2 == 0) goto L64
            r0.f9527j = r9
            r0.m = r4
            java.lang.Object r11 = r2.k0(r9, r0)
            if (r11 != r1) goto L5c
            goto L77
        L5c:
            q1.y r11 = (q1.y) r11
            long r4 = r11.f54267a
        L60:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L67
        L64:
            r4 = 0
            goto L60
        L67:
            L0.a r11 = r8.f9530o
            long r4 = q1.y.d(r4, r9)
            r0.f9527j = r9
            r0.m = r3
            java.lang.Object r11 = r11.k0(r4, r0)
            if (r11 != r1) goto L78
        L77:
            return r1
        L78:
            q1.y r11 = (q1.y) r11
            long r0 = r11.f54267a
            long r9 = q1.y.e(r9, r0)
            q1.y r11 = new q1.y
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.g.k0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // L0.a
    public final long t(int i10, long j10) {
        boolean z5 = this.n;
        g gVar = null;
        if (z5 && z5) {
            gVar = (g) AbstractC0882q.f(this);
        }
        long t9 = gVar != null ? gVar.t(i10, j10) : 0L;
        return C5364b.f(t9, this.f9530o.t(i10, C5364b.e(j10, t9)));
    }
}
