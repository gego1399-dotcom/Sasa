package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1353a0 extends AbstractC1385q0 {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f22210a;

    /* renamed from: b, reason: collision with root package name */
    public final J0 f22211b = new J0(this);

    /* renamed from: c, reason: collision with root package name */
    public X f22212c;

    /* renamed from: d, reason: collision with root package name */
    public X f22213d;

    public static int b(View view, Y y6) {
        return ((y6.c(view) / 2) + y6.e(view)) - ((y6.l() / 2) + y6.k());
    }

    public static View c(AbstractC1381o0 abstractC1381o0, Y y6) {
        int childCount = abstractC1381o0.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int l10 = (y6.l() / 2) + y6.k();
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = abstractC1381o0.getChildAt(i11);
            int abs = Math.abs(((y6.c(childAt) / 2) + y6.e(childAt)) - l10);
            if (abs < i10) {
                view = childAt;
                i10 = abs;
            }
        }
        return view;
    }

    public final int[] a(AbstractC1381o0 abstractC1381o0, View view) {
        int[] iArr = new int[2];
        if (abstractC1381o0.canScrollHorizontally()) {
            iArr[0] = b(view, d(abstractC1381o0));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1381o0.canScrollVertically()) {
            iArr[1] = b(view, e(abstractC1381o0));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final Y d(AbstractC1381o0 abstractC1381o0) {
        X x10 = this.f22213d;
        if (x10 == null || x10.f22202a != abstractC1381o0) {
            this.f22213d = new X(abstractC1381o0, 0);
        }
        return this.f22213d;
    }

    public final Y e(AbstractC1381o0 abstractC1381o0) {
        X x10 = this.f22212c;
        if (x10 == null || x10.f22202a != abstractC1381o0) {
            this.f22212c = new X(abstractC1381o0, 1);
        }
        return this.f22212c;
    }

    public final void f() {
        AbstractC1381o0 layoutManager;
        RecyclerView recyclerView = this.f22210a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View c2 = layoutManager.canScrollVertically() ? c(layoutManager, e(layoutManager)) : layoutManager.canScrollHorizontally() ? c(layoutManager, d(layoutManager)) : null;
        if (c2 == null) {
            return;
        }
        int[] a2 = a(layoutManager, c2);
        int i10 = a2[0];
        if (i10 == 0 && a2[1] == 0) {
            return;
        }
        this.f22210a.h0(i10, a2[1], false);
    }
}
