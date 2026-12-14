package F;

import kotlin.coroutines.Continuation;
import q1.InterfaceC4633e;

/* renamed from: F.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0336h0 {

    /* renamed from: a, reason: collision with root package name */
    public final F0 f4674a;

    /* renamed from: b, reason: collision with root package name */
    public final A.s0 f4675b;

    /* renamed from: c, reason: collision with root package name */
    public final C0361u0 f4676c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC4633e f4677d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4679f;

    /* renamed from: g, reason: collision with root package name */
    public dl.E0 f4680g;

    /* renamed from: e, reason: collision with root package name */
    public final fl.i f4678e = Rd.A0.a(Integer.MAX_VALUE, null, null, 6);

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4681h = new io.sentry.internal.debugmeta.b(6);

    public C0336h0(F0 f02, A.s0 s0Var, C0361u0 c0361u0, InterfaceC4633e interfaceC4633e) {
        this.f4674a = f02;
        this.f4675b = s0Var;
        this.f4676c = c0361u0;
        this.f4677d = interfaceC4633e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x011c, code lost:
    
        if (r0.invoke(r1, r9) != r10) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(F.C0336h0 r16, F.F0 r17, F.Y r18, float r19, float r20, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0336h0.a(F.h0, F.F0, F.Y, float, float, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(F.C0336h0 r14, kotlin.jvm.internal.Ref.ObjectRef r15, kotlin.jvm.internal.t r16, F.F0 r17, kotlin.jvm.internal.Ref.ObjectRef r18, long r19, Cj.c r21) {
        /*
            r0 = r19
            r2 = r21
            boolean r3 = r2 instanceof F.C0330e0
            if (r3 == 0) goto L17
            r3 = r2
            F.e0 r3 = (F.C0330e0) r3
            int r4 = r3.f4656p
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f4656p = r4
            goto L1c
        L17:
            F.e0 r3 = new F.e0
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f4655o
            java.lang.Object r4 = Bj.h.getCOROUTINE_SUSPENDED()
            int r5 = r3.f4656p
            r6 = 1
            if (r5 == 0) goto L42
            if (r5 != r6) goto L3a
            kotlin.jvm.internal.Ref$ObjectRef r14 = r3.n
            F.F0 r0 = r3.m
            kotlin.jvm.internal.t r1 = r3.f4654l
            kotlin.jvm.internal.Ref$ObjectRef r4 = r3.f4653k
            F.h0 r3 = r3.f4652j
            kotlin.ResultKt.a(r2)
            r9 = r14
            r8 = r0
            r14 = r3
            goto L6f
        L3a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L42:
            kotlin.ResultKt.a(r2)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto L4e
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        L4e:
            F.f0 r2 = new F.f0
            r5 = 0
            r2.<init>(r14, r5)
            r3.f4652j = r14
            r3.f4653k = r15
            r7 = r16
            r3.f4654l = r7
            r8 = r17
            r3.m = r8
            r9 = r18
            r3.n = r9
            r3.f4656p = r6
            java.lang.Object r2 = dl.N0.d(r0, r2, r3)
            if (r2 != r4) goto L6d
            return r4
        L6d:
            r4 = r15
            r1 = r7
        L6f:
            F.Y r2 = (F.Y) r2
            if (r2 == 0) goto Laa
            java.lang.Object r0 = r4.f50892a
            F.Y r0 = (F.Y) r0
            boolean r0 = r0.f4623c
            long r10 = r2.f4621a
            long r12 = r2.f4622b
            F.Y r3 = new F.Y
            r20 = r0
            r15 = r3
            r16 = r10
            r18 = r12
            r15.<init>(r16, r18, r20)
            r0 = r15
            r4.f50892a = r0
            long r3 = r8.e(r10)
            float r0 = r8.g(r3)
            r1.f50899a = r0
            r0 = 30
            r3 = 0
            B.n r0 = B.AbstractC0130d.b(r3, r3, r0)
            r9.f50892a = r0
            r14.e(r2)
            float r14 = r1.f50899a
            boolean r14 = F.X.a(r14)
            r14 = r14 ^ r6
            goto Lab
        Laa:
            r14 = 0
        Lab:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0336h0.b(F.h0, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.t, F.F0, kotlin.jvm.internal.Ref$ObjectRef, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Y d(fl.i iVar) {
        Y y6 = null;
        al.l p1 = androidx.room.I.p1(new S((Object) new B.I(6, iVar), (Continuation) (0 == true ? 1 : 0), 1));
        while (p1.hasNext()) {
            Y y10 = (Y) p1.next();
            if (y6 != null) {
                y10 = y6.a(y10);
            }
            y6 = y10;
        }
        return y6;
    }

    public final float c(D0 d02, float f6) {
        F0 f02 = this.f4674a;
        long h6 = f02.h(f02.d(f6));
        F0 f03 = d02.f4505a;
        return f02.g(f02.e(f03.c(f03.f4525k, h6, 1)));
    }

    public final void e(Y y6) {
        long j10 = y6.f4622b;
        long j11 = y6.f4621a;
        io.sentry.internal.debugmeta.b bVar = this.f4681h;
        ((N0.c) bVar.f49152b).a(Float.intBitsToFloat((int) (j11 >> 32)), j10);
        ((N0.c) bVar.f49153c).a(Float.intBitsToFloat((int) (j11 & 4294967295L)), j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(F.F0 r6, F.C0328d0 r7, Cj.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof F.C0334g0
            if (r0 == 0) goto L13
            r0 = r8
            F.g0 r0 = (F.C0334g0) r0
            int r1 = r0.f4665l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4665l = r1
            goto L18
        L13:
            F.g0 r0 = new F.g0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f4663j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4665l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)
            goto L52
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.a(r8)
            r5.f4679f = r3
            D.b r8 = new D.b
            r2 = 0
            r4 = 5
            r8.<init>(r6, r7, r2, r4)
            r0.f4665l = r3
            dl.F0 r6 = new dl.F0
            Aj.k r7 = r0.getContext()
            r6.<init>(r7, r0)
            java.lang.Object r6 = androidx.room.I.L1(r6, r3, r6, r8)
            Bj.h.getCOROUTINE_SUSPENDED()
            if (r6 != r1) goto L52
            return r1
        L52:
            r6 = 0
            r5.f4679f = r6
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0336h0.f(F.F0, F.d0, Cj.c):java.lang.Object");
    }
}
