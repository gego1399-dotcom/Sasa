package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1368i {

    /* renamed from: a, reason: collision with root package name */
    public final C1357c0 f22238a;

    /* renamed from: b, reason: collision with root package name */
    public final F.S0 f22239b = new F.S0();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f22240c = new ArrayList();

    public C1368i(C1357c0 c1357c0) {
        this.f22238a = c1357c0;
    }

    public final void a(View view, int i10, boolean z5) {
        RecyclerView recyclerView = this.f22238a.f22220a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : f(i10);
        this.f22239b.K(childCount, z5);
        if (z5) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        G0 K5 = RecyclerView.K(view);
        AbstractC1361e0 abstractC1361e0 = recyclerView.m;
        if (abstractC1361e0 != null && K5 != null) {
            abstractC1361e0.onViewAttachedToWindow(K5);
        }
        ArrayList arrayList = recyclerView.f22093C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((M) recyclerView.f22093C.get(size)).getClass();
            }
        }
    }

    public final void b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z5) {
        RecyclerView recyclerView = this.f22238a.f22220a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : f(i10);
        this.f22239b.K(childCount, z5);
        if (z5) {
            i(view);
        }
        G0 K5 = RecyclerView.K(view);
        if (K5 != null) {
            if (!K5.isTmpDetached() && !K5.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(K5);
                throw new IllegalArgumentException(Re.j.o(recyclerView, sb2));
            }
            K5.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i10) {
        G0 K5;
        int f6 = f(i10);
        this.f22239b.N(f6);
        RecyclerView recyclerView = this.f22238a.f22220a;
        View childAt = recyclerView.getChildAt(f6);
        if (childAt != null && (K5 = RecyclerView.K(childAt)) != null) {
            if (K5.isTmpDetached() && !K5.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(K5);
                throw new IllegalArgumentException(Re.j.o(recyclerView, sb2));
            }
            K5.addFlags(256);
        }
        recyclerView.detachViewFromParent(f6);
    }

    public final View d(int i10) {
        return this.f22238a.f22220a.getChildAt(f(i10));
    }

    public final int e() {
        return this.f22238a.f22220a.getChildCount() - this.f22240c.size();
    }

    public final int f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = this.f22238a.f22220a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            F.S0 s02 = this.f22239b;
            int G5 = i10 - (i11 - s02.G(i11));
            if (G5 == 0) {
                while (s02.I(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += G5;
        }
        return -1;
    }

    public final View g(int i10) {
        return this.f22238a.f22220a.getChildAt(i10);
    }

    public final int h() {
        return this.f22238a.f22220a.getChildCount();
    }

    public final void i(View view) {
        this.f22240c.add(view);
        G0 K5 = RecyclerView.K(view);
        if (K5 != null) {
            K5.onEnteredHiddenState(this.f22238a.f22220a);
        }
    }

    public final int j(View view) {
        int indexOfChild = this.f22238a.f22220a.indexOfChild(view);
        if (indexOfChild == -1) {
            return -1;
        }
        F.S0 s02 = this.f22239b;
        if (s02.I(indexOfChild)) {
            return -1;
        }
        return indexOfChild - s02.G(indexOfChild);
    }

    public final void k(View view) {
        G0 K5;
        if (!this.f22240c.remove(view) || (K5 = RecyclerView.K(view)) == null) {
            return;
        }
        K5.onLeftHiddenState(this.f22238a.f22220a);
    }

    public final String toString() {
        return this.f22239b.toString() + ", hidden list:" + this.f22240c.size();
    }
}
