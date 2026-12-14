package F;

import nl.C4452c;
import q1.InterfaceC4633e;

/* renamed from: F.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0344l0 implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f4702a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4703b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4704c;

    /* renamed from: d, reason: collision with root package name */
    public final C4452c f4705d = new C4452c(false);

    public C0344l0(InterfaceC4633e interfaceC4633e) {
        this.f4702a = interfaceC4633e;
    }

    @Override // q1.InterfaceC4633e
    public final int F(float f6) {
        return this.f4702a.F(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float G(long j10) {
        return this.f4702a.G(j10);
    }

    public final void a() {
        this.f4704c = true;
        C4452c c4452c = this.f4705d;
        if (c4452c.b()) {
            c4452c.c(null);
        }
    }

    @Override // q1.InterfaceC4633e
    public final float a0(int i10) {
        return this.f4702a.a0(i10);
    }

    public final void b() {
        this.f4703b = true;
        C4452c c4452c = this.f4705d;
        if (c4452c.b()) {
            c4452c.c(null);
        }
    }

    @Override // q1.InterfaceC4633e
    public final float b0(float f6) {
        return this.f4702a.b0(f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(Cj.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof F.C0340j0
            if (r0 == 0) goto L13
            r0 = r5
            F.j0 r0 = (F.C0340j0) r0
            int r1 = r0.f4692l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4692l = r1
            goto L18
        L13:
            F.j0 r0 = new F.j0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f4690j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4692l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            r0.f4692l = r3
            nl.c r5 = r4.f4705d
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            r5 = 0
            r4.f4703b = r5
            r4.f4704c = r5
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0344l0.c(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(Cj.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof F.C0342k0
            if (r0 == 0) goto L13
            r0 = r6
            F.k0 r0 = (F.C0342k0) r0
            int r1 = r0.f4699l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4699l = r1
            goto L18
        L13:
            F.k0 r0 = new F.k0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f4697j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4699l
            nl.c r3 = r5.f4705d
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.a(r6)
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.a(r6)
            boolean r6 = r5.f4703b
            if (r6 != 0) goto L4b
            boolean r6 = r5.f4704c
            if (r6 != 0) goto L4b
            r0.f4699l = r4
            java.lang.Object r6 = r3.a(r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r6 = 0
            r3.c(r6)
        L4b:
            boolean r6 = r5.f4703b
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0344l0.e(Cj.c):java.lang.Object");
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f4702a.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f4702a.getDensity();
    }

    @Override // q1.InterfaceC4633e
    public final float i0(float f6) {
        return this.f4702a.i0(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return this.f4702a.k(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long l(long j10) {
        return this.f4702a.l(j10);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        return this.f4702a.m(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long r0(long j10) {
        return this.f4702a.r0(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long s(float f6) {
        return this.f4702a.s(f6);
    }
}
