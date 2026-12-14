package Ki;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC5236d f9268a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9269b;

    public i(AbstractC5236d abstractC5236d) {
        this.f9268a = abstractC5236d;
        List list = a.f9240a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Li.d) it.next()).getClass();
            arrayList.add(new Li.i(abstractC5236d));
        }
        this.f9269b = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.nio.charset.Charset r15, Qi.a r16, io.ktor.utils.io.InterfaceC3796t r17, Cj.c r18) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ki.i.a(java.nio.charset.Charset, Qi.a, io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Fi.C0382g r14, java.nio.charset.Charset r15, Qi.a r16, java.lang.Object r17, Cj.c r18) {
        /*
            r13 = this;
            r0 = r18
            xl.d r1 = r13.f9268a
            nc.u r2 = r1.f57787b
            boolean r3 = r0 instanceof Ki.g
            if (r3 == 0) goto L19
            r3 = r0
            Ki.g r3 = (Ki.g) r3
            int r4 = r3.f9265p
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f9265p = r4
            goto L1e
        L19:
            Ki.g r3 = new Ki.g
            r3.<init>(r13, r0)
        L1e:
            java.lang.Object r0 = r3.n
            java.lang.Object r4 = Bj.h.getCOROUTINE_SUSPENDED()
            int r5 = r3.f9265p
            r6 = 1
            if (r5 == 0) goto L43
            if (r5 != r6) goto L3b
            java.lang.Object r14 = r3.m
            Qi.a r15 = r3.f9263l
            java.nio.charset.Charset r4 = r3.f9262k
            Fi.g r3 = r3.f9261j
            kotlin.ResultKt.a(r0)
            r12 = r14
            r11 = r15
            r14 = r3
            r15 = r4
            goto L74
        L3b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L43:
            kotlin.ResultKt.a(r0)
            S4.j r8 = new S4.j
            r0 = 2
            java.util.ArrayList r5 = r13.f9269b
            r8.<init>(r0, r5)
            Ki.f r7 = new Ki.f
            r9 = r14
            r10 = r15
            r11 = r16
            r12 = r17
            r7.<init>(r8, r9, r10, r11, r12)
            Ki.h r0 = new Ki.h
            r5 = 2
            r8 = 0
            r11 = 0
            r0.<init>(r5, r11, r8)
            r3.f9261j = r14
            r3.f9262k = r15
            r11 = r16
            r3.f9263l = r11
            r3.m = r12
            r3.f9265p = r6
            java.lang.Object r0 = gl.a0.o(r7, r0, r3)
            if (r0 != r4) goto L74
            return r4
        L74:
            Ii.e r0 = (Ii.e) r0
            if (r0 == 0) goto L79
            return r0
        L79:
            kotlinx.serialization.KSerializer r0 = com.google.android.gms.internal.auth.AbstractC2093y.G(r2, r11)     // Catch: sl.h -> L7e
            goto L82
        L7e:
            kotlinx.serialization.KSerializer r0 = com.google.android.gms.internal.auth.AbstractC2093y.A(r12, r2)
        L82:
            sl.i r0 = (sl.i) r0
            java.lang.String r0 = r1.b(r12, r0)
            Ii.f r1 = new Ii.f
            Fi.g r14 = im.c.M(r14, r15)
            r1.<init>(r0, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Ki.i.b(Fi.g, java.nio.charset.Charset, Qi.a, java.lang.Object, Cj.c):java.lang.Object");
    }
}
