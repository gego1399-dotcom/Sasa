package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class O0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f22055a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f22056b = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: c, reason: collision with root package name */
    public int f22057c = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: d, reason: collision with root package name */
    public int f22058d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f22059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f22060f;

    public O0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i10) {
        this.f22060f = staggeredGridLayoutManager;
        this.f22059e = i10;
    }

    public final void a() {
        View view = (View) j0.f.d(1, this.f22055a);
        K0 k02 = (K0) view.getLayoutParams();
        this.f22057c = this.f22060f.f22169d.b(view);
        k02.getClass();
    }

    public final void b() {
        this.f22055a.clear();
        this.f22056b = LinearLayoutManager.INVALID_OFFSET;
        this.f22057c = LinearLayoutManager.INVALID_OFFSET;
        this.f22058d = 0;
    }

    public final int c() {
        return this.f22060f.f22174i ? e(r1.size() - 1, -1) : e(0, this.f22055a.size());
    }

    public final int d() {
        return this.f22060f.f22174i ? e(0, this.f22055a.size()) : e(r1.size() - 1, -1);
    }

    public final int e(int i10, int i11) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f22060f;
        int k10 = staggeredGridLayoutManager.f22169d.k();
        int g8 = staggeredGridLayoutManager.f22169d.g();
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View view = (View) this.f22055a.get(i10);
            int e10 = staggeredGridLayoutManager.f22169d.e(view);
            int b7 = staggeredGridLayoutManager.f22169d.b(view);
            boolean z5 = e10 <= g8;
            boolean z6 = b7 >= k10;
            if (z5 && z6 && (e10 < k10 || b7 > g8)) {
                return staggeredGridLayoutManager.getPosition(view);
            }
            i10 += i12;
        }
        return -1;
    }

    public final int f(int i10) {
        int i11 = this.f22057c;
        if (i11 != Integer.MIN_VALUE) {
            return i11;
        }
        if (this.f22055a.size() == 0) {
            return i10;
        }
        a();
        return this.f22057c;
    }

    public final View g(int i10, int i11) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f22060f;
        ArrayList arrayList = this.f22055a;
        View view = null;
        if (i11 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f22174i && staggeredGridLayoutManager.getPosition(view2) >= i10) || ((!staggeredGridLayoutManager.f22174i && staggeredGridLayoutManager.getPosition(view2) <= i10) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            View view3 = (View) arrayList.get(i12);
            if ((staggeredGridLayoutManager.f22174i && staggeredGridLayoutManager.getPosition(view3) <= i10) || ((!staggeredGridLayoutManager.f22174i && staggeredGridLayoutManager.getPosition(view3) >= i10) || !view3.hasFocusable())) {
                break;
            }
            i12++;
            view = view3;
        }
        return view;
    }

    public final int h(int i10) {
        int i11 = this.f22056b;
        if (i11 != Integer.MIN_VALUE) {
            return i11;
        }
        ArrayList arrayList = this.f22055a;
        if (arrayList.size() == 0) {
            return i10;
        }
        View view = (View) arrayList.get(0);
        K0 k02 = (K0) view.getLayoutParams();
        this.f22056b = this.f22060f.f22169d.e(view);
        k02.getClass();
        return this.f22056b;
    }
}
