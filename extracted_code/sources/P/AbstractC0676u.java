package P;

import android.os.Build;
import h0.P0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0676u {

    /* renamed from: a, reason: collision with root package name */
    public static final P0 f11962a = new P0(new N5.a(9));

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f11963b;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003e, code lost:
    
        if (r14.f(r11) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(d1.C2836g r10, d1.M r11, h1.InterfaceC3529h r12, java.util.List r13, h0.InterfaceC3500o r14, int r15) {
        /*
            h0.s r14 = (h0.C3507s) r14
            h0.P0 r0 = P.AbstractC0676u.f11962a
            java.lang.Object r0 = r14.j(r0)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            r1 = 0
            if (r0 == 0) goto L94
            java.lang.String r2 = r10.f41673b
            int r2 = r2.length()
            boolean r2 = b(r2)
            if (r2 == 0) goto L94
            r2 = -518708178(0xffffffffe115242e, float:-1.7194824E20)
            r14.W(r2)
            h0.P0 r2 = T0.AbstractC0931u0.n
            java.lang.Object r2 = r14.j(r2)
            r5 = r2
            q1.t r5 = (q1.t) r5
            h0.P0 r2 = T0.AbstractC0931u0.f15469h
            java.lang.Object r2 = r14.j(r2)
            r8 = r2
            q1.e r8 = (q1.InterfaceC4633e) r8
            r2 = r15 & 112(0x70, float:1.57E-43)
            r2 = r2 ^ 48
            r3 = 1
            r4 = 32
            if (r2 <= r4) goto L40
            boolean r2 = r14.f(r11)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            if (r2 != 0) goto L44
        L40:
            r2 = r15 & 48
            if (r2 != r4) goto L46
        L44:
            r2 = r3
            goto L47
        L46:
            r2 = r1
        L47:
            int r4 = r5.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            boolean r4 = r14.d(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r2 = r2 | r4
            boolean r4 = r14.h(r13)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r2 = r2 | r4
            r4 = r15 & 14
            r4 = r4 ^ 6
            r6 = 4
            if (r4 <= r6) goto L62
            boolean r4 = r14.f(r10)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            if (r4 != 0) goto L68
        L62:
            r15 = r15 & 6
            if (r15 != r6) goto L67
            goto L68
        L67:
            r3 = r1
        L68:
            r15 = r2 | r3
            boolean r2 = r14.f(r8)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r15 = r15 | r2
            boolean r2 = r14.h(r12)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r15 = r15 | r2
            java.lang.Object r2 = r14.K()     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            if (r15 != 0) goto L7e
            h0.W r15 = h0.C3498n.f45850a     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            if (r2 != r15) goto L8b
        L7e:
            P.t r3 = new P.t     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r7 = r10
            r4 = r11
            r9 = r12
            r6 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r14.g0(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r2 = r3
        L8b:
            java.lang.Runnable r2 = (java.lang.Runnable) r2     // Catch: java.util.concurrent.RejectedExecutionException -> L90
            r0.execute(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L90
        L90:
            r14.p(r1)
            return
        L94:
            r10 = -517807721(0xffffffffe122e197, float:-1.8778925E20)
            r14.W(r10)
            r14.p(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P.AbstractC0676u.a(d1.g, d1.M, h1.h, java.util.List, h0.o, int):void");
    }

    public static final boolean b(int i10) {
        if (Build.VERSION.SDK_INT >= 28 && i10 >= 8 && i10 < 1000) {
            if (f11963b == null) {
                f11963b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = f11963b;
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
