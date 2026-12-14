package androidx.recyclerview.widget;

import Hh.C0455k;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends AbstractC1381o0 implements A0 {

    /* renamed from: b, reason: collision with root package name */
    public final int f22167b;

    /* renamed from: c, reason: collision with root package name */
    public final O0[] f22168c;

    /* renamed from: d, reason: collision with root package name */
    public final Y f22169d;

    /* renamed from: e, reason: collision with root package name */
    public final Y f22170e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22171f;

    /* renamed from: g, reason: collision with root package name */
    public int f22172g;

    /* renamed from: h, reason: collision with root package name */
    public final N f22173h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f22174i;

    /* renamed from: k, reason: collision with root package name */
    public final BitSet f22176k;
    public final M0 n;

    /* renamed from: o, reason: collision with root package name */
    public final int f22178o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f22179p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f22180q;

    /* renamed from: r, reason: collision with root package name */
    public SavedState f22181r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f22182s;

    /* renamed from: t, reason: collision with root package name */
    public final C0455k f22183t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int[] f22184v;

    /* renamed from: w, reason: collision with root package name */
    public final RunnableC1393x f22185w;

    /* renamed from: j, reason: collision with root package name */
    public boolean f22175j = false;

    /* renamed from: l, reason: collision with root package name */
    public int f22177l = -1;
    public int m = LinearLayoutManager.INVALID_OFFSET;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new N0();

        /* renamed from: a, reason: collision with root package name */
        public int f22190a;

        /* renamed from: b, reason: collision with root package name */
        public int f22191b;

        /* renamed from: c, reason: collision with root package name */
        public int f22192c;

        /* renamed from: d, reason: collision with root package name */
        public int[] f22193d;

        /* renamed from: e, reason: collision with root package name */
        public int f22194e;

        /* renamed from: f, reason: collision with root package name */
        public int[] f22195f;

        /* renamed from: g, reason: collision with root package name */
        public ArrayList f22196g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f22197h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f22198i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f22199j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f22190a);
            parcel.writeInt(this.f22191b);
            parcel.writeInt(this.f22192c);
            if (this.f22192c > 0) {
                parcel.writeIntArray(this.f22193d);
            }
            parcel.writeInt(this.f22194e);
            if (this.f22194e > 0) {
                parcel.writeIntArray(this.f22195f);
            }
            parcel.writeInt(this.f22197h ? 1 : 0);
            parcel.writeInt(this.f22198i ? 1 : 0);
            parcel.writeInt(this.f22199j ? 1 : 0);
            parcel.writeList(this.f22196g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f22167b = -1;
        this.f22174i = false;
        M0 m02 = new M0();
        this.n = m02;
        this.f22178o = 2;
        this.f22182s = new Rect();
        C0455k c0455k = new C0455k();
        c0455k.f6579g = this;
        c0455k.f();
        this.f22183t = c0455k;
        this.u = true;
        this.f22185w = new RunnableC1393x(2, this);
        C1379n0 properties = AbstractC1381o0.getProperties(context, attributeSet, i10, i11);
        int i12 = properties.f22274a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i12 != this.f22171f) {
            this.f22171f = i12;
            Y y6 = this.f22169d;
            this.f22169d = this.f22170e;
            this.f22170e = y6;
            requestLayout();
        }
        int i13 = properties.f22275b;
        assertNotInLayoutOrScroll(null);
        if (i13 != this.f22167b) {
            m02.b();
            requestLayout();
            this.f22167b = i13;
            this.f22176k = new BitSet(this.f22167b);
            this.f22168c = new O0[this.f22167b];
            for (int i14 = 0; i14 < this.f22167b; i14++) {
                this.f22168c[i14] = new O0(this, i14);
            }
            requestLayout();
        }
        boolean z5 = properties.f22276c;
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f22181r;
        if (savedState != null && savedState.f22197h != z5) {
            savedState.f22197h = z5;
        }
        this.f22174i = z5;
        requestLayout();
        N n = new N();
        n.f22041a = true;
        n.f22046f = 0;
        n.f22047g = 0;
        this.f22173h = n;
        this.f22169d = Y.a(this, this.f22171f);
        this.f22170e = Y.a(this, 1 - this.f22171f);
    }

    public static int B(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    public final void A(O0 o02, int i10, int i11) {
        int i12 = o02.f22058d;
        int i13 = o02.f22059e;
        if (i10 != -1) {
            int i14 = o02.f22057c;
            if (i14 == Integer.MIN_VALUE) {
                o02.a();
                i14 = o02.f22057c;
            }
            if (i14 - i12 >= i11) {
                this.f22176k.set(i13, false);
                return;
            }
            return;
        }
        int i15 = o02.f22056b;
        if (i15 == Integer.MIN_VALUE) {
            View view = (View) o02.f22055a.get(0);
            K0 k02 = (K0) view.getLayoutParams();
            o02.f22056b = o02.f22060f.f22169d.e(view);
            k02.getClass();
            i15 = o02.f22056b;
        }
        if (i15 + i12 <= i11) {
            this.f22176k.set(i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.f22181r == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean canScrollHorizontally() {
        return this.f22171f == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean canScrollVertically() {
        return this.f22171f == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean checkLayoutParams(C1383p0 c1383p0) {
        return c1383p0 instanceof K0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void collectAdjacentPrefetchPositions(int i10, int i11, C0 c0, InterfaceC1377m0 interfaceC1377m0) {
        N n;
        int f6;
        int i12;
        if (this.f22171f != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        t(i10, c0);
        int[] iArr = this.f22184v;
        if (iArr == null || iArr.length < this.f22167b) {
            this.f22184v = new int[this.f22167b];
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = this.f22167b;
            n = this.f22173h;
            if (i13 >= i15) {
                break;
            }
            if (n.f22044d == -1) {
                f6 = n.f22046f;
                i12 = this.f22168c[i13].h(f6);
            } else {
                f6 = this.f22168c[i13].f(n.f22047g);
                i12 = n.f22047g;
            }
            int i16 = f6 - i12;
            if (i16 >= 0) {
                this.f22184v[i14] = i16;
                i14++;
            }
            i13++;
        }
        Arrays.sort(this.f22184v, 0, i14);
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = n.f22043c;
            if (i18 < 0 || i18 >= c0.b()) {
                return;
            }
            ((C) interfaceC1377m0).a(n.f22043c, this.f22184v[i17]);
            n.f22043c += n.f22044d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollExtent(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z5 = !this.u;
        return AbstractC1356c.b(c0, this.f22169d, h(z5), g(z5), this, this.u);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollOffset(C0 c0) {
        return e(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollRange(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z5 = !this.u;
        return AbstractC1356c.d(c0, this.f22169d, h(z5), g(z5), this, this.u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if ((r4 < k()) != r3.f22175j) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.f22175j != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // androidx.recyclerview.widget.A0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF computeScrollVectorForPosition(int r4) {
        /*
            r3 = this;
            int r0 = r3.getChildCount()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.f22175j
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.k()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.f22175j
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r4 = 0
            return r4
        L24:
            int r0 = r3.f22171f
            r2 = 0
            if (r0 != 0) goto L2f
            float r0 = (float) r1
            r4.x = r0
            r4.y = r2
            return r4
        L2f:
            r4.x = r2
            float r0 = (float) r1
            r4.y = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollVectorForPosition(int):android.graphics.PointF");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollExtent(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z5 = !this.u;
        return AbstractC1356c.b(c0, this.f22169d, h(z5), g(z5), this, this.u);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollOffset(C0 c0) {
        return e(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollRange(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z5 = !this.u;
        return AbstractC1356c.d(c0, this.f22169d, h(z5), g(z5), this, this.u);
    }

    public final boolean d() {
        int k10;
        if (getChildCount() != 0 && this.f22178o != 0 && isAttachedToWindow()) {
            if (this.f22175j) {
                k10 = l();
                k();
            } else {
                k10 = k();
                l();
            }
            if (k10 == 0 && p() != null) {
                this.n.b();
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    public final int e(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z5 = !this.u;
        return AbstractC1356c.c(c0, this.f22169d, h(z5), g(z5), this, this.u, this.f22175j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0289, code lost:
    
        r0.u(r21, r10);
     */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(androidx.recyclerview.widget.v0 r21, androidx.recyclerview.widget.N r22, androidx.recyclerview.widget.C0 r23) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.f(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.N, androidx.recyclerview.widget.C0):int");
    }

    public final View g(boolean z5) {
        int k10 = this.f22169d.k();
        int g8 = this.f22169d.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int e10 = this.f22169d.e(childAt);
            int b7 = this.f22169d.b(childAt);
            if (b7 > k10 && e10 < g8) {
                if (b7 <= g8 || !z5) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateDefaultLayoutParams() {
        return this.f22171f == 0 ? new K0(-2, -1) : new K0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new K0(context, attributeSet);
    }

    public final View h(boolean z5) {
        int k10 = this.f22169d.k();
        int g8 = this.f22169d.g();
        int childCount = getChildCount();
        View view = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int e10 = this.f22169d.e(childAt);
            if (this.f22169d.b(childAt) > k10 && e10 < g8) {
                if (e10 >= k10 || !z5) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void i(v0 v0Var, C0 c0, boolean z5) {
        int g8;
        int m = m(LinearLayoutManager.INVALID_OFFSET);
        if (m != Integer.MIN_VALUE && (g8 = this.f22169d.g() - m) > 0) {
            int i10 = g8 - (-scrollBy(-g8, v0Var, c0));
            if (!z5 || i10 <= 0) {
                return;
            }
            this.f22169d.o(i10);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean isAutoMeasureEnabled() {
        return this.f22178o != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final void j(v0 v0Var, C0 c0, boolean z5) {
        int k10;
        int n = n(Integer.MAX_VALUE);
        if (n != Integer.MAX_VALUE && (k10 = n - this.f22169d.k()) > 0) {
            int scrollBy = k10 - scrollBy(k10, v0Var, c0);
            if (!z5 || scrollBy <= 0) {
                return;
            }
            this.f22169d.o(-scrollBy);
        }
    }

    public final int k() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int l() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int m(int i10) {
        int f6 = this.f22168c[0].f(i10);
        for (int i11 = 1; i11 < this.f22167b; i11++) {
            int f10 = this.f22168c[i11].f(i10);
            if (f10 > f6) {
                f6 = f10;
            }
        }
        return f6;
    }

    public final int n(int i10) {
        int h6 = this.f22168c[0].h(i10);
        for (int i11 = 1; i11 < this.f22167b; i11++) {
            int h10 = this.f22168c[i11].h(i10);
            if (h10 < h6) {
                h6 = h10;
            }
        }
        return h6;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.o(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f22167b; i11++) {
            O0 o02 = this.f22168c[i11];
            int i12 = o02.f22056b;
            if (i12 != Integer.MIN_VALUE) {
                o02.f22056b = i12 + i10;
            }
            int i13 = o02.f22057c;
            if (i13 != Integer.MIN_VALUE) {
                o02.f22057c = i13 + i10;
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f22167b; i11++) {
            O0 o02 = this.f22168c[i11];
            int i12 = o02.f22056b;
            if (i12 != Integer.MIN_VALUE) {
                o02.f22056b = i12 + i10;
            }
            int i13 = o02.f22057c;
            if (i13 != Integer.MIN_VALUE) {
                o02.f22057c = i13 + i10;
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onAdapterChanged(AbstractC1361e0 abstractC1361e0, AbstractC1361e0 abstractC1361e02) {
        this.n.b();
        for (int i10 = 0; i10 < this.f22167b; i10++) {
            this.f22168c[i10].b();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onDetachedFromWindow(RecyclerView recyclerView, v0 v0Var) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.f22185w);
        for (int i10 = 0; i10 < this.f22167b; i10++) {
            this.f22168c[i10].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x003b, code lost:
    
        if (r7.f22171f == 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0041, code lost:
    
        if (r7.f22171f == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x004d, code lost:
    
        if (isLayoutRTL() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0059, code lost:
    
        if (isLayoutRTL() == false) goto L29;
     */
    @Override // androidx.recyclerview.widget.AbstractC1381o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r8, int r9, androidx.recyclerview.widget.v0 r10, androidx.recyclerview.widget.C0 r11) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View h6 = h(false);
            View g8 = g(false);
            if (h6 == null || g8 == null) {
                return;
            }
            int position = getPosition(h6);
            int position2 = getPosition(g8);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        o(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.n.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        o(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        o(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        o(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutChildren(v0 v0Var, C0 c0) {
        r(v0Var, c0, true);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutCompleted(C0 c0) {
        this.f22177l = -1;
        this.m = LinearLayoutManager.INVALID_OFFSET;
        this.f22181r = null;
        this.f22183t.f();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f22181r = savedState;
            if (this.f22177l != -1) {
                savedState.f22190a = -1;
                savedState.f22191b = -1;
                savedState.f22193d = null;
                savedState.f22192c = 0;
                savedState.f22194e = 0;
                savedState.f22195f = null;
                savedState.f22196g = null;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final Parcelable onSaveInstanceState() {
        int h6;
        int k10;
        int[] iArr;
        SavedState savedState = this.f22181r;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f22192c = savedState.f22192c;
            savedState2.f22190a = savedState.f22190a;
            savedState2.f22191b = savedState.f22191b;
            savedState2.f22193d = savedState.f22193d;
            savedState2.f22194e = savedState.f22194e;
            savedState2.f22195f = savedState.f22195f;
            savedState2.f22197h = savedState.f22197h;
            savedState2.f22198i = savedState.f22198i;
            savedState2.f22199j = savedState.f22199j;
            savedState2.f22196g = savedState.f22196g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.f22197h = this.f22174i;
        savedState3.f22198i = this.f22179p;
        savedState3.f22199j = this.f22180q;
        M0 m02 = this.n;
        if (m02 == null || (iArr = (int[]) m02.f22039a) == null) {
            savedState3.f22194e = 0;
        } else {
            savedState3.f22195f = iArr;
            savedState3.f22194e = iArr.length;
            savedState3.f22196g = (ArrayList) m02.f22040b;
        }
        if (getChildCount() <= 0) {
            savedState3.f22190a = -1;
            savedState3.f22191b = -1;
            savedState3.f22192c = 0;
            return savedState3;
        }
        savedState3.f22190a = this.f22179p ? l() : k();
        View g8 = this.f22175j ? g(true) : h(true);
        savedState3.f22191b = g8 != null ? getPosition(g8) : -1;
        int i10 = this.f22167b;
        savedState3.f22192c = i10;
        savedState3.f22193d = new int[i10];
        for (int i11 = 0; i11 < this.f22167b; i11++) {
            if (this.f22179p) {
                h6 = this.f22168c[i11].f(LinearLayoutManager.INVALID_OFFSET);
                if (h6 != Integer.MIN_VALUE) {
                    k10 = this.f22169d.g();
                    h6 -= k10;
                    savedState3.f22193d[i11] = h6;
                } else {
                    savedState3.f22193d[i11] = h6;
                }
            } else {
                h6 = this.f22168c[i11].h(LinearLayoutManager.INVALID_OFFSET);
                if (h6 != Integer.MIN_VALUE) {
                    k10 = this.f22169d.k();
                    h6 -= k10;
                    savedState3.f22193d[i11] = h6;
                } else {
                    savedState3.f22193d[i11] = h6;
                }
            }
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View p() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.p():android.view.View");
    }

    public final void q(View view, int i10, int i11) {
        Rect rect = this.f22182s;
        calculateItemDecorationsForChild(view, rect);
        K0 k02 = (K0) view.getLayoutParams();
        int B10 = B(i10, ((ViewGroup.MarginLayoutParams) k02).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) k02).rightMargin + rect.right);
        int B11 = B(i11, ((ViewGroup.MarginLayoutParams) k02).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) k02).bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, B10, B11, k02)) {
            view.measure(B10, B11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ac, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a8, code lost:
    
        if ((r11 < k()) != r16.f22175j) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x041a, code lost:
    
        if (d() != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019a, code lost:
    
        if (r16.f22175j != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01aa, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Type inference failed for: r6v14, types: [int[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(androidx.recyclerview.widget.v0 r17, androidx.recyclerview.widget.C0 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.r(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0, boolean):void");
    }

    public final boolean s(int i10) {
        if (this.f22171f == 0) {
            return (i10 == -1) != this.f22175j;
        }
        return ((i10 == -1) == this.f22175j) == isLayoutRTL();
    }

    public final int scrollBy(int i10, v0 v0Var, C0 c0) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        t(i10, c0);
        N n = this.f22173h;
        int f6 = f(v0Var, n, c0);
        if (n.f22042b >= f6) {
            i10 = i10 < 0 ? -f6 : f6;
        }
        this.f22169d.o(-i10);
        this.f22179p = this.f22175j;
        n.f22042b = 0;
        u(v0Var, n);
        return i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollHorizontallyBy(int i10, v0 v0Var, C0 c0) {
        return scrollBy(i10, v0Var, c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void scrollToPosition(int i10) {
        SavedState savedState = this.f22181r;
        if (savedState != null && savedState.f22190a != i10) {
            savedState.f22193d = null;
            savedState.f22192c = 0;
            savedState.f22190a = -1;
            savedState.f22191b = -1;
        }
        this.f22177l = i10;
        this.m = LinearLayoutManager.INVALID_OFFSET;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollVerticallyBy(int i10, v0 v0Var, C0 c0) {
        return scrollBy(i10, v0Var, c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void setMeasuredDimension(Rect rect, int i10, int i11) {
        int chooseSize;
        int chooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f22171f == 1) {
            chooseSize2 = AbstractC1381o0.chooseSize(i11, rect.height() + paddingBottom, getMinimumHeight());
            chooseSize = AbstractC1381o0.chooseSize(i10, (this.f22172g * this.f22167b) + paddingRight, getMinimumWidth());
        } else {
            chooseSize = AbstractC1381o0.chooseSize(i10, rect.width() + paddingRight, getMinimumWidth());
            chooseSize2 = AbstractC1381o0.chooseSize(i11, (this.f22172g * this.f22167b) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void smoothScrollToPosition(RecyclerView recyclerView, C0 c0, int i10) {
        T t9 = new T(recyclerView.getContext());
        t9.setTargetPosition(i10);
        startSmoothScroll(t9);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean supportsPredictiveItemAnimations() {
        return this.f22181r == null;
    }

    public final void t(int i10, C0 c0) {
        int k10;
        int i11;
        if (i10 > 0) {
            k10 = l();
            i11 = 1;
        } else {
            k10 = k();
            i11 = -1;
        }
        N n = this.f22173h;
        n.f22041a = true;
        z(k10, c0);
        y(i11);
        n.f22043c = k10 + n.f22044d;
        n.f22042b = Math.abs(i10);
    }

    public final void u(v0 v0Var, N n) {
        if (!n.f22041a || n.f22049i) {
            return;
        }
        if (n.f22042b == 0) {
            if (n.f22045e == -1) {
                v(n.f22047g, v0Var);
                return;
            } else {
                w(n.f22046f, v0Var);
                return;
            }
        }
        int i10 = 1;
        if (n.f22045e == -1) {
            int i11 = n.f22046f;
            int h6 = this.f22168c[0].h(i11);
            while (i10 < this.f22167b) {
                int h10 = this.f22168c[i10].h(i11);
                if (h10 > h6) {
                    h6 = h10;
                }
                i10++;
            }
            int i12 = i11 - h6;
            v(i12 < 0 ? n.f22047g : n.f22047g - Math.min(i12, n.f22042b), v0Var);
            return;
        }
        int i13 = n.f22047g;
        int f6 = this.f22168c[0].f(i13);
        while (i10 < this.f22167b) {
            int f10 = this.f22168c[i10].f(i13);
            if (f10 < f6) {
                f6 = f10;
            }
            i10++;
        }
        int i14 = f6 - n.f22047g;
        w(i14 < 0 ? n.f22046f : Math.min(i14, n.f22042b) + n.f22046f, v0Var);
    }

    public final void v(int i10, v0 v0Var) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f22169d.e(childAt) < i10 || this.f22169d.n(childAt) < i10) {
                return;
            }
            K0 k02 = (K0) childAt.getLayoutParams();
            k02.getClass();
            if (k02.f22010e.f22055a.size() == 1) {
                return;
            }
            O0 o02 = k02.f22010e;
            ArrayList arrayList = o02.f22055a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            K0 k03 = (K0) view.getLayoutParams();
            k03.f22010e = null;
            if (k03.f22294a.isRemoved() || k03.f22294a.isUpdated()) {
                o02.f22058d -= o02.f22060f.f22169d.c(view);
            }
            if (size == 1) {
                o02.f22056b = LinearLayoutManager.INVALID_OFFSET;
            }
            o02.f22057c = LinearLayoutManager.INVALID_OFFSET;
            removeAndRecycleView(childAt, v0Var);
        }
    }

    public final void w(int i10, v0 v0Var) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f22169d.b(childAt) > i10 || this.f22169d.m(childAt) > i10) {
                return;
            }
            K0 k02 = (K0) childAt.getLayoutParams();
            k02.getClass();
            if (k02.f22010e.f22055a.size() == 1) {
                return;
            }
            O0 o02 = k02.f22010e;
            ArrayList arrayList = o02.f22055a;
            View view = (View) arrayList.remove(0);
            K0 k03 = (K0) view.getLayoutParams();
            k03.f22010e = null;
            if (arrayList.size() == 0) {
                o02.f22057c = LinearLayoutManager.INVALID_OFFSET;
            }
            if (k03.f22294a.isRemoved() || k03.f22294a.isUpdated()) {
                o02.f22058d -= o02.f22060f.f22169d.c(view);
            }
            o02.f22056b = LinearLayoutManager.INVALID_OFFSET;
            removeAndRecycleView(childAt, v0Var);
        }
    }

    public final void x() {
        if (this.f22171f == 1 || !isLayoutRTL()) {
            this.f22175j = this.f22174i;
        } else {
            this.f22175j = !this.f22174i;
        }
    }

    public final void y(int i10) {
        N n = this.f22173h;
        n.f22045e = i10;
        n.f22044d = this.f22175j != (i10 == -1) ? -1 : 1;
    }

    public final void z(int i10, C0 c0) {
        int i11;
        int i12;
        int i13;
        N n = this.f22173h;
        boolean z5 = false;
        n.f22042b = 0;
        n.f22043c = i10;
        if (!isSmoothScrolling() || (i13 = c0.f21946a) == -1) {
            i11 = 0;
            i12 = 0;
        } else {
            if (this.f22175j == (i13 < i10)) {
                i11 = this.f22169d.l();
                i12 = 0;
            } else {
                i12 = this.f22169d.l();
                i11 = 0;
            }
        }
        if (getClipToPadding()) {
            n.f22046f = this.f22169d.k() - i12;
            n.f22047g = this.f22169d.g() + i11;
        } else {
            n.f22047g = this.f22169d.f() + i11;
            n.f22046f = -i12;
        }
        n.f22048h = false;
        n.f22041a = true;
        if (this.f22169d.i() == 0 && this.f22169d.f() == 0) {
            z5 = true;
        }
        n.f22049i = z5;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new K0((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new K0(layoutParams);
    }
}
