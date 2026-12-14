package fl;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q extends il.s {

    /* renamed from: e, reason: collision with root package name */
    public final i f44842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f44843f;

    public q(long j10, q qVar, i iVar, int i10) {
        super(j10, qVar, i10);
        this.f44842e = iVar;
        this.f44843f = new AtomicReferenceArray(k.f44820b * 2);
    }

    @Override // il.s
    public final int g() {
        return k.f44820b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x005a, code lost:
    
        n(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005d, code lost:
    
        if (r1 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005f, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        r7 = r4.f44816b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0064, code lost:
    
        if (r7 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0066, code lost:
    
        Hf.c.r(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0069, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    @Override // il.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r7, Aj.k r8) {
        /*
            r6 = this;
            int r0 = fl.k.f44820b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            int r0 = r7 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r6.f44843f
            java.lang.Object r0 = r2.get(r0)
        L12:
            java.lang.Object r2 = r6.l(r7)
            boolean r3 = r2 instanceof dl.R0
            fl.i r4 = r6.f44842e
            r5 = 0
            if (r3 != 0) goto L6a
            boolean r3 = r2 instanceof fl.C3319A
            if (r3 == 0) goto L22
            goto L6a
        L22:
            Od.w r3 = fl.k.f44828j
            if (r2 == r3) goto L5a
            Od.w r3 = fl.k.f44829k
            if (r2 != r3) goto L2b
            goto L5a
        L2b:
            Od.w r3 = fl.k.f44825g
            if (r2 == r3) goto L12
            Od.w r3 = fl.k.f44824f
            if (r2 != r3) goto L34
            goto L12
        L34:
            Od.w r7 = fl.k.f44827i
            if (r2 == r7) goto L8b
            Od.w r7 = fl.k.f44822d
            if (r2 != r7) goto L3d
            goto L8b
        L3d:
            Od.w r7 = fl.k.f44830l
            if (r2 != r7) goto L42
            goto L8b
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            r6.n(r7, r5)
            if (r1 == 0) goto L8b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            kotlin.jvm.functions.Function1 r7 = r4.f44816b
            if (r7 == 0) goto L8b
            Hf.c.r(r7, r0, r8)
            return
        L6a:
            if (r1 == 0) goto L6f
            Od.w r3 = fl.k.f44828j
            goto L71
        L6f:
            Od.w r3 = fl.k.f44829k
        L71:
            boolean r2 = r6.k(r7, r2, r3)
            if (r2 == 0) goto L12
            r6.n(r7, r5)
            r2 = r1 ^ 1
            r6.m(r7, r2)
            if (r1 == 0) goto L8b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            kotlin.jvm.functions.Function1 r7 = r4.f44816b
            if (r7 == 0) goto L8b
            Hf.c.r(r7, r0, r8)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.q.h(int, Aj.k):void");
    }

    public final boolean k(int i10, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i11 = (i10 * 2) + 1;
        do {
            atomicReferenceArray = this.f44843f;
            if (atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i11) == obj);
        return false;
    }

    public final Object l(int i10) {
        return this.f44843f.get((i10 * 2) + 1);
    }

    public final void m(int i10, boolean z5) {
        if (z5) {
            i iVar = this.f44842e;
            Intrinsics.checkNotNull(iVar);
            iVar.L((this.f47253c * k.f44820b) + i10);
        }
        i();
    }

    public final void n(int i10, Object obj) {
        this.f44843f.set(i10 * 2, obj);
    }

    public final void o(int i10, Object obj) {
        this.f44843f.set((i10 * 2) + 1, obj);
    }
}
