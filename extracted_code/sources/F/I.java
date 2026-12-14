package F;

import D.C0239l;
import M0.C0596o;
import S0.AbstractC0881p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class I extends AbstractC0881p implements S0.z0 {

    /* renamed from: q, reason: collision with root package name */
    public EnumC0338i0 f4538q;

    /* renamed from: r, reason: collision with root package name */
    public Function1 f4539r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4540s;

    /* renamed from: t, reason: collision with root package name */
    public G.j f4541t;
    public fl.i u;

    /* renamed from: v, reason: collision with root package name */
    public G.b f4542v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4543w;

    /* renamed from: x, reason: collision with root package name */
    public long f4544x = 0;

    /* renamed from: y, reason: collision with root package name */
    public M0.O f4545y;

    public I(Function1 function1, boolean z5, G.j jVar, EnumC0338i0 enumC0338i0) {
        this.f4538q = enumC0338i0;
        this.f4539r = function1;
        this.f4540s = z5;
        this.f4541t = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object N0(F.I r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof F.D
            if (r0 == 0) goto L13
            r0 = r6
            F.D r0 = (F.D) r0
            int r1 = r0.f4504l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4504l = r1
            goto L18
        L13:
            F.D r0 = new F.D
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f4502j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4504l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L4a
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            G.b r6 = r5.f4542v
            if (r6 == 0) goto L4d
            G.j r2 = r5.f4541t
            if (r2 == 0) goto L4a
            G.a r4 = new G.a
            r4.<init>(r6)
            r0.f4504l = r3
            java.lang.Object r6 = r2.a(r4, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r6 = 0
            r5.f4542v = r6
        L4d:
            r0 = 0
            r5.T0(r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F.I.N0(F.I, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        if (r2.a(r5, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object O0(F.I r6, F.C0353q r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof F.E
            if (r0 == 0) goto L13
            r0 = r8
            F.E r0 = (F.E) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            F.E r0 = new F.E
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f4508l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            G.b r7 = r0.f4507k
            F.q r0 = r0.f4506j
            kotlin.ResultKt.a(r8)
            goto L71
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            F.q r7 = r0.f4506j
            kotlin.ResultKt.a(r8)
            goto L59
        L3e:
            kotlin.ResultKt.a(r8)
            G.b r8 = r6.f4542v
            if (r8 == 0) goto L59
            G.j r2 = r6.f4541t
            if (r2 == 0) goto L59
            G.a r5 = new G.a
            r5.<init>(r8)
            r0.f4506j = r7
            r0.n = r4
            java.lang.Object r8 = r2.a(r5, r0)
            if (r8 != r1) goto L59
            goto L6e
        L59:
            G.b r8 = new G.b
            r8.<init>()
            G.j r2 = r6.f4541t
            if (r2 == 0) goto L73
            r0.f4506j = r7
            r0.f4507k = r8
            r0.n = r3
            java.lang.Object r0 = r2.a(r8, r0)
            if (r0 != r1) goto L6f
        L6e:
            return r1
        L6f:
            r0 = r7
            r7 = r8
        L71:
            r8 = r7
            r7 = r0
        L73:
            r6.f4542v = r8
            long r7 = r7.f4717a
            r6.S0(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: F.I.O0(F.I, F.q, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P0(F.I r5, F.r r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof F.F
            if (r0 == 0) goto L13
            r0 = r7
            F.F r0 = (F.F) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            F.F r0 = new F.F
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f4513k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            F.r r6 = r0.f4512j
            kotlin.ResultKt.a(r7)
            goto L4e
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r7)
            G.b r7 = r5.f4542v
            if (r7 == 0) goto L51
            G.j r2 = r5.f4541t
            if (r2 == 0) goto L4e
            G.c r4 = new G.c
            r4.<init>(r7)
            r0.f4512j = r6
            r0.m = r3
            java.lang.Object r7 = r2.a(r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = 0
            r5.f4542v = r7
        L51:
            long r6 = r6.f4718a
            r5.T0(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F.I.P0(F.I, F.r, Cj.c):java.lang.Object");
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        this.f4543w = false;
        Q0();
        this.f4544x = 0L;
    }

    public final void Q0() {
        G.b bVar = this.f4542v;
        if (bVar != null) {
            G.j jVar = this.f4541t;
            if (jVar != null) {
                jVar.b(new G.a(bVar));
            }
            this.f4542v = null;
        }
    }

    public abstract Object R0(G g8, H h6);

    public abstract void S0(long j10);

    public abstract void T0(long j10);

    public abstract boolean U0();

    public final void V0(Function1 function1, boolean z5, G.j jVar, EnumC0338i0 enumC0338i0, boolean z6) {
        M0.O o3;
        this.f4539r = function1;
        boolean z10 = true;
        if (this.f4540s != z5) {
            this.f4540s = z5;
            if (!z5) {
                Q0();
                M0.O o10 = this.f4545y;
                if (o10 != null) {
                    L0(o10);
                }
                this.f4545y = null;
            }
            z6 = true;
        }
        if (!Intrinsics.areEqual(this.f4541t, jVar)) {
            Q0();
            this.f4541t = jVar;
        }
        if (this.f4538q != enumC0338i0) {
            this.f4538q = enumC0338i0;
        } else {
            z10 = z6;
        }
        if (!z10 || (o3 = this.f4545y) == null) {
            return;
        }
        o3.M0();
    }

    @Override // S0.z0
    public final void X() {
        M0.O o3 = this.f4545y;
        if (o3 != null) {
            o3.X();
        }
    }

    @Override // S0.z0
    public void f(C0596o c0596o, M0.p pVar, long j10) {
        if (this.f4540s && this.f4545y == null) {
            C0239l c0239l = new C0239l(2, this);
            C0596o c0596o2 = M0.J.f9948a;
            M0.O o3 = new M0.O(null, null, c0239l);
            K0(o3);
            this.f4545y = o3;
        }
        M0.O o10 = this.f4545y;
        if (o10 != null) {
            o10.f(c0596o, pVar, j10);
        }
    }
}
