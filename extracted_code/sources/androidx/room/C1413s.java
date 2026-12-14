package androidx.room;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: androidx.room.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1413s {

    /* renamed from: b, reason: collision with root package name */
    public final long[] f22506b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f22507c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f22508d;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f22510f;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f22505a = new ReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f22509e = new ReentrantLock();

    public C1413s(int i10) {
        this.f22506b = new long[i10];
        this.f22507c = new boolean[i10];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r12.f22510f != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(int[] r13) {
        /*
            r12 = this;
            java.lang.String r0 = "tableIds"
            kotlin.jvm.internal.Intrinsics.d(r13, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r12.f22505a
            r0.lock()
            int r1 = r13.length     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r3 = r2
            r4 = r3
        Le:
            r5 = 1
            if (r3 >= r1) goto L2b
            r6 = r13[r3]     // Catch: java.lang.Throwable -> L26
            long[] r7 = r12.f22506b     // Catch: java.lang.Throwable -> L26
            r8 = r7[r6]     // Catch: java.lang.Throwable -> L26
            r10 = 1
            long r10 = r10 + r8
            r7[r6] = r10     // Catch: java.lang.Throwable -> L26
            r6 = 0
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L28
            r12.f22508d = r5     // Catch: java.lang.Throwable -> L26
            r4 = r5
            goto L28
        L26:
            r13 = move-exception
            goto L3a
        L28:
            int r3 = r3 + 1
            goto Le
        L2b:
            if (r4 != 0) goto L35
            boolean r13 = r12.f22508d     // Catch: java.lang.Throwable -> L26
            if (r13 != 0) goto L35
            boolean r13 = r12.f22510f     // Catch: java.lang.Throwable -> L26
            if (r13 == 0) goto L36
        L35:
            r2 = r5
        L36:
            r0.unlock()
            return r2
        L3a:
            r0.unlock()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1413s.a(int[]):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r14.f22510f != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(int[] r15) {
        /*
            r14 = this;
            java.lang.String r0 = "tableIds"
            kotlin.jvm.internal.Intrinsics.d(r15, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r14.f22505a
            r0.lock()
            int r1 = r15.length     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r3 = r2
            r4 = r3
        Le:
            r5 = 1
            if (r3 >= r1) goto L2a
            r6 = r15[r3]     // Catch: java.lang.Throwable -> L25
            long[] r7 = r14.f22506b     // Catch: java.lang.Throwable -> L25
            r8 = r7[r6]     // Catch: java.lang.Throwable -> L25
            r10 = 1
            long r12 = r8 - r10
            r7[r6] = r12     // Catch: java.lang.Throwable -> L25
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 != 0) goto L27
            r14.f22508d = r5     // Catch: java.lang.Throwable -> L25
            r4 = r5
            goto L27
        L25:
            r15 = move-exception
            goto L39
        L27:
            int r3 = r3 + 1
            goto Le
        L2a:
            if (r4 != 0) goto L34
            boolean r15 = r14.f22508d     // Catch: java.lang.Throwable -> L25
            if (r15 != 0) goto L34
            boolean r15 = r14.f22510f     // Catch: java.lang.Throwable -> L25
            if (r15 == 0) goto L35
        L34:
            r2 = r5
        L35:
            r0.unlock()
            return r2
        L39:
            r0.unlock()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1413s.b(int[]):boolean");
    }
}
