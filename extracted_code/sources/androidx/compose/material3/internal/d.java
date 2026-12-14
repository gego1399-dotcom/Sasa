package androidx.compose.material3.internal;

import Bj.h;
import Cj.i;
import D.f0;
import F.EnumC0338i0;
import f0.C3235c;
import f0.C3245m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class d {
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlin.jvm.functions.Function0 r4, kotlin.jvm.functions.Function2 r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof f0.C3236d
            if (r0 == 0) goto L13
            r0 = r6
            f0.d r0 = (f0.C3236d) r0
            int r1 = r0.f44337k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44337k = r1
            goto L18
        L13:
            f0.d r0 = new f0.d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f44336j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f44337k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)     // Catch: androidx.compose.material3.internal.a -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r6)
            f0.f r6 = new f0.f     // Catch: androidx.compose.material3.internal.a -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material3.internal.a -> L43
            r0.f44337k = r3     // Catch: androidx.compose.material3.internal.a -> L43
            java.lang.Object r4 = dl.J.k(r6, r0)     // Catch: androidx.compose.material3.internal.a -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.d.a(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    public static final Object b(C3245m c3245m, Object obj, float f6, i iVar) {
        Object b7 = c3245m.b(obj, f0.f2907a, new C3235c(c3245m, f6, null), iVar);
        return b7 == h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, C3245m c3245m, Function2 function2) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        return interfaceC4837r.d(new DraggableAnchorsElement(c3245m, function2));
    }
}
