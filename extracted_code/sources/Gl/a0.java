package gl;

import B.C0134f;
import dc.C2912h0;
import dl.C3059o0;
import dl.E0;
import fl.EnumC3320a;
import hl.AbstractC3613c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Od.w f45587a;

    /* renamed from: b, reason: collision with root package name */
    public static final Od.w f45588b;

    /* renamed from: c, reason: collision with root package name */
    public static final Od.w f45589c;

    static {
        int i10 = 3;
        f45587a = new Od.w("NO_VALUE", i10);
        f45588b = new Od.w("NONE", i10);
        f45589c = new Od.w("PENDING", i10);
    }

    public static final C3438Z a(int i10, int i11, EnumC3320a enumC3320a) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "replay cannot be negative, but was ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(j0.f.f(i11, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i10 <= 0 && i11 <= 0 && enumC3320a != EnumC3320a.f44789a) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC3320a).toString());
        }
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        return new C3438Z(i10, i12, enumC3320a);
    }

    public static /* synthetic */ C3438Z b(int i10, int i11, EnumC3320a enumC3320a, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            enumC3320a = EnumC3320a.f44789a;
        }
        return a(i10, i11, enumC3320a);
    }

    public static final l0 c(Object obj) {
        if (obj == null) {
            obj = AbstractC3613c.f46441b;
        }
        return new l0(obj);
    }

    public static final Object d(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(gl.n0 r4, Kj.n r5, java.lang.Throwable r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof gl.C3455q
            if (r0 == 0) goto L13
            r0 = r7
            gl.q r0 = (gl.C3455q) r0
            int r1 = r0.f45652l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45652l = r1
            goto L18
        L13:
            gl.q r0 = new gl.q
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f45651k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45652l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Throwable r6 = r0.f45650j
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L2b
            goto L43
        L2b:
            r4 = move-exception
            goto L46
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.a(r7)
            r0.f45650j = r6     // Catch: java.lang.Throwable -> L2b
            r0.f45652l = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L2b
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L46:
            if (r6 == 0) goto L4d
            if (r6 == r4) goto L4d
            kotlin.jvm.internal.k.i(r4, r6)
        L4d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.e(gl.n0, Kj.n, java.lang.Throwable, Cj.c):java.lang.Object");
    }

    public static final void f(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }

    public static InterfaceC3447i g(InterfaceC3447i interfaceC3447i, int i10) {
        EnumC3320a enumC3320a = EnumC3320a.f44789a;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(j0.f.f(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            enumC3320a = EnumC3320a.f44790b;
            i10 = 0;
        }
        int i11 = i10;
        EnumC3320a enumC3320a2 = enumC3320a;
        return interfaceC3447i instanceof hl.t ? AbstractC3613c.b((hl.t) interfaceC3447i, null, i11, enumC3320a2, 1) : new hl.g(interfaceC3447i, null, i11, enumC3320a2, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(gl.InterfaceC3447i r4, gl.InterfaceC3448j r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof gl.C3461w
            if (r0 == 0) goto L13
            r0 = r6
            gl.w r0 = (gl.C3461w) r0
            int r1 = r0.f45670l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45670l = r1
            goto L18
        L13:
            gl.w r0 = new gl.w
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f45669k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45670l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.internal.Ref$ObjectRef r4 = r0.f45668j
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L2b
            goto L4d
        L2b:
            r5 = move-exception
            goto L51
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.a(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            gl.y r2 = new gl.y     // Catch: java.lang.Throwable -> L4f
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4f
            r0.f45668j = r6     // Catch: java.lang.Throwable -> L4f
            r0.f45670l = r3     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L4f
            if (r4 != r1) goto L4d
            return r1
        L4d:
            r4 = 0
            return r4
        L4f:
            r5 = move-exception
            r4 = r6
        L51:
            java.lang.Object r4 = r4.f50892a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L5d
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r6 != 0) goto L7f
        L5d:
            Aj.k r6 = r0.getContext()
            dl.o0 r0 = dl.C3059o0.f43021a
            Aj.i r6 = r6.get(r0)
            dl.p0 r6 = (dl.InterfaceC3061p0) r6
            if (r6 == 0) goto L80
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L72
            goto L80
        L72:
            java.util.concurrent.CancellationException r6 = r6.f()
            if (r6 == 0) goto L80
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r6 != 0) goto L7f
            goto L80
        L7f:
            throw r5
        L80:
            if (r4 != 0) goto L83
            return r5
        L83:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L8b
            kotlin.jvm.internal.k.i(r4, r5)
            throw r4
        L8b:
            kotlin.jvm.internal.k.i(r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.h(gl.i, gl.j, Cj.c):java.lang.Object");
    }

    public static final InterfaceC3447i i(C3438Z c3438z) {
        return new S4.j(4, new C3454p(new com.deliveryhero.adtechsdk.di.b(23), c3438z, null));
    }

    public static final InterfaceC3447i j(InterfaceC3447i interfaceC3447i) {
        return ((interfaceC3447i instanceof j0) || (interfaceC3447i instanceof C3446h)) ? interfaceC3447i : new C3446h(interfaceC3447i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #0 {all -> 0x0038, blocks: (B:12:0x0032, B:14:0x005b, B:20:0x0073, B:22:0x007b, B:32:0x004c, B:35:0x0057), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0090 -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(gl.InterfaceC3448j r7, fl.y r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof gl.C3450l
            if (r0 == 0) goto L13
            r0 = r10
            gl.l r0 = (gl.C3450l) r0
            int r1 = r0.f45631o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45631o = r1
            goto L18
        L13:
            gl.l r0 = new gl.l
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.n
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45631o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            boolean r9 = r0.m
            fl.c r7 = r0.f45630l
            fl.y r8 = r0.f45629k
            fl.y r8 = (fl.y) r8
            gl.j r2 = r0.f45628j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L38
        L35:
            r10 = r7
            r7 = r2
            goto L5b
        L38:
            r7 = move-exception
            goto L9c
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            boolean r9 = r0.m
            fl.c r7 = r0.f45630l
            fl.y r8 = r0.f45629k
            fl.y r8 = (fl.y) r8
            gl.j r2 = r0.f45628j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L38
            goto L73
        L50:
            kotlin.ResultKt.a(r10)
            boolean r10 = r7 instanceof gl.n0
            if (r10 != 0) goto La4
            fl.c r10 = r8.iterator()     // Catch: java.lang.Throwable -> L38
        L5b:
            r0.f45628j = r7     // Catch: java.lang.Throwable -> L38
            r2 = r8
            fl.y r2 = (fl.y) r2     // Catch: java.lang.Throwable -> L38
            r0.f45629k = r2     // Catch: java.lang.Throwable -> L38
            r0.f45630l = r10     // Catch: java.lang.Throwable -> L38
            r0.m = r9     // Catch: java.lang.Throwable -> L38
            r0.f45631o = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r2 = r10.c(r0)     // Catch: java.lang.Throwable -> L38
            if (r2 != r1) goto L6f
            goto L92
        L6f:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L73:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L38
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r10 == 0) goto L93
            java.lang.Object r10 = r7.d()     // Catch: java.lang.Throwable -> L38
            r0.f45628j = r2     // Catch: java.lang.Throwable -> L38
            r5 = r8
            fl.y r5 = (fl.y) r5     // Catch: java.lang.Throwable -> L38
            r0.f45629k = r5     // Catch: java.lang.Throwable -> L38
            r0.f45630l = r7     // Catch: java.lang.Throwable -> L38
            r0.m = r9     // Catch: java.lang.Throwable -> L38
            r0.f45631o = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L35
        L92:
            return r1
        L93:
            if (r9 == 0) goto L99
            r7 = 0
            r8.b(r7)
        L99:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L9c:
            throw r7     // Catch: java.lang.Throwable -> L9d
        L9d:
            r10 = move-exception
            if (r9 == 0) goto La3
            Vb.c.f(r8, r7)
        La3:
            throw r10
        La4:
            gl.n0 r7 = (gl.n0) r7
            java.lang.Throwable r7 = r7.f45641a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.k(gl.j, fl.y, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(gl.InterfaceC3447i r6, kotlin.coroutines.Continuation r7) {
        /*
            Od.w r0 = hl.AbstractC3613c.f46441b
            boolean r1 = r7 instanceof gl.C3422I
            if (r1 == 0) goto L15
            r1 = r7
            gl.I r1 = (gl.C3422I) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            gl.I r1 = new gl.I
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.f45544l
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            gl.F r6 = r1.f45543k
            kotlin.jvm.internal.Ref$ObjectRef r2 = r1.f45542j
            kotlin.ResultKt.a(r7)     // Catch: hl.C3611a -> L2f
            goto L67
        L2f:
            r7 = move-exception
            goto L5c
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.a(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r7.f50892a = r0
            gl.F r3 = new gl.F
            r5 = 0
            r3.<init>(r7, r5)
            r1.f45542j = r7     // Catch: hl.C3611a -> L58
            r1.f45543k = r3     // Catch: hl.C3611a -> L58
            r1.m = r4     // Catch: hl.C3611a -> L58
            java.lang.Object r6 = r6.collect(r3, r1)     // Catch: hl.C3611a -> L58
            if (r6 != r2) goto L56
            return r2
        L56:
            r2 = r7
            goto L67
        L58:
            r6 = move-exception
            r2 = r7
            r7 = r6
            r6 = r3
        L5c:
            java.lang.Object r3 = r7.f46435a
            if (r3 != r6) goto L74
            Aj.k r6 = r1.getContext()
            dl.J.m(r6)
        L67:
            java.lang.Object r6 = r2.f50892a
            if (r6 == r0) goto L6c
            return r6
        L6c:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L74:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.l(gl.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(gl.InterfaceC3447i r6, kotlin.jvm.functions.Function2 r7, Cj.c r8) {
        /*
            Od.w r0 = hl.AbstractC3613c.f46441b
            boolean r1 = r8 instanceof gl.C3423J
            if (r1 == 0) goto L15
            r1 = r8
            gl.J r1 = (gl.C3423J) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            gl.J r1 = new gl.J
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.f45547l
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            gl.H r6 = r1.f45546k
            kotlin.jvm.internal.Ref$ObjectRef r7 = r1.f45545j
            kotlin.ResultKt.a(r8)     // Catch: hl.C3611a -> L2f
            goto L67
        L2f:
            r8 = move-exception
            goto L5c
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.a(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            r8.f50892a = r0
            gl.H r3 = new gl.H
            r5 = 0
            r3.<init>(r7, r8, r5)
            r1.f45545j = r8     // Catch: hl.C3611a -> L58
            r1.f45546k = r3     // Catch: hl.C3611a -> L58
            r1.m = r4     // Catch: hl.C3611a -> L58
            java.lang.Object r6 = r6.collect(r3, r1)     // Catch: hl.C3611a -> L58
            if (r6 != r2) goto L56
            return r2
        L56:
            r7 = r8
            goto L67
        L58:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r3
        L5c:
            java.lang.Object r2 = r8.f46435a
            if (r2 != r6) goto L74
            Aj.k r6 = r1.getContext()
            dl.J.m(r6)
        L67:
            java.lang.Object r6 = r7.f50892a
            if (r6 == r0) goto L6c
            return r6
        L6c:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element matching the predicate"
            r6.<init>(r7)
            throw r6
        L74:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.m(gl.i, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(gl.InterfaceC3447i r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof gl.C3425L
            if (r0 == 0) goto L13
            r0 = r6
            gl.L r0 = (gl.C3425L) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            gl.L r0 = new gl.L
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f45553l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            gl.F r5 = r0.f45552k
            kotlin.jvm.internal.Ref$ObjectRef r1 = r0.f45551j
            kotlin.ResultKt.a(r6)     // Catch: hl.C3611a -> L2d
            goto L63
        L2d:
            r6 = move-exception
            goto L58
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            gl.F r2 = new gl.F
            r4 = 1
            r2.<init>(r6, r4)
            r0.f45551j = r6     // Catch: hl.C3611a -> L54
            r0.f45552k = r2     // Catch: hl.C3611a -> L54
            r0.m = r3     // Catch: hl.C3611a -> L54
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: hl.C3611a -> L54
            if (r5 != r1) goto L52
            return r1
        L52:
            r1 = r6
            goto L63
        L54:
            r5 = move-exception
            r1 = r6
            r6 = r5
            r5 = r2
        L58:
            java.lang.Object r2 = r6.f46435a
            if (r2 != r5) goto L66
            Aj.k r5 = r0.getContext()
            dl.J.m(r5)
        L63:
            java.lang.Object r5 = r1.f50892a
            return r5
        L66:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.n(gl.i, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(gl.InterfaceC3447i r5, kotlin.jvm.functions.Function2 r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof gl.C3426M
            if (r0 == 0) goto L13
            r0 = r7
            gl.M r0 = (gl.C3426M) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            gl.M r0 = new gl.M
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f45556l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            gl.H r5 = r0.f45555k
            kotlin.jvm.internal.Ref$ObjectRef r6 = r0.f45554j
            kotlin.ResultKt.a(r7)     // Catch: hl.C3611a -> L2d
            goto L63
        L2d:
            r7 = move-exception
            goto L58
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            gl.H r2 = new gl.H
            r4 = 1
            r2.<init>(r6, r7, r4)
            r0.f45554j = r7     // Catch: hl.C3611a -> L54
            r0.f45555k = r2     // Catch: hl.C3611a -> L54
            r0.m = r3     // Catch: hl.C3611a -> L54
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: hl.C3611a -> L54
            if (r5 != r1) goto L52
            return r1
        L52:
            r6 = r7
            goto L63
        L54:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r2
        L58:
            java.lang.Object r1 = r7.f46435a
            if (r1 != r5) goto L66
            Aj.k r5 = r0.getContext()
            dl.J.m(r5)
        L63:
            java.lang.Object r5 = r6.f50892a
            return r5
        L66:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.a0.o(gl.i, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    public static final InterfaceC3447i p(InterfaceC3447i interfaceC3447i, Aj.k kVar) {
        if (kVar.get(C3059o0.f43021a) == null) {
            return Intrinsics.areEqual(kVar, Aj.l.f841a) ? interfaceC3447i : interfaceC3447i instanceof hl.t ? AbstractC3613c.b((hl.t) interfaceC3447i, kVar, 0, null, 6) : new hl.g(interfaceC3447i, kVar, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + kVar).toString());
    }

    public static final InterfaceC3447i q(InterfaceC3435W interfaceC3435W, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return ((i10 == 0 || i10 == -3) && enumC3320a == EnumC3320a.f44789a) ? interfaceC3435W : new hl.g(interfaceC3435W, kVar, i10, enumC3320a);
    }

    public static final E0 r(C3460v c3460v, dl.G g8) {
        return dl.J.x(g8, null, null, new Mg.k(c3460v, null, 5), 3);
    }

    public static final C3434V s(InterfaceC3447i interfaceC3447i, dl.G g8, e0 e0Var, Object obj) {
        C2912h0 c2912h0;
        hl.e eVar;
        InterfaceC3447i f6;
        fl.m.f44838y0.getClass();
        fl.l lVar = fl.l.f44836a;
        boolean z5 = false;
        int i10 = 5;
        if (!(interfaceC3447i instanceof hl.e) || (f6 = (eVar = (hl.e) interfaceC3447i).f()) == null) {
            EnumC3320a enumC3320a = EnumC3320a.f44789a;
            c2912h0 = new C2912h0(i10, interfaceC3447i, Aj.l.f841a, z5);
        } else {
            int i11 = eVar.f46445b;
            if (i11 == -3 || i11 == -2 || i11 == 0) {
                EnumC3320a enumC3320a2 = EnumC3320a.f44789a;
            }
            c2912h0 = new C2912h0(i10, f6, eVar.f46444a, z5);
        }
        l0 c2 = c(obj);
        dl.J.w(g8, (Aj.k) c2912h0.f42120c, Intrinsics.areEqual(e0Var, d0.f45603a) ? dl.H.f42932a : dl.H.f42935d, new C0134f(e0Var, (InterfaceC3447i) c2912h0.f42119b, c2, obj, (Continuation) null));
        return new C3434V(c2);
    }
}
