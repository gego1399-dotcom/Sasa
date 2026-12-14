package b2;

import androidx.room.C1415u;
import dl.E0;
import gl.InterfaceC3447i;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.AbstractC4453d;
import nl.C4452c;

/* renamed from: b2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1432E implements InterfaceC1445h {

    /* renamed from: a, reason: collision with root package name */
    public final C1436I f22643a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1440c f22644b;

    /* renamed from: c, reason: collision with root package name */
    public final dl.G f22645c;

    /* renamed from: d, reason: collision with root package name */
    public final S4.j f22646d;

    /* renamed from: f, reason: collision with root package name */
    public int f22648f;

    /* renamed from: g, reason: collision with root package name */
    public E0 f22649g;

    /* renamed from: i, reason: collision with root package name */
    public final Em.X f22651i;

    /* renamed from: l, reason: collision with root package name */
    public final Em.X f22654l;

    /* renamed from: e, reason: collision with root package name */
    public final C4452c f22647e = AbstractC4453d.a();

    /* renamed from: h, reason: collision with root package name */
    public final C1415u f22650h = new C1415u();

    /* renamed from: j, reason: collision with root package name */
    public final Lazy f22652j = LazyKt.lazy(new C1450m(this, 1));

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f22653k = LazyKt.lazy(new C1450m(this, 0));

    public C1432E(C1436I c1436i, List list, InterfaceC1440c interfaceC1440c, dl.G g8) {
        this.f22643a = c1436i;
        this.f22644b = interfaceC1440c;
        this.f22645c = g8;
        Continuation continuation = null;
        this.f22646d = new S4.j(new I4.j(this, continuation, 6));
        this.f22651i = new Em.X(this, list);
        this.f22654l = new Em.X(g8, new C1428A(0, this), C1429B.f22634c, new G4.b(this, continuation, 8));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:12:0x004a, B:14:0x0052, B:16:0x0056, B:17:0x005c, B:18:0x005e), top: B:11:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(b2.C1432E r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof b2.C1454q
            if (r0 == 0) goto L13
            r0 = r5
            b2.q r0 = (b2.C1454q) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.q r0 = new b2.q
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f22787l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            nl.c r4 = r0.f22786k
            b2.E r0 = r0.f22785j
            kotlin.ResultKt.a(r5)
            r5 = r4
            r4 = r0
            goto L49
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.a(r5)
            nl.c r5 = r4.f22647e
            r0.f22785j = r4
            r0.f22786k = r5
            r0.n = r3
            java.lang.Object r0 = r5.a(r0)
            if (r0 != r1) goto L49
            return r1
        L49:
            r0 = 0
            int r1 = r4.f22648f     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 + (-1)
            r4.f22648f = r1     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L5e
            dl.E0 r1 = r4.f22649g     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L5c
            r1.b(r0)     // Catch: java.lang.Throwable -> L5a
            goto L5c
        L5a:
            r4 = move-exception
            goto L66
        L5c:
            r4.f22649g = r0     // Catch: java.lang.Throwable -> L5a
        L5e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5a
            r5.c(r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L66:
            r5.c(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.b(b2.E, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(8:(1:(1:(2:12|13))(3:15|16|17))|37|38|23|24|(1:26)(1:29)|27|28)(5:39|40|41|(3:43|44|45)(3:49|(1:51)(1:66)|(2:53|(2:55|(1:57))(2:58|59))(2:60|(2:62|63)(2:64|65)))|31)|18|19|20))|69|6|7|(0)(0)|18|19|20|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b9, code lost:
    
        if (r9 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c1, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0075, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0035, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v7, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v8, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v0, types: [b2.E] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(b2.C1432E r9, b2.S r10, Cj.c r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.c(b2.E, b2.S, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:12:0x004a, B:14:0x0051, B:15:0x0062), top: B:11:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(b2.C1432E r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof b2.C1455s
            if (r0 == 0) goto L13
            r0 = r5
            b2.s r0 = (b2.C1455s) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.s r0 = new b2.s
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f22794l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            nl.c r4 = r0.f22793k
            b2.E r0 = r0.f22792j
            kotlin.ResultKt.a(r5)
            r5 = r4
            r4 = r0
            goto L49
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.a(r5)
            nl.c r5 = r4.f22647e
            r0.f22792j = r4
            r0.f22793k = r5
            r0.n = r3
            java.lang.Object r0 = r5.a(r0)
            if (r0 != r1) goto L49
            return r1
        L49:
            r0 = 0
            int r1 = r4.f22648f     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + r3
            r4.f22648f = r1     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            dl.G r1 = r4.f22645c     // Catch: java.lang.Throwable -> L60
            b2.n r2 = new b2.n     // Catch: java.lang.Throwable -> L60
            r2.<init>(r3, r4, r0)     // Catch: java.lang.Throwable -> L60
            r3 = 3
            dl.E0 r1 = dl.J.x(r1, r0, r0, r2, r3)     // Catch: java.lang.Throwable -> L60
            r4.f22649g = r1     // Catch: java.lang.Throwable -> L60
            goto L62
        L60:
            r4 = move-exception
            goto L6a
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L60
            r5.c(r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L6a:
            r5.c(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.d(b2.E, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(b2.C1432E r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.e(b2.E, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|72|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0061, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013d A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012b, B:29:0x013d, B:32:0x0145), top: B:26:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0145 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012b, B:29:0x013d, B:32:0x0145), top: B:26:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1 A[Catch: b -> 0x0061, TryCatch #0 {b -> 0x0061, blocks: (B:36:0x005c, B:37:0x0100, B:40:0x006a, B:41:0x00e2, B:56:0x0087, B:58:0x00a1, B:59:0x00a7, B:65:0x0090, B:68:0x00cf), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(b2.C1432E r9, boolean r10, Cj.c r11) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.f(b2.E, boolean, Cj.c):java.lang.Object");
    }

    @Override // b2.InterfaceC1445h
    public final Object a(Function2 function2, Continuation continuation) {
        n0 n0Var = (n0) continuation.getContext().get(m0.f22773a);
        if (n0Var != null) {
            n0Var.a(this);
        }
        return dl.J.C(new n0(n0Var, this), new I4.j(this, function2, (Continuation) null), continuation);
    }

    public final Q g() {
        return (Q) this.f22653k.getValue();
    }

    @Override // b2.InterfaceC1445h
    public final InterfaceC3447i getData() {
        return this.f22646d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r4.o(r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(Cj.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof b2.C1456t
            if (r0 == 0) goto L13
            r0 = r6
            b2.t r0 = (b2.C1456t) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.t r0 = new b2.t
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f22797l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            int r1 = r0.f22796k
            b2.E r0 = r0.f22795j
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L30
            goto L68
        L30:
            r6 = move-exception
            goto L6f
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            b2.E r2 = r0.f22795j
            kotlin.ResultKt.a(r6)
            goto L53
        L40:
            kotlin.ResultKt.a(r6)
            b2.Q r6 = r5.g()
            r0.f22795j = r5
            r0.n = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L52
            goto L67
        L52:
            r2 = r5
        L53:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            Em.X r4 = r2.f22651i     // Catch: java.lang.Throwable -> L6b
            r0.f22795j = r2     // Catch: java.lang.Throwable -> L6b
            r0.f22796k = r6     // Catch: java.lang.Throwable -> L6b
            r0.n = r3     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r6 = r4.o(r0)     // Catch: java.lang.Throwable -> L6b
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6b:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L6f:
            androidx.room.u r0 = r0.f22650h
            b2.b0 r2 = new b2.b0
            r2.<init>(r1, r6)
            r0.d(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.h(Cj.c):java.lang.Object");
    }

    public final Object i(Cj.c cVar) {
        return ((L) this.f22652j.getValue()).a(new C1452o(3, (Continuation) null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.Object r11, boolean r12, Cj.c r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof b2.C1430C
            if (r0 == 0) goto L13
            r0 = r13
            b2.C r0 = (b2.C1430C) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            b2.C r0 = new b2.C
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f22636k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.u r11 = r0.f22635j
            kotlin.ResultKt.a(r13)
            goto L58
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            kotlin.ResultKt.a(r13)
            kotlin.jvm.internal.u r5 = new kotlin.jvm.internal.u
            r5.<init>()
            kotlin.Lazy r13 = r10.f22652j
            java.lang.Object r13 = r13.getValue()
            b2.L r13 = (b2.L) r13
            b2.D r4 = new b2.D
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f22635j = r5
            r0.m = r3
            java.lang.Object r11 = r13.b(r4, r0)
            if (r11 != r1) goto L57
            return r1
        L57:
            r11 = r5
        L58:
            int r11 = r11.f50900a
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1432E.j(java.lang.Object, boolean, Cj.c):java.lang.Object");
    }
}
