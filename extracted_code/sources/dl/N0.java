package dl;

import bl.C1543a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class N0 {
    public static final Object a(L0 l02, Function2 function2) {
        J.t(l02, new Z(0, J.o(l02.f47251d.getContext()).a(l02.f42955e, l02, l02.f42974c)));
        return androidx.room.I.L1(l02, false, l02, function2);
    }

    public static final Object b(long j10, Function2 function2, Continuation continuation) {
        if (j10 <= 0) {
            throw new K0("Timed out immediately", null);
        }
        Object a2 = a(new L0(j10, continuation), function2);
        Bj.h.getCOROUTINE_SUSPENDED();
        return a2;
    }

    public static final Object c(long j10, Function2 function2, Cj.c cVar) {
        io.sentry.util.g gVar = C1543a.f23213b;
        long j11 = 0;
        boolean z5 = j10 > 0;
        if (z5) {
            j11 = C1543a.d(C1543a.g(j10, za.f.B0(999999L, bl.c.f23219b)));
        } else if (z5) {
            throw new NoWhenBranchMatchedException();
        }
        return b(j11, function2, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(long r6, kotlin.jvm.functions.Function2 r8, Cj.c r9) {
        /*
            boolean r0 = r9 instanceof dl.M0
            if (r0 == 0) goto L13
            r0 = r9
            dl.M0 r0 = (dl.M0) r0
            int r1 = r0.f42958l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42958l = r1
            goto L18
        L13:
            dl.M0 r0 = new dl.M0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f42957k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f42958l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.internal.Ref$ObjectRef r6 = r0.f42956j
            kotlin.ResultKt.a(r9)     // Catch: dl.K0 -> L2b
            return r9
        L2b:
            r7 = move-exception
            goto L5c
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.a(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3f
            goto L62
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            r0.f42956j = r9     // Catch: dl.K0 -> L5a
            r0.f42958l = r3     // Catch: dl.K0 -> L5a
            dl.L0 r2 = new dl.L0     // Catch: dl.K0 -> L5a
            r2.<init>(r6, r0)     // Catch: dl.K0 -> L5a
            r9.f50892a = r2     // Catch: dl.K0 -> L5a
            java.lang.Object r6 = a(r2, r8)     // Catch: dl.K0 -> L5a
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: dl.K0 -> L5a
            if (r6 != r1) goto L59
            return r1
        L59:
            return r6
        L5a:
            r7 = move-exception
            r6 = r9
        L5c:
            dl.p0 r8 = r7.f42953a
            java.lang.Object r6 = r6.f50892a
            if (r8 != r6) goto L64
        L62:
            r6 = 0
            return r6
        L64:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.N0.d(long, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }
}
