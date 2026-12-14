package L0;

import A.D;
import dl.G;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public g f9520a;

    /* renamed from: b, reason: collision with root package name */
    public g f9521b;

    /* renamed from: c, reason: collision with root package name */
    public Lambda f9522c = new D(8, this);

    /* renamed from: d, reason: collision with root package name */
    public G f9523d;

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r14 == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r14 == r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r10, long r12, Cj.c r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof L0.b
            if (r0 == 0) goto L14
            r0 = r14
            L0.b r0 = (L0.b) r0
            int r1 = r0.f9516l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f9516l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            L0.b r0 = new L0.b
            r0.<init>(r9, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f9514j
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f9516l
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.a(r14)
            goto L85
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            kotlin.ResultKt.a(r14)
            goto L61
        L3a:
            kotlin.ResultKt.a(r14)
            L0.g r14 = r9.f9520a
            r1 = 0
            if (r14 == 0) goto L4d
            boolean r4 = r14.n
            if (r4 == 0) goto L4d
            S0.I0 r14 = S0.AbstractC0882q.f(r14)
            L0.g r14 = (L0.g) r14
            goto L4e
        L4d:
            r14 = r1
        L4e:
            r4 = 0
            if (r14 != 0) goto L66
            L0.g r1 = r9.f9521b
            if (r1 == 0) goto L8b
            r6.f9516l = r3
            r2 = r10
            r4 = r12
            java.lang.Object r14 = r1.j(r2, r4, r6)
            if (r14 != r0) goto L61
            goto L84
        L61:
            q1.y r14 = (q1.y) r14
            long r4 = r14.f54267a
            goto L8b
        L66:
            r7 = r12
            r12 = r2
            r2 = r10
            r10 = r4
            r4 = r7
            L0.g r13 = r9.f9520a
            if (r13 == 0) goto L7a
            boolean r14 = r13.n
            if (r14 == 0) goto L7a
            S0.I0 r13 = S0.AbstractC0882q.f(r13)
            r1 = r13
            L0.g r1 = (L0.g) r1
        L7a:
            if (r1 == 0) goto L8a
            r6.f9516l = r12
            java.lang.Object r14 = r1.j(r2, r4, r6)
            if (r14 != r0) goto L85
        L84:
            return r0
        L85:
            q1.y r14 = (q1.y) r14
            long r4 = r14.f54267a
            goto L8b
        L8a:
            r4 = r10
        L8b:
            q1.y r10 = new q1.y
            r10.<init>(r4)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.d.a(long, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r6, Cj.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof L0.c
            if (r0 == 0) goto L13
            r0 = r8
            L0.c r0 = (L0.c) r0
            int r1 = r0.f9519l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9519l = r1
            goto L18
        L13:
            L0.c r0 = new L0.c
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f9517j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9519l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)
            goto L4f
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.a(r8)
            L0.g r8 = r5.f9520a
            r2 = 0
            if (r8 == 0) goto L44
            boolean r4 = r8.n
            if (r4 == 0) goto L44
            S0.I0 r8 = S0.AbstractC0882q.f(r8)
            r2 = r8
            L0.g r2 = (L0.g) r2
        L44:
            if (r2 == 0) goto L54
            r0.f9519l = r3
            java.lang.Object r8 = r2.k0(r6, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            q1.y r8 = (q1.y) r8
            long r6 = r8.f54267a
            goto L56
        L54:
            r6 = 0
        L56:
            q1.y r8 = new q1.y
            r8.<init>(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.d.b(long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final G c() {
        G g8 = (G) this.f9522c.invoke();
        if (g8 != null) {
            return g8;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
