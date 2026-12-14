package il;

import dl.AbstractRunnableC3037d0;
import dl.C3039e0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f47260b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public AbstractRunnableC3037d0[] f47261a;

    public final void a(AbstractRunnableC3037d0 abstractRunnableC3037d0) {
        abstractRunnableC3037d0.c((C3039e0) this);
        AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = this.f47261a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f47260b;
        if (abstractRunnableC3037d0Arr == null) {
            abstractRunnableC3037d0Arr = new AbstractRunnableC3037d0[4];
            this.f47261a = abstractRunnableC3037d0Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC3037d0Arr.length) {
            Object[] copyOf = Arrays.copyOf(abstractRunnableC3037d0Arr, atomicIntegerFieldUpdater.get(this) * 2);
            Intrinsics.c(copyOf, "copyOf(...)");
            abstractRunnableC3037d0Arr = (AbstractRunnableC3037d0[]) copyOf;
            this.f47261a = abstractRunnableC3037d0Arr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        abstractRunnableC3037d0Arr[i10] = abstractRunnableC3037d0;
        abstractRunnableC3037d0.f42986b = i10;
        c(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dl.AbstractRunnableC3037d0 b(int r9) {
        /*
            r8 = this;
            dl.d0[] r0 = r8.f47261a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = il.x.f47260b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = r0[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            dl.d0[] r5 = r8.f47261a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r7 = r5[r4]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = r5[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r2 = 0
            r9.c(r2)
            r9.f42986b = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: il.x.b(int):dl.d0");
    }

    public final void c(int i10) {
        while (i10 > 0) {
            AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = this.f47261a;
            Intrinsics.checkNotNull(abstractRunnableC3037d0Arr);
            int i11 = (i10 - 1) / 2;
            AbstractRunnableC3037d0 abstractRunnableC3037d0 = abstractRunnableC3037d0Arr[i11];
            Intrinsics.checkNotNull(abstractRunnableC3037d0);
            AbstractRunnableC3037d0 abstractRunnableC3037d02 = abstractRunnableC3037d0Arr[i10];
            Intrinsics.checkNotNull(abstractRunnableC3037d02);
            if (abstractRunnableC3037d0.compareTo(abstractRunnableC3037d02) <= 0) {
                return;
            }
            d(i10, i11);
            i10 = i11;
        }
    }

    public final void d(int i10, int i11) {
        AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = this.f47261a;
        Intrinsics.checkNotNull(abstractRunnableC3037d0Arr);
        AbstractRunnableC3037d0 abstractRunnableC3037d0 = abstractRunnableC3037d0Arr[i11];
        Intrinsics.checkNotNull(abstractRunnableC3037d0);
        AbstractRunnableC3037d0 abstractRunnableC3037d02 = abstractRunnableC3037d0Arr[i10];
        Intrinsics.checkNotNull(abstractRunnableC3037d02);
        abstractRunnableC3037d0Arr[i10] = abstractRunnableC3037d0;
        abstractRunnableC3037d0Arr[i11] = abstractRunnableC3037d02;
        abstractRunnableC3037d0.f42986b = i10;
        abstractRunnableC3037d02.f42986b = i11;
    }
}
