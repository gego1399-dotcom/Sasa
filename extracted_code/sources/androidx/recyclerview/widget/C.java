package androidx.recyclerview.widget;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class C implements InterfaceC1377m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f21942a;

    /* renamed from: b, reason: collision with root package name */
    public int f21943b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f21944c;

    /* renamed from: d, reason: collision with root package name */
    public int f21945d;

    public final void a(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i12 = this.f21945d;
        int i13 = i12 * 2;
        int[] iArr = this.f21944c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f21944c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i13 >= iArr.length) {
            int[] iArr3 = new int[i12 * 4];
            this.f21944c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f21944c;
        iArr4[i13] = i10;
        iArr4[i13 + 1] = i11;
        this.f21945d++;
    }

    public final void b(RecyclerView recyclerView, boolean z5) {
        this.f21945d = 0;
        int[] iArr = this.f21944c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC1381o0 abstractC1381o0 = recyclerView.n;
        if (recyclerView.m == null || abstractC1381o0 == null || !abstractC1381o0.isItemPrefetchEnabled()) {
            return;
        }
        if (z5) {
            if (!recyclerView.f22132e.q()) {
                abstractC1381o0.collectInitialPrefetchPositions(recyclerView.m.getItemCount(), this);
            }
        } else if (!recyclerView.M()) {
            abstractC1381o0.collectAdjacentPrefetchPositions(this.f21942a, this.f21943b, recyclerView.f22120W0, this);
        }
        int i10 = this.f21945d;
        if (i10 > abstractC1381o0.mPrefetchMaxCountObserved) {
            abstractC1381o0.mPrefetchMaxCountObserved = i10;
            abstractC1381o0.mPrefetchMaxObservedInInitialPrefetch = z5;
            recyclerView.f22128c.m();
        }
    }
}
