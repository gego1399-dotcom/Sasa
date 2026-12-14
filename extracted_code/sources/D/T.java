package D;

import M0.C0596o;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class T extends AbstractC4836q implements S0.z0 {

    /* renamed from: o, reason: collision with root package name */
    public G.j f2860o;

    /* renamed from: p, reason: collision with root package name */
    public G.g f2861p;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object K0(D.T r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof D.P
            if (r0 == 0) goto L13
            r0 = r5
            D.P r0 = (D.P) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            D.P r0 = new D.P
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f2852k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            G.g r0 = r0.f2851j
            kotlin.ResultKt.a(r5)
            goto L4d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r5)
            G.g r5 = r4.f2861p
            if (r5 != 0) goto L4f
            G.g r5 = new G.g
            r5.<init>()
            G.j r2 = r4.f2860o
            r0.f2851j = r5
            r0.m = r3
            java.lang.Object r0 = r2.a(r5, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
        L4d:
            r4.f2861p = r0
        L4f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: D.T.K0(D.T, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object L0(D.T r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof D.Q
            if (r0 == 0) goto L13
            r0 = r5
            D.Q r0 = (D.Q) r0
            int r1 = r0.f2856l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2856l = r1
            goto L18
        L13:
            D.Q r0 = new D.Q
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f2854j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f2856l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r5)
            G.g r5 = r4.f2861p
            if (r5 == 0) goto L4b
            G.h r2 = new G.h
            r2.<init>(r5)
            G.j r5 = r4.f2860o
            r0.f2856l = r3
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            r5 = 0
            r4.f2861p = r5
        L4b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: D.T.L0(D.T, Cj.c):java.lang.Object");
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        M0();
    }

    public final void M0() {
        G.g gVar = this.f2861p;
        if (gVar != null) {
            this.f2860o.b(new G.h(gVar));
            this.f2861p = null;
        }
    }

    @Override // S0.z0
    public final void X() {
        M0();
    }

    @Override // S0.z0
    public final void f(C0596o c0596o, M0.p pVar, long j10) {
        if (pVar == M0.p.f10017b) {
            int i10 = c0596o.f10015e;
            if (i10 == 4) {
                dl.J.x(y0(), null, null, new S(this, null, 0), 3);
            } else if (i10 == 5) {
                dl.J.x(y0(), null, null, new S(this, null, 1), 3);
            }
        }
    }
}
