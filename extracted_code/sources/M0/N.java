package M0;

import S0.AbstractC0880o;
import T0.c1;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.C3056n;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class N implements InterfaceC4633e, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f9958a;

    /* renamed from: b, reason: collision with root package name */
    public final C3056n f9959b;

    /* renamed from: c, reason: collision with root package name */
    public C3056n f9960c;

    /* renamed from: d, reason: collision with root package name */
    public p f9961d = p.f10017b;

    /* renamed from: e, reason: collision with root package name */
    public final Aj.l f9962e = Aj.l.f841a;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O f9963f;

    public N(O o3, C3056n c3056n) {
        this.f9963f = o3;
        this.f9958a = o3;
        this.f9959b = c3056n;
    }

    @Override // q1.InterfaceC4633e
    public final int F(float f6) {
        return this.f9958a.F(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float G(long j10) {
        return this.f9958a.G(j10);
    }

    @Override // q1.InterfaceC4633e
    public final float a0(int i10) {
        return this.f9958a.a0(i10);
    }

    public final Object b(p pVar, Cj.a aVar) {
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(aVar));
        c3056n.s();
        this.f9961d = pVar;
        this.f9960c = c3056n;
        Object r5 = c3056n.r();
        Bj.h.getCOROUTINE_SUSPENDED();
        return r5;
    }

    @Override // q1.InterfaceC4633e
    public final float b0(float f6) {
        return f6 / this.f9958a.getDensity();
    }

    public final long c() {
        O o3 = this.f9963f;
        o3.getClass();
        long r02 = o3.r0(AbstractC0880o.g(o3).f20972z.d());
        long j10 = o3.f9972x;
        float max = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (r02 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float max2 = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (r02 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    public final c1 e() {
        O o3 = this.f9963f;
        o3.getClass();
        return AbstractC0880o.g(o3).f20972z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [dl.p0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [dl.p0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r7, kotlin.jvm.functions.Function2 r9, Cj.c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof M0.K
            if (r0 == 0) goto L13
            r0 = r10
            M0.K r0 = (M0.K) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            M0.K r0 = new M0.K
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f9950k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            dl.E0 r7 = r0.f9949j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L2b
            goto L70
        L2b:
            r8 = move-exception
            goto L76
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.a(r10)
            r4 = 0
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 > 0) goto L54
            dl.n r10 = r6.f9960c
            if (r10 == 0) goto L54
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            M0.q r2 = new M0.q
            r2.<init>(r7)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m66constructorimpl(r2)
            r10.resumeWith(r2)
        L54:
            M0.O r10 = r6.f9963f
            dl.G r10 = r10.y0()
            M0.L r2 = new M0.L
            r4 = 0
            r2.<init>(r7, r6, r4)
            r7 = 3
            dl.E0 r7 = dl.J.x(r10, r4, r4, r2, r7)
            r0.f9949j = r7     // Catch: java.lang.Throwable -> L2b
            r0.m = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r10 = r9.invoke(r6, r0)     // Catch: java.lang.Throwable -> L2b
            if (r10 != r1) goto L70
            return r1
        L70:
            M0.b r8 = M0.C0583b.f9974a
            r7.b(r8)
            return r10
        L76:
            M0.b r9 = M0.C0583b.f9974a
            r7.b(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.N.f(long, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f9958a.f0();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(long r5, F.H0 r7, Cj.a r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof M0.M
            if (r0 == 0) goto L13
            r0 = r8
            M0.M r0 = (M0.M) r0
            int r1 = r0.f9957l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9957l = r1
            goto L18
        L13:
            M0.M r0 = new M0.M
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f9955j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9957l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)     // Catch: M0.q -> L3e
            return r8
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r8)
            r0.f9957l = r3     // Catch: M0.q -> L3e
            java.lang.Object r5 = r4.f(r5, r7, r0)     // Catch: M0.q -> L3e
            if (r5 != r1) goto L3d
            return r1
        L3d:
            return r5
        L3e:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.N.g(long, F.H0, Cj.a):java.lang.Object");
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f9962e;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f9958a.getDensity();
    }

    @Override // q1.InterfaceC4633e
    public final float i0(float f6) {
        return this.f9958a.getDensity() * f6;
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return this.f9958a.k(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long l(long j10) {
        return this.f9958a.l(j10);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        return this.f9958a.m(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long r0(long j10) {
        return this.f9958a.r0(j10);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        O o3 = this.f9963f;
        synchronized (o3.u) {
            o3.f9969t.m(this);
            Unit unit = Unit.INSTANCE;
        }
        this.f9959b.resumeWith(obj);
    }

    @Override // q1.InterfaceC4633e
    public final long s(float f6) {
        return this.f9958a.s(f6);
    }
}
