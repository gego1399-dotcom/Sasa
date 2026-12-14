package i4;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4459j;
import nl.C4457h;
import nl.C4458i;
import xj.C5218b;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f46929a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f46930b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f46931c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public int f46932d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f46933e;

    /* renamed from: f, reason: collision with root package name */
    public final C3689h[] f46934f;

    /* renamed from: g, reason: collision with root package name */
    public final C4458i f46935g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlin.collections.m f46936h;

    public w(int i10, Function0 function0) {
        this.f46929a = i10;
        this.f46930b = function0;
        this.f46934f = new C3689h[i10];
        int i11 = AbstractC4459j.f53304a;
        this.f46935g = new C4458i(i10, 0);
        this.f46936h = new kotlin.collections.m(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[Catch: all -> 0x007d, TryCatch #1 {all -> 0x007d, blocks: (B:13:0x0046, B:15:0x004a, B:17:0x0050, B:20:0x0057, B:21:0x0071, B:25:0x007f, B:26:0x0087), top: B:12:0x0046, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f A[Catch: all -> 0x007d, TRY_ENTER, TryCatch #1 {all -> 0x007d, blocks: (B:13:0x0046, B:15:0x004a, B:17:0x0050, B:20:0x0057, B:21:0x0071, B:25:0x007f, B:26:0x0087), top: B:12:0x0046, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r7) {
        /*
            r6 = this;
            kotlin.collections.m r0 = r6.f46936h
            boolean r1 = r7 instanceof i4.t
            if (r1 == 0) goto L15
            r1 = r7
            i4.t r1 = (i4.t) r1
            int r2 = r1.f46921l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f46921l = r2
            goto L1a
        L15:
            i4.t r1 = new i4.t
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r7 = r1.f46919j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f46921l
            nl.i r4 = r6.f46935g
            r5 = 1
            if (r3 == 0) goto L35
            if (r3 != r5) goto L2d
            kotlin.ResultKt.a(r7)
            goto L41
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            kotlin.ResultKt.a(r7)
            r1.f46921l = r5
            java.lang.Object r7 = r4.d(r1)
            if (r7 != r2) goto L41
            return r2
        L41:
            java.util.concurrent.locks.ReentrantLock r7 = r6.f46931c     // Catch: java.lang.Throwable -> L7b
            r7.lock()     // Catch: java.lang.Throwable -> L7b
            boolean r1 = r6.f46933e     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L7f
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L71
            int r1 = r6.f46932d     // Catch: java.lang.Throwable -> L7d
            int r2 = r6.f46929a     // Catch: java.lang.Throwable -> L7d
            if (r1 < r2) goto L57
            goto L71
        L57:
            i4.h r1 = new i4.h     // Catch: java.lang.Throwable -> L7d
            kotlin.jvm.functions.Function0 r2 = r6.f46930b     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> L7d
            q4.a r2 = (q4.InterfaceC4643a) r2     // Catch: java.lang.Throwable -> L7d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7d
            i4.h[] r2 = r6.f46934f     // Catch: java.lang.Throwable -> L7d
            int r3 = r6.f46932d     // Catch: java.lang.Throwable -> L7d
            int r5 = r3 + 1
            r6.f46932d = r5     // Catch: java.lang.Throwable -> L7d
            r2[r3] = r1     // Catch: java.lang.Throwable -> L7d
            r0.addLast(r1)     // Catch: java.lang.Throwable -> L7d
        L71:
            java.lang.Object r0 = r0.removeLast()     // Catch: java.lang.Throwable -> L7d
            i4.h r0 = (i4.C3689h) r0     // Catch: java.lang.Throwable -> L7d
            r7.unlock()     // Catch: java.lang.Throwable -> L7b
            return r0
        L7b:
            r7 = move-exception
            goto L8c
        L7d:
            r0 = move-exception
            goto L88
        L7f:
            java.lang.String r0 = "Connection pool is closed"
            r1 = 21
            P4.y.J0(r1, r0)     // Catch: java.lang.Throwable -> L7d
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> L7d
        L88:
            r7.unlock()     // Catch: java.lang.Throwable -> L7b
            throw r0     // Catch: java.lang.Throwable -> L7b
        L8c:
            r4.f()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.w.a(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:13|14|(1:(1:33)(2:30|(1:32)))(1:16)|17|18|19|20|(1:22)(10:24|12|13|14|(0)(0)|17|18|19|20|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        r11 = r11;
        r10 = r10;
        r2 = r0;
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070 A[Catch: all -> 0x0074, TryCatch #2 {all -> 0x0074, blocks: (B:14:0x006c, B:16:0x0070, B:30:0x0078, B:33:0x007f), top: B:13:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005b -> B:12:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r8, P.C0680y r10, Cj.c r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof i4.u
            if (r0 == 0) goto L13
            r0 = r11
            i4.u r0 = (i4.u) r0
            int r1 = r0.f46925o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46925o = r1
            goto L18
        L13:
            i4.u r0 = new i4.u
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f46925o
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            long r8 = r0.f46922j
            kotlin.jvm.internal.Ref$ObjectRef r10 = r0.f46924l
            kotlin.jvm.functions.Function0 r2 = r0.f46923k
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L32
            goto L5d
        L32:
            r11 = move-exception
            goto L67
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            kotlin.ResultKt.a(r11)
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            i4.v r2 = new i4.v     // Catch: java.lang.Throwable -> L62
            r2.<init>(r11, r7, r4)     // Catch: java.lang.Throwable -> L62
            r5 = r10
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5     // Catch: java.lang.Throwable -> L62
            r0.f46923k = r5     // Catch: java.lang.Throwable -> L62
            r0.f46924l = r11     // Catch: java.lang.Throwable -> L62
            r0.f46922j = r8     // Catch: java.lang.Throwable -> L62
            r0.f46925o = r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r2 = dl.N0.c(r8, r2, r0)     // Catch: java.lang.Throwable -> L62
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r2 = r10
            r10 = r11
        L5d:
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r4
            goto L6c
        L62:
            r2 = move-exception
            r6 = r2
            r2 = r10
            r10 = r11
            r11 = r6
        L67:
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r6
        L6c:
            boolean r5 = r0 instanceof dl.K0     // Catch: java.lang.Throwable -> L74
            if (r5 == 0) goto L76
            r10.invoke()     // Catch: java.lang.Throwable -> L74
            goto L7d
        L74:
            r8 = move-exception
            goto L80
        L76:
            if (r0 != 0) goto L7f
            java.lang.Object r11 = r11.f50892a     // Catch: java.lang.Throwable -> L74
            if (r11 == 0) goto L7d
            return r11
        L7d:
            r0 = r2
            goto L3f
        L7f:
            throw r0     // Catch: java.lang.Throwable -> L74
        L80:
            java.lang.Object r9 = r11.f50892a
            i4.h r9 = (i4.C3689h) r9
            if (r9 == 0) goto L89
            r7.e(r9)
        L89:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.w.b(long, P.y, Cj.c):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f46931c;
        reentrantLock.lock();
        try {
            this.f46933e = true;
            for (C3689h c3689h : this.f46934f) {
                if (c3689h != null) {
                    c3689h.close();
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void d(StringBuilder sb2) {
        kotlin.collections.m mVar = this.f46936h;
        ReentrantLock reentrantLock = this.f46931c;
        reentrantLock.lock();
        try {
            C5218b g8 = kotlin.collections.o.g();
            int i10 = mVar.f50849c;
            for (int i11 = 0; i11 < i10; i11++) {
                g8.add(mVar.get(i11));
            }
            C5218b a2 = kotlin.collections.o.a(g8);
            sb2.append('\t' + toString() + " (");
            sb2.append("capacity=" + this.f46929a + ", ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("permits=");
            C4458i c4458i = this.f46935g;
            c4458i.getClass();
            sb3.append(Math.max(C4457h.f53301g.get(c4458i), 0));
            sb3.append(", ");
            sb2.append(sb3.toString());
            sb2.append("queue=(size=" + a2.f() + ")[" + CollectionsKt.T(a2, null, null, null, null, 63) + ']');
            sb2.append(")");
            sb2.append('\n');
            C3689h[] c3689hArr = this.f46934f;
            int length = c3689hArr.length;
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                C3689h c3689h = c3689hArr[i13];
                i12++;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("\t\t[");
                sb4.append(i12);
                sb4.append("] - ");
                sb4.append(c3689h != null ? c3689h.f46883a.toString() : null);
                sb2.append(sb4.toString());
                sb2.append('\n');
                if (c3689h != null) {
                    c3689h.d(sb2);
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void e(C3689h connection) {
        Intrinsics.d(connection, "connection");
        ReentrantLock reentrantLock = this.f46931c;
        reentrantLock.lock();
        try {
            this.f46936h.addLast(connection);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            this.f46935g.f();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
