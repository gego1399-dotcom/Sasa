package io.ktor.utils.io;

import B.C0134f;
import D.i0;
import com.shakebugs.shake.internal.O2;
import dc.C2912h0;
import dl.E0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import jl.AbstractC3995a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import pl.AbstractC4611k;
import pl.C4601a;
import pl.C4607g;

/* loaded from: classes4.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final H f47649a = new H();

    /* renamed from: b, reason: collision with root package name */
    public static final L f47650b = new L(null);

    public static V a(byte[] content) {
        int length = content.length;
        Intrinsics.d(content, "content");
        C4601a c4601a = new C4601a();
        c4601a.h(length, content);
        return new V(c4601a);
    }

    public static final void b(InterfaceC3796t interfaceC3796t) {
        Intrinsics.d(interfaceC3796t, "<this>");
        interfaceC3796t.a(new IOException("Channel was cancelled"));
    }

    public static final void c(G g8, Throwable th2) {
        Intrinsics.d(g8, "<this>");
        if (th2 != null) {
            ((C3790m) g8).a(th2);
            return;
        }
        O2 o22 = new O2(1, g8, G.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 12);
        H h6 = f47649a;
        try {
            Continuation intercepted = Bj.g.intercepted(Bj.g.createCoroutineUnintercepted(o22, h6));
            Result.Companion companion = Result.INSTANCE;
            il.h.f(Result.m66constructorimpl(Unit.INSTANCE), intercepted);
        } catch (Throwable th3) {
            AbstractC3995a.a(th3, h6);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        if (r1.c(r7, r13) == r2) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [io.ktor.utils.io.G] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.G] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00db -> B:24:0x00df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(io.ktor.utils.io.InterfaceC3796t r17, io.ktor.utils.io.G r18, long r19, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.d(io.ktor.utils.io.t, io.ktor.utils.io.G, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        if (r8.c(1, r0) != r1) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #2 {all -> 0x00aa, blocks: (B:25:0x006b, B:27:0x0071), top: B:24:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.ktor.utils.io.G] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009f -> B:23:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(io.ktor.utils.io.InterfaceC3796t r12, io.ktor.utils.io.G r13, Cj.c r14) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.e(io.ktor.utils.io.t, io.ktor.utils.io.G, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0051 -> B:11:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0062 -> B:10:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(io.ktor.utils.io.InterfaceC3796t r10, long r11, Cj.c r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.C3799w
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.w r0 = (io.ktor.utils.io.C3799w) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.utils.io.w r0 = new io.ktor.utils.io.w
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r10 = r0.f47726l
            long r4 = r0.f47725k
            io.ktor.utils.io.t r12 = r0.f47724j
            kotlin.ResultKt.a(r13)
            goto L65
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.a(r13)
            r4 = r11
        L3b:
            r6 = 0
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r13 <= 0) goto L7d
            boolean r13 = r10.e()
            if (r13 != 0) goto L7d
            pl.a r13 = r10.d()
            r13.getClass()
            long r6 = r13.f54034c
            int r13 = (int) r6
            if (r13 != 0) goto L68
            r0.f47724j = r10
            r0.f47725k = r4
            r0.f47726l = r11
            r0.n = r3
            java.lang.Object r13 = r10.c(r3, r0)
            if (r13 != r1) goto L62
            return r1
        L62:
            r8 = r11
            r12 = r10
            r10 = r8
        L65:
            r8 = r10
            r10 = r12
            r11 = r8
        L68:
            pl.a r13 = r10.d()
            long r6 = kotlin.jvm.internal.k.G(r13)
            long r6 = java.lang.Math.min(r11, r6)
            pl.a r13 = r10.d()
            kotlin.jvm.internal.k.s(r13, r6)
            long r11 = r11 - r6
            goto L3b
        L7d:
            long r4 = r4 - r11
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r4)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.f(io.ktor.utils.io.t, long, Cj.c):java.lang.Object");
    }

    public static final Object g(G g8, Cj.c cVar) {
        Intrinsics.d(g8, "<this>");
        C3790m c3790m = (C3790m) g8;
        Throwable b7 = c3790m.b();
        if (b7 != null) {
            throw b7;
        }
        C3790m c3790m2 = g8 instanceof C3790m ? (C3790m) g8 : null;
        if (c3790m2 == null || !c3790m2.f47690b) {
            C4601a k10 = c3790m.k();
            Intrinsics.d(k10, "<this>");
            if (((int) k10.f54034c) < 1048576) {
                return Unit.INSTANCE;
            }
        }
        Object h6 = c3790m.h(cVar);
        return h6 == Bj.h.getCOROUTINE_SUSPENDED() ? h6 : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(io.ktor.utils.io.InterfaceC3796t r4, int r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.x
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.utils.io.x r0 = (io.ktor.utils.io.x) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.x r0 = new io.ktor.utils.io.x
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f47729l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r5 = r0.f47728k
            io.ktor.utils.io.t r4 = r0.f47727j
            kotlin.ResultKt.a(r6)
            goto L4c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.a(r6)
            boolean r6 = r4.e()
            if (r6 == 0) goto L3f
            goto L54
        L3f:
            r0.f47727j = r4
            r0.f47728k = r5
            r0.m = r3
            java.lang.Object r6 = r4.c(r5, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L56
        L54:
            r4 = 0
            return r4
        L56:
            pl.a r4 = r4.d()
            pl.e r4 = r4.peek()
            byte[] r4 = pl.AbstractC4611k.d(r4, r5)
            ql.a r5 = new ql.a
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.h(io.ktor.utils.io.t, int, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(io.ktor.utils.io.InterfaceC3796t r5, byte[] r6, int r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.y
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.y r0 = (io.ktor.utils.io.y) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.utils.io.y r0 = new io.ktor.utils.io.y
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = -1
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            int r7 = r0.f47732l
            byte[] r6 = r0.f47731k
            io.ktor.utils.io.t r5 = r0.f47730j
            kotlin.ResultKt.a(r8)
            goto L60
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.a(r8)
            boolean r8 = r5.e()
            if (r8 == 0) goto L47
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            return r5
        L47:
            pl.a r8 = r5.d()
            boolean r8 = r8.n1()
            if (r8 == 0) goto L60
            r0.f47730j = r5
            r0.f47731k = r6
            r0.f47732l = r7
            r0.n = r4
            java.lang.Object r8 = r5.c(r4, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            boolean r8 = r5.e()
            if (r8 == 0) goto L6c
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            return r5
        L6c:
            pl.a r5 = r5.d()
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r5, r8)
            java.lang.String r8 = "buffer"
            kotlin.jvm.internal.Intrinsics.d(r6, r8)
            r8 = 0
            int r5 = r5.a(r8, r7, r6)
            if (r5 != r3) goto L82
            goto L83
        L82:
            r8 = r5
        L83:
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.i(io.ktor.utils.io.t, byte[], int, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(io.ktor.utils.io.InterfaceC3796t r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof io.ktor.utils.io.z
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.z r0 = (io.ktor.utils.io.z) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.z r0 = new io.ktor.utils.io.z
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f47735l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            pl.a r4 = r0.f47734k
            io.ktor.utils.io.t r2 = r0.f47733j
            kotlin.ResultKt.a(r5)
            r5 = r4
            r4 = r2
            goto L3f
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.a(r5)
            pl.a r5 = new pl.a
            r5.<init>()
        L3f:
            boolean r2 = r4.e()
            if (r2 != 0) goto L59
            pl.a r2 = r4.d()
            r5.e(r2)
            r0.f47733j = r4
            r0.f47734k = r5
            r0.m = r3
            java.lang.Object r2 = r4.c(r3, r0)
            if (r2 != r1) goto L3f
            return r1
        L59:
            java.lang.Throwable r4 = r4.b()
            if (r4 != 0) goto L60
            return r5
        L60:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.j(io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0051 -> B:11:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0062 -> B:10:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(io.ktor.utils.io.InterfaceC3796t r11, int r12, Cj.c r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.A
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.A r0 = (io.ktor.utils.io.A) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.utils.io.A r0 = new io.ktor.utils.io.A
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r11 = r0.f47628l
            pl.a r12 = r0.f47627k
            io.ktor.utils.io.t r2 = r0.f47626j
            kotlin.ResultKt.a(r13)
            goto L64
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.a(r13)
            pl.a r13 = new pl.a
            r13.<init>()
            r10 = r13
            r13 = r12
            r12 = r10
        L42:
            long r4 = r12.f54034c
            long r6 = (long) r13
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L96
            pl.a r2 = r11.d()
            boolean r2 = r2.n1()
            if (r2 == 0) goto L66
            r0.f47626j = r11
            r0.f47627k = r12
            r0.f47628l = r13
            r0.n = r3
            java.lang.Object r2 = r11.c(r3, r0)
            if (r2 != r1) goto L62
            return r1
        L62:
            r2 = r11
            r11 = r13
        L64:
            r13 = r11
            r11 = r2
        L66:
            boolean r2 = r11.e()
            if (r2 != 0) goto L96
            pl.a r2 = r11.d()
            long r4 = kotlin.jvm.internal.k.G(r2)
            long r6 = (long) r13
            long r8 = r12.f54034c
            long r8 = r6 - r8
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 <= 0) goto L88
            pl.a r2 = r11.d()
            long r4 = r12.f54034c
            long r6 = r6 - r4
            r2.b(r12, r6)
            goto L42
        L88:
            pl.a r2 = r11.d()
            long r4 = r2.f(r12)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            goto L42
        L96:
            long r0 = r12.f54034c
            long r2 = (long) r13
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 < 0) goto L9e
            return r12
        L9e:
            java.io.EOFException r11 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r13 = j0.f.l(r13, r0, r1)
            long r0 = r12.f54034c
            java.lang.String r12 = " available"
            java.lang.String r12 = Rh.C.l(r0, r12, r13)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.k(io.ktor.utils.io.t, int, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(io.ktor.utils.io.InterfaceC3796t r8, long r9, Cj.c r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.utils.io.C
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.C r0 = (io.ktor.utils.io.C) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.utils.io.C r0 = new io.ktor.utils.io.C
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            long r8 = r0.f47634l
            pl.a r10 = r0.f47633k
            io.ktor.utils.io.t r2 = r0.f47632j
            kotlin.ResultKt.a(r11)
            r11 = r10
            r9 = r8
            r8 = r2
            goto L42
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.a(r11)
            pl.a r11 = new pl.a
            r11.<init>()
        L42:
            boolean r2 = r8.e()
            if (r2 != 0) goto L8a
            r4 = 0
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 <= 0) goto L8a
            pl.a r2 = r8.d()
            long r6 = kotlin.jvm.internal.k.G(r2)
            int r2 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r2 < 0) goto L72
            pl.a r2 = r8.d()
            long r4 = kotlin.jvm.internal.k.G(r2)
            long r4 = r9 - r4
            pl.a r9 = r8.d()
            long r9 = r9.f(r11)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r9)
            goto L79
        L72:
            pl.a r2 = r8.d()
            r2.b(r11, r9)
        L79:
            r0.f47632j = r8
            r0.f47633k = r11
            r0.f47634l = r4
            r0.n = r3
            java.lang.Object r9 = r8.c(r3, r0)
            if (r9 != r1) goto L88
            return r1
        L88:
            r9 = r4
            goto L42
        L8a:
            r11.getClass()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.l(io.ktor.utils.io.t, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(io.ktor.utils.io.InterfaceC3796t r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof io.ktor.utils.io.B
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.B r0 = (io.ktor.utils.io.B) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.B r0 = new io.ktor.utils.io.B
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f47631l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            pl.a r4 = r0.f47630k
            io.ktor.utils.io.t r2 = r0.f47629j
            kotlin.ResultKt.a(r5)
            r5 = r4
            r4 = r2
            goto L3f
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.a(r5)
            pl.a r5 = new pl.a
            r5.<init>()
        L3f:
            boolean r2 = r4.e()
            if (r2 != 0) goto L59
            pl.a r2 = r4.d()
            r5.e(r2)
            r0.f47629j = r4
            r0.f47630k = r5
            r0.m = r3
            java.lang.Object r2 = r4.c(r3, r0)
            if (r2 != r1) goto L3f
            return r1
        L59:
            java.lang.Throwable r4 = r4.b()
            if (r4 != 0) goto L63
            r5.getClass()
            return r5
        L63:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.m(io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x017f, code lost:
    
        if (r14.f54034c >= r4) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0181, code lost:
    
        r2.f47635j = r8;
        r2.f47636k = r7;
        r2.f47637l = r15;
        r2.m = r14;
        r2.n = r4;
        r2.f47638o = r0;
        r2.f47640q = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0197, code lost:
    
        if (r8.c(1, r2) != r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x019e, code lost:
    
        r1 = "Line exceeds limit of " + r4 + " characters";
        kotlin.jvm.internal.Intrinsics.d(r1, "message");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01be, code lost:
    
        throw new Ri.b(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x009e, code lost:
    
        if (r0.c(1, r2) == r3) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x01dd: INVOKE (r15 I:java.lang.AutoCloseable), (r1 I:java.lang.Throwable) STATIC call: Rd.A0.n(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void (m)], block:B:86:0x01dd */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1 A[Catch: all -> 0x004a, LOOP:0: B:17:0x00c1->B:23:0x0172, LOOP_START, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x0045, B:15:0x00bb, B:17:0x00c1, B:19:0x00cb, B:30:0x00d7, B:32:0x00e1, B:38:0x00fe, B:40:0x010b, B:42:0x0116, B:43:0x0131, B:46:0x012c, B:47:0x0143, B:48:0x0157, B:25:0x015a, B:23:0x0172, B:50:0x0178, B:52:0x0181, B:54:0x019e, B:55:0x01be, B:56:0x01bf, B:59:0x01c8, B:61:0x01ce, B:68:0x0065), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bf A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x0045, B:15:0x00bb, B:17:0x00c1, B:19:0x00cb, B:30:0x00d7, B:32:0x00e1, B:38:0x00fe, B:40:0x010b, B:42:0x0116, B:43:0x0131, B:46:0x012c, B:47:0x0143, B:48:0x0157, B:25:0x015a, B:23:0x0172, B:50:0x0178, B:52:0x0181, B:54:0x019e, B:55:0x01be, B:56:0x01bf, B:59:0x01c8, B:61:0x01ce, B:68:0x0065), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Appendable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0197 -> B:14:0x019a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(io.ktor.utils.io.InterfaceC3796t r18, Hi.c r19, int r20, int r21, Cj.c r22) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.n(io.ktor.utils.io.t, Hi.c, int, int, Cj.c):java.lang.Object");
    }

    public static final void o(int i10, int i11) {
        List list = U.f47662b;
        if ((i10 | i11) == i10) {
            return;
        }
        throw new IOException("Unexpected line ending " + ((Object) U.a(i11)) + ", while expected " + ((Object) U.a(i10)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (f(r5, r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(io.ktor.utils.io.InterfaceC3796t r5, ql.C4673a r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.E
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.E r0 = (io.ktor.utils.io.E) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.E r0 = new io.ktor.utils.io.E
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f47643l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r7)
            goto L67
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            ql.a r6 = r0.f47642k
            io.ktor.utils.io.t r5 = r0.f47641j
            kotlin.ResultKt.a(r7)
            goto L4f
        L3c:
            kotlin.ResultKt.a(r7)
            byte[] r7 = r6.f54414a
            int r7 = r7.length
            r0.f47641j = r5
            r0.f47642k = r6
            r0.m = r4
            java.lang.Object r7 = h(r5, r7, r0)
            if (r7 != r1) goto L4f
            goto L66
        L4f:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r7 == 0) goto L6a
            byte[] r6 = r6.f54414a
            int r6 = r6.length
            long r6 = (long) r6
            r2 = 0
            r0.f47641j = r2
            r0.f47642k = r2
            r0.m = r3
            java.lang.Object r5 = f(r5, r6, r0)
            if (r5 != r1) goto L67
        L66:
            return r1
        L67:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L6a:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.p(io.ktor.utils.io.t, ql.a, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(io.ktor.utils.io.InterfaceC3796t r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof io.ktor.utils.io.F
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.F r0 = (io.ktor.utils.io.F) r0
            int r1 = r0.f47645k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47645k = r1
            goto L18
        L13:
            io.ktor.utils.io.F r0 = new io.ktor.utils.io.F
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f47644j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f47645k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r5)
            r0.f47645k = r3
            java.lang.Object r5 = j(r4, r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            pl.a r5 = (pl.C4601a) r5
            long r0 = r5.f54034c
            int r4 = (int) r0
            byte[] r4 = pl.AbstractC4611k.d(r5, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.q(io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }

    public static Object r(G g8, B.H h6, i0 i0Var) {
        C3790m c3790m = (C3790m) g8;
        C4601a k10 = c3790m.k();
        k10.getClass();
        C4607g g9 = k10.g(1);
        byte[] bArr = g9.f54047a;
        int i10 = g9.f54049c;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i10, bArr.length - i10);
        Intrinsics.checkNotNull(wrap);
        h6.invoke(wrap);
        int position = wrap.position() - i10;
        if (position == 1) {
            g9.f54049c += position;
            k10.f54034c += position;
        } else {
            if (position < 0 || position > g9.a()) {
                StringBuilder l10 = j0.f.l(position, "Invalid number of bytes written: ", ". Should be in 0..");
                l10.append(g9.a());
                throw new IllegalStateException(l10.toString().toString());
            }
            if (position != 0) {
                g9.f54049c += position;
                k10.f54034c += position;
            } else if (AbstractC4611k.c(g9)) {
                k10.d();
            }
        }
        Object h10 = c3790m.h(i0Var);
        return h10 == Bj.h.getCOROUTINE_SUSPENDED() ? h10 : Unit.INSTANCE;
    }

    public static final Object s(G g8, byte[] bArr, int i10, Cj.c cVar) {
        C3790m c3790m = (C3790m) g8;
        c3790m.k().h(i10, bArr);
        Object g9 = g(c3790m, cVar);
        return g9 == Bj.h.getCOROUTINE_SUSPENDED() ? g9 : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.ktor.utils.io.G, io.ktor.utils.io.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object t(io.ktor.utils.io.G r16, pl.InterfaceC4609i r17, Cj.c r18) {
        /*
            r0 = r18
            boolean r1 = r0 instanceof io.ktor.utils.io.I
            if (r1 == 0) goto L15
            r1 = r0
            io.ktor.utils.io.I r1 = (io.ktor.utils.io.I) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            io.ktor.utils.io.I r1 = new io.ktor.utils.io.I
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f47648l
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            pl.i r3 = r1.f47647k
            io.ktor.utils.io.m r5 = r1.f47646j
            kotlin.ResultKt.a(r0)
            r0 = r3
            r3 = r1
            r1 = r0
            r0 = r5
            goto L43
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            kotlin.ResultKt.a(r0)
            r0 = r16
            r3 = r1
            r1 = r17
        L43:
            boolean r5 = r1.n1()
            if (r5 != 0) goto La1
            io.ktor.utils.io.m r0 = (io.ktor.utils.io.C3790m) r0
            pl.a r5 = r0.k()
            long r6 = kotlin.jvm.internal.k.G(r1)
            r5.getClass()
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L8f
            r10 = r6
        L5d:
            int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r12 <= 0) goto L82
            long r12 = r1.U0(r5, r10)
            r14 = -1
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 == 0) goto L6d
            long r10 = r10 - r12
            goto L5d
        L6d:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.String r1 = "Source exhausted before reading "
            java.lang.String r2 = " bytes. Only "
            java.lang.StringBuilder r1 = j0.f.n(r1, r6, r2)
            long r6 = r6 - r10
            java.lang.String r2 = " were read."
            java.lang.String r1 = Rh.C.l(r6, r2, r1)
            r0.<init>(r1)
            throw r0
        L82:
            r3.f47646j = r0
            r3.f47647k = r1
            r3.m = r4
            java.lang.Object r5 = g(r0, r3)
            if (r5 != r2) goto L43
            return r2
        L8f:
            java.lang.String r0 = "byteCount ("
            java.lang.String r1 = ") < 0"
            java.lang.String r0 = A.B.l(r0, r6, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        La1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.J.t(io.ktor.utils.io.G, pl.i, Cj.c):java.lang.Object");
    }

    public static C2912h0 u(dl.G g8, Aj.k coroutineContext, Function2 function2, int i10) {
        if ((i10 & 1) != 0) {
            coroutineContext = Aj.l.f841a;
        }
        Intrinsics.d(g8, "<this>");
        Intrinsics.d(coroutineContext, "coroutineContext");
        C3790m c3790m = new C3790m(false);
        E0 x10 = dl.J.x(g8, coroutineContext, null, new C0134f(function2, c3790m, (Continuation) null), 2);
        x10.l(new W7.p(22, c3790m));
        return new C2912h0(13, c3790m, x10, false);
    }
}
