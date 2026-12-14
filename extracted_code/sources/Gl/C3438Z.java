package gl;

import dl.C3050k;
import dl.C3056n;
import fl.EnumC3320a;
import hl.AbstractC3612b;
import hl.AbstractC3613c;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gl.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3438Z extends AbstractC3612b implements InterfaceC3431S, InterfaceC3447i, hl.t {

    /* renamed from: e, reason: collision with root package name */
    public final int f45576e;

    /* renamed from: f, reason: collision with root package name */
    public final int f45577f;

    /* renamed from: g, reason: collision with root package name */
    public final EnumC3320a f45578g;

    /* renamed from: h, reason: collision with root package name */
    public Object[] f45579h;

    /* renamed from: i, reason: collision with root package name */
    public long f45580i;

    /* renamed from: j, reason: collision with root package name */
    public long f45581j;

    /* renamed from: k, reason: collision with root package name */
    public int f45582k;

    /* renamed from: l, reason: collision with root package name */
    public int f45583l;

    public C3438Z(int i10, int i11, EnumC3320a enumC3320a) {
        this.f45576e = i10;
        this.f45577f = i11;
        this.f45578g = enumC3320a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r8 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
    
        if (r8.i() != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        throw r8.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
    
        r0.f45571j = r5;
        r0.f45572k = r2;
        r0.f45573l = r9;
        r0.m = r8;
        r0.f45575p = 3;
        r5 = r5;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b0, code lost:
    
        if (r2.emit(r10, r0) != r1) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:14:0x0033, B:18:0x007b, B:20:0x0083, B:29:0x0096, B:32:0x009d, B:33:0x00a1, B:35:0x00a2, B:40:0x004d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[EDGE_INSN: B:27:0x0094->B:28:0x0094 BREAK  A[LOOP:0: B:18:0x007b->B:26:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r5v1, types: [hl.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [gl.Z] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [gl.j] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [hl.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [gl.b0] */
    /* JADX WARN: Type inference failed for: r9v8, types: [gl.b0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b0 -> B:15:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object j(gl.C3438Z r8, gl.InterfaceC3448j r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof gl.C3437Y
            if (r0 == 0) goto L13
            r0 = r10
            gl.Y r0 = (gl.C3437Y) r0
            int r1 = r0.f45575p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45575p = r1
            goto L18
        L13:
            gl.Y r0 = new gl.Y
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.n
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45575p
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L60
            r8 = 1
            if (r2 == r8) goto L51
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            dl.p0 r8 = r0.m
            gl.b0 r9 = r0.f45573l
            gl.j r2 = r0.f45572k
            gl.Z r5 = r0.f45571j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L3a
        L36:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L78
        L3a:
            r8 = move-exception
            goto Lb6
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L45:
            dl.p0 r8 = r0.m
            gl.b0 r9 = r0.f45573l
            gl.j r2 = r0.f45572k
            gl.Z r5 = r0.f45571j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L3a
            goto L7b
        L51:
            gl.b0 r9 = r0.f45573l
            gl.j r8 = r0.f45572k
            gl.Z r2 = r0.f45571j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L5d
            r10 = r8
            r8 = r2
            goto L6c
        L5d:
            r8 = move-exception
            r5 = r2
            goto Lb6
        L60:
            kotlin.ResultKt.a(r10)
            hl.d r10 = r8.c()
            gl.b0 r10 = (gl.b0) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6c:
            Aj.k r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb3
            dl.o0 r5 = dl.C3059o0.f43021a     // Catch: java.lang.Throwable -> Lb3
            Aj.i r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lb3
            dl.p0 r2 = (dl.InterfaceC3061p0) r2     // Catch: java.lang.Throwable -> Lb3
        L78:
            r5 = r8
            r8 = r2
            r2 = r10
        L7b:
            java.lang.Object r10 = r5.r(r9)     // Catch: java.lang.Throwable -> L3a
            Od.w r6 = gl.a0.f45587a     // Catch: java.lang.Throwable -> L3a
            if (r10 != r6) goto L94
            r0.f45571j = r5     // Catch: java.lang.Throwable -> L3a
            r0.f45572k = r2     // Catch: java.lang.Throwable -> L3a
            r0.f45573l = r9     // Catch: java.lang.Throwable -> L3a
            r0.m = r8     // Catch: java.lang.Throwable -> L3a
            r0.f45575p = r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r10 = r5.h(r9, r0)     // Catch: java.lang.Throwable -> L3a
            if (r10 != r1) goto L7b
            goto Lb2
        L94:
            if (r8 == 0) goto La2
            boolean r6 = r8.i()     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L9d
            goto La2
        L9d:
            java.util.concurrent.CancellationException r8 = r8.f()     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        La2:
            r0.f45571j = r5     // Catch: java.lang.Throwable -> L3a
            r0.f45572k = r2     // Catch: java.lang.Throwable -> L3a
            r0.f45573l = r9     // Catch: java.lang.Throwable -> L3a
            r0.m = r8     // Catch: java.lang.Throwable -> L3a
            r0.f45575p = r3     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L3a
            if (r10 != r1) goto L36
        Lb2:
            return r1
        Lb3:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb6:
            r5.f(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3438Z.j(gl.Z, gl.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // hl.t
    public final InterfaceC3447i a(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return a0.q(this, kVar, i10, enumC3320a);
    }

    @Override // gl.InterfaceC3431S
    public final boolean b(Object obj) {
        int i10;
        boolean z5;
        Continuation[] continuationArr = AbstractC3613c.f46440a;
        synchronized (this) {
            if (p(obj)) {
                continuationArr = m(continuationArr);
                z5 = true;
            } else {
                z5 = false;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
            }
        }
        return z5;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        return j(this, interfaceC3448j, continuation);
    }

    @Override // hl.AbstractC3612b
    public final hl.d d() {
        b0 b0Var = new b0();
        b0Var.f45593a = -1L;
        return b0Var;
    }

    @Override // hl.AbstractC3612b
    public final hl.d[] e() {
        return new b0[2];
    }

    @Override // gl.InterfaceC3431S, gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        Throwable th2;
        Continuation[] m;
        C3436X c3436x;
        if (b(obj)) {
            return Unit.INSTANCE;
        }
        int i10 = 1;
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        Continuation[] continuationArr = AbstractC3613c.f46440a;
        synchronized (this) {
            try {
                if (p(obj)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        c3056n.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                        m = m(continuationArr);
                        c3436x = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        c3436x = new C3436X(this, n() + this.f45582k + this.f45583l, obj, c3056n);
                        l(c3436x);
                        this.f45583l++;
                        if (this.f45577f == 0) {
                            continuationArr = m(continuationArr);
                        }
                        m = continuationArr;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (c3436x != null) {
                    c3056n.v(new C3050k(i10, c3436x));
                }
                for (Continuation continuation2 : m) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                    }
                }
                Object r5 = c3056n.r();
                if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
                    A2.k.Q(continuation);
                }
                if (r5 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    r5 = Unit.INSTANCE;
                }
                return r5 == Bj.h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object h(b0 b0Var, C3437Y c3437y) {
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(c3437y));
        c3056n.s();
        synchronized (this) {
            try {
                if (q(b0Var) < 0) {
                    b0Var.f45594b = c3056n;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    c3056n.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object r5 = c3056n.r();
        Bj.h.getCOROUTINE_SUSPENDED();
        return r5 == Bj.h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }

    public final void i() {
        if (this.f45577f != 0 || this.f45583l > 1) {
            Object[] objArr = this.f45579h;
            Intrinsics.checkNotNull(objArr);
            while (this.f45583l > 0 && a0.d(objArr, (n() + (this.f45582k + this.f45583l)) - 1) == a0.f45587a) {
                this.f45583l--;
                a0.f(objArr, n() + this.f45582k + this.f45583l, null);
            }
        }
    }

    public final void k() {
        hl.d[] dVarArr;
        Object[] objArr = this.f45579h;
        Intrinsics.checkNotNull(objArr);
        a0.f(objArr, n(), null);
        this.f45582k--;
        long n = n() + 1;
        if (this.f45580i < n) {
            this.f45580i = n;
        }
        if (this.f45581j < n) {
            if (this.f46437b != 0 && (dVarArr = this.f46436a) != null) {
                for (hl.d dVar : dVarArr) {
                    if (dVar != null) {
                        b0 b0Var = (b0) dVar;
                        long j10 = b0Var.f45593a;
                        if (j10 >= 0 && j10 < n) {
                            b0Var.f45593a = n;
                        }
                    }
                }
            }
            this.f45581j = n;
        }
    }

    public final void l(Object obj) {
        int i10 = this.f45582k + this.f45583l;
        Object[] objArr = this.f45579h;
        if (objArr == null) {
            objArr = o(0, 2, null);
        } else if (i10 >= objArr.length) {
            objArr = o(i10, objArr.length * 2, objArr);
        }
        a0.f(objArr, n() + i10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final Continuation[] m(Continuation[] continuationArr) {
        hl.d[] dVarArr;
        b0 b0Var;
        C3056n c3056n;
        int length = continuationArr.length;
        if (this.f46437b != 0 && (dVarArr = this.f46436a) != null) {
            int length2 = dVarArr.length;
            int i10 = 0;
            continuationArr = continuationArr;
            while (i10 < length2) {
                hl.d dVar = dVarArr[i10];
                if (dVar != null && (c3056n = (b0Var = (b0) dVar).f45594b) != null && q(b0Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.c(copyOf, "copyOf(...)");
                        continuationArr = copyOf;
                    }
                    continuationArr[length] = c3056n;
                    b0Var.f45594b = null;
                    length++;
                }
                i10++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    public final long n() {
        return Math.min(this.f45581j, this.f45580i);
    }

    public final Object[] o(int i10, int i11, Object[] objArr) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f45579h = objArr2;
        if (objArr != null) {
            long n = n();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = i12 + n;
                a0.f(objArr2, j10, objArr[((int) j10) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final boolean p(Object obj) {
        int i10 = this.f46437b;
        int i11 = this.f45576e;
        if (i10 != 0) {
            int i12 = this.f45582k;
            int i13 = this.f45577f;
            if (i12 >= i13 && this.f45581j <= this.f45580i) {
                int ordinal = this.f45578g.ordinal();
                if (ordinal == 0) {
                    return false;
                }
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            l(obj);
            int i14 = this.f45582k + 1;
            this.f45582k = i14;
            if (i14 > i13) {
                k();
            }
            long n = n() + this.f45582k;
            long j10 = this.f45580i;
            if (((int) (n - j10)) > i11) {
                s(1 + j10, this.f45581j, n() + this.f45582k, n() + this.f45582k + this.f45583l);
            }
        } else if (i11 != 0) {
            l(obj);
            int i15 = this.f45582k + 1;
            this.f45582k = i15;
            if (i15 > i11) {
                k();
            }
            this.f45581j = n() + this.f45582k;
            return true;
        }
        return true;
    }

    public final long q(b0 b0Var) {
        long j10 = b0Var.f45593a;
        if (j10 < n() + this.f45582k) {
            return j10;
        }
        if (this.f45577f <= 0 && j10 <= n() && this.f45583l != 0) {
            return j10;
        }
        return -1L;
    }

    public final Object r(b0 b0Var) {
        Object obj;
        Continuation[] continuationArr = AbstractC3613c.f46440a;
        synchronized (this) {
            try {
                long q5 = q(b0Var);
                if (q5 < 0) {
                    obj = a0.f45587a;
                } else {
                    long j10 = b0Var.f45593a;
                    Object[] objArr = this.f45579h;
                    Intrinsics.checkNotNull(objArr);
                    Object d7 = a0.d(objArr, q5);
                    if (d7 instanceof C3436X) {
                        d7 = ((C3436X) d7).f45569c;
                    }
                    b0Var.f45593a = q5 + 1;
                    Object obj2 = d7;
                    continuationArr = t(j10);
                    obj = obj2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    public final void s(long j10, long j11, long j12, long j13) {
        long min = Math.min(j11, j10);
        for (long n = n(); n < min; n++) {
            Object[] objArr = this.f45579h;
            Intrinsics.checkNotNull(objArr);
            a0.f(objArr, n, null);
        }
        this.f45580i = j10;
        this.f45581j = j11;
        this.f45582k = (int) (j12 - min);
        this.f45583l = (int) (j13 - j12);
    }

    public final Continuation[] t(long j10) {
        long j11;
        long j12;
        long j13;
        Continuation[] continuationArr;
        Continuation[] continuationArr2;
        hl.d[] dVarArr;
        Od.w wVar = a0.f45587a;
        Continuation[] continuationArr3 = AbstractC3613c.f46440a;
        if (j10 <= this.f45581j) {
            long n = n();
            long j14 = this.f45582k + n;
            int i10 = this.f45577f;
            if (i10 == 0 && this.f45583l > 0) {
                j14++;
            }
            int i11 = 0;
            if (this.f46437b != 0 && (dVarArr = this.f46436a) != null) {
                for (hl.d dVar : dVarArr) {
                    if (dVar != null) {
                        long j15 = ((b0) dVar).f45593a;
                        if (j15 >= 0 && j15 < j14) {
                            j14 = j15;
                        }
                    }
                }
            }
            if (j14 > this.f45581j) {
                long n3 = n() + this.f45582k;
                int min = this.f46437b > 0 ? Math.min(this.f45583l, i10 - ((int) (n3 - j14))) : this.f45583l;
                long j16 = this.f45583l + n3;
                if (min > 0) {
                    j13 = 1;
                    Object[] objArr = this.f45579h;
                    Intrinsics.checkNotNull(objArr);
                    j11 = n;
                    Continuation[] continuationArr4 = new Continuation[min];
                    long j17 = n3;
                    while (true) {
                        if (n3 >= j16) {
                            continuationArr2 = continuationArr4;
                            j12 = j14;
                            break;
                        }
                        Object d7 = a0.d(objArr, n3);
                        continuationArr2 = continuationArr4;
                        if (d7 != wVar) {
                            Intrinsics.b(d7, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            C3436X c3436x = (C3436X) d7;
                            int i12 = i11 + 1;
                            j12 = j14;
                            continuationArr2[i11] = c3436x.f45570d;
                            a0.f(objArr, n3, wVar);
                            a0.f(objArr, j17, c3436x.f45569c);
                            j17++;
                            if (i12 >= min) {
                                break;
                            }
                            i11 = i12;
                        } else {
                            j12 = j14;
                        }
                        n3++;
                        continuationArr4 = continuationArr2;
                        j14 = j12;
                    }
                    n3 = j17;
                    continuationArr = continuationArr2;
                } else {
                    j11 = n;
                    j12 = j14;
                    j13 = 1;
                    continuationArr = continuationArr3;
                }
                int i13 = (int) (n3 - j11);
                long j18 = this.f46437b == 0 ? n3 : j12;
                long max = Math.max(this.f45580i, n3 - Math.min(this.f45576e, i13));
                if (i10 == 0 && max < j16) {
                    Object[] objArr2 = this.f45579h;
                    Intrinsics.checkNotNull(objArr2);
                    if (Intrinsics.areEqual(a0.d(objArr2, max), wVar)) {
                        n3 += j13;
                        max += j13;
                    }
                }
                s(max, j18, n3, j16);
                i();
                return continuationArr.length == 0 ? continuationArr : m(continuationArr);
            }
        }
        return continuationArr3;
    }
}
