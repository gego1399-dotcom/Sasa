package androidx.compose.foundation.gestures;

import F.C0350o0;
import F.C0352p0;
import F.C0354q0;
import F.EnumC0338i0;
import F.Z;
import G.j;
import P.u0;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Z f20712a = new Z(1);

    /* renamed from: b, reason: collision with root package name */
    public static final C0352p0 f20713b = new C0352p0();

    /* renamed from: c, reason: collision with root package name */
    public static final C0350o0 f20714c = new C0350o0();

    /* renamed from: d, reason: collision with root package name */
    public static final C0354q0 f20715d = new C0354q0();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(F.F0 r11, long r12, Cj.c r14) {
        /*
            boolean r0 = r14 instanceof F.C0355r0
            if (r0 == 0) goto L13
            r0 = r14
            F.r0 r0 = (F.C0355r0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            F.r0 r0 = new F.r0
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f4721l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.jvm.internal.t r11 = r0.f4720k
            F.F0 r12 = r0.f4719j
            kotlin.ResultKt.a(r14)
            r8 = r11
            r11 = r12
            goto L58
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.a(r14)
            kotlin.jvm.internal.t r8 = new kotlin.jvm.internal.t
            r8.<init>()
            D.f0 r14 = D.f0.f2907a
            D.d r4 = new D.d
            r9 = 0
            r10 = 2
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r8, r9, r10)
            r0.f4719j = r5
            r0.f4720k = r8
            r0.m = r3
            java.lang.Object r11 = r5.f(r14, r4, r0)
            if (r11 != r1) goto L57
            return r1
        L57:
            r11 = r5
        L58:
            float r12 = r8.f50899a
            long r11 = r11.h(r12)
            z0.b r13 = new z0.b
            r13.<init>(r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.a.a(F.F0, long, Cj.c):java.lang.Object");
    }

    public static InterfaceC4837r b(u0 u0Var, EnumC0338i0 enumC0338i0, boolean z5, boolean z6, j jVar) {
        return new ScrollableElement(u0Var, enumC0338i0, z5, z6, jVar);
    }
}
