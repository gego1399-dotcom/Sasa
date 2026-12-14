package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;

/* loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: b, reason: collision with root package name */
    public boolean f21979b;

    /* renamed from: c, reason: collision with root package name */
    public int f21980c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f21981d;

    /* renamed from: e, reason: collision with root package name */
    public View[] f21982e;

    /* renamed from: f, reason: collision with root package name */
    public final SparseIntArray f21983f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseIntArray f21984g;

    /* renamed from: h, reason: collision with root package name */
    public final M0 f21985h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f21986i;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f21979b = false;
        this.f21980c = -1;
        this.f21983f = new SparseIntArray();
        this.f21984g = new SparseIntArray();
        this.f21985h = new M0(2);
        this.f21986i = new Rect();
        y(AbstractC1381o0.getProperties(context, attributeSet, i10, i11).f22275b);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean checkLayoutParams(C1383p0 c1383p0) {
        return c1383p0 instanceof F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(C0 c0, Q q5, InterfaceC1377m0 interfaceC1377m0) {
        int i10;
        int i11 = this.f21980c;
        for (int i12 = 0; i12 < this.f21980c && (i10 = q5.f22073d) >= 0 && i10 < c0.b() && i11 > 0; i12++) {
            ((C) interfaceC1377m0).a(q5.f22073d, Math.max(0, q5.f22076g));
            this.f21985h.getClass();
            i11--;
            q5.f22073d += q5.f22074e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(v0 v0Var, C0 c0, boolean z5, boolean z6) {
        int i10;
        int i11;
        int childCount = getChildCount();
        int i12 = 1;
        if (z6) {
            i11 = getChildCount() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = childCount;
            i11 = 0;
        }
        int b7 = c0.b();
        ensureLayoutState();
        int k10 = this.mOrientationHelper.k();
        int g8 = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        while (i11 != i10) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            if (position >= 0 && position < b7 && v(position, v0Var, c0) == 0) {
                if (((C1383p0) childAt.getLayoutParams()).f22294a.isRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.e(childAt) < g8 && this.mOrientationHelper.b(childAt) >= k10) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i11 += i12;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new F(-2, -1) : new F(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        F f6 = new F(context, attributeSet);
        f6.f21969e = -1;
        f6.f21970f = 0;
        return f6;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int getColumnCountForAccessibility(v0 v0Var, C0 c0) {
        if (this.mOrientation == 1) {
            return this.f21980c;
        }
        if (c0.b() < 1) {
            return 0;
        }
        return u(c0.b() - 1, v0Var, c0) + 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int getRowCountForAccessibility(v0 v0Var, C0 c0) {
        if (this.mOrientation == 0) {
            return this.f21980c;
        }
        if (c0.b() < 1) {
            return 0;
        }
        return u(c0.b() - 1, v0Var, c0) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        r21.f22062b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void layoutChunk(androidx.recyclerview.widget.v0 r18, androidx.recyclerview.widget.C0 r19, androidx.recyclerview.widget.Q r20, androidx.recyclerview.widget.P r21) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.layoutChunk(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0, androidx.recyclerview.widget.Q, androidx.recyclerview.widget.P):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(v0 v0Var, C0 c0, O o3, int i10) {
        super.onAnchorReady(v0Var, c0, o3, i10);
        z();
        if (c0.b() > 0 && !c0.f21952g) {
            boolean z5 = i10 == 1;
            int v10 = v(o3.f22051b, v0Var, c0);
            if (z5) {
                while (v10 > 0) {
                    int i11 = o3.f22051b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    o3.f22051b = i12;
                    v10 = v(i12, v0Var, c0);
                }
            } else {
                int b7 = c0.b() - 1;
                int i13 = o3.f22051b;
                while (i13 < b7) {
                    int i14 = i13 + 1;
                    int v11 = v(i14, v0Var, c0);
                    if (v11 <= v10) {
                        break;
                    }
                    i13 = i14;
                    v10 = v11;
                }
                o3.f22051b = i13;
            }
        }
        s();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f3, code lost:
    
        if (r13 == (r2 > r4)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.v0 r26, androidx.recyclerview.widget.C0 r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onInitializeAccessibilityNodeInfo(v0 v0Var, C0 c0, S1.f fVar) {
        super.onInitializeAccessibilityNodeInfo(v0Var, c0, fVar);
        fVar.i(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onInitializeAccessibilityNodeInfoForItem(v0 v0Var, C0 c0, View view, S1.f fVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof F)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, fVar);
            return;
        }
        F f6 = (F) layoutParams;
        int u = u(f6.f22294a.getLayoutPosition(), v0Var, c0);
        if (this.mOrientation == 0) {
            fVar.f14924a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(f6.f21969e, f6.f21970f, u, 1, false, false));
        } else {
            fVar.f14924a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(u, 1, f6.f21969e, f6.f21970f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        M0 m02 = this.f21985h;
        m02.e();
        ((SparseIntArray) m02.f22040b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsChanged(RecyclerView recyclerView) {
        M0 m02 = this.f21985h;
        m02.e();
        ((SparseIntArray) m02.f22040b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        M0 m02 = this.f21985h;
        m02.e();
        ((SparseIntArray) m02.f22040b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        M0 m02 = this.f21985h;
        m02.e();
        ((SparseIntArray) m02.f22040b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        M0 m02 = this.f21985h;
        m02.e();
        ((SparseIntArray) m02.f22040b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutChildren(v0 v0Var, C0 c0) {
        boolean z5 = c0.f21952g;
        SparseIntArray sparseIntArray = this.f21984g;
        SparseIntArray sparseIntArray2 = this.f21983f;
        if (z5) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                F f6 = (F) getChildAt(i10).getLayoutParams();
                int layoutPosition = f6.f22294a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, f6.f21970f);
                sparseIntArray.put(layoutPosition, f6.f21969e);
            }
        }
        super.onLayoutChildren(v0Var, c0);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutCompleted(C0 c0) {
        super.onLayoutCompleted(c0);
        this.f21979b = false;
    }

    public final void r(int i10) {
        int i11;
        int[] iArr = this.f21981d;
        int i12 = this.f21980c;
        if (iArr == null || iArr.length != i12 + 1 || iArr[iArr.length - 1] != i10) {
            iArr = new int[i12 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i10 / i12;
        int i15 = i10 % i12;
        int i16 = 0;
        for (int i17 = 1; i17 <= i12; i17++) {
            i13 += i15;
            if (i13 <= 0 || i12 - i13 >= i15) {
                i11 = i14;
            } else {
                i11 = i14 + 1;
                i13 -= i12;
            }
            i16 += i11;
            iArr[i17] = i16;
        }
        this.f21981d = iArr;
    }

    public final void s() {
        View[] viewArr = this.f21982e;
        if (viewArr == null || viewArr.length != this.f21980c) {
            this.f21982e = new View[this.f21980c];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollHorizontallyBy(int i10, v0 v0Var, C0 c0) {
        z();
        s();
        return super.scrollHorizontallyBy(i10, v0Var, c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollVerticallyBy(int i10, v0 v0Var, C0 c0) {
        z();
        s();
        return super.scrollVerticallyBy(i10, v0Var, c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void setMeasuredDimension(Rect rect, int i10, int i11) {
        int chooseSize;
        int chooseSize2;
        if (this.f21981d == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            chooseSize2 = AbstractC1381o0.chooseSize(i11, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.f21981d;
            chooseSize = AbstractC1381o0.chooseSize(i10, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            chooseSize = AbstractC1381o0.chooseSize(i10, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.f21981d;
            chooseSize2 = AbstractC1381o0.chooseSize(i11, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z5) {
        if (z5) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f21979b;
    }

    public final int t(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f21981d;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f21981d;
        int i12 = this.f21980c;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public final int u(int i10, v0 v0Var, C0 c0) {
        boolean z5 = c0.f21952g;
        M0 m02 = this.f21985h;
        if (!z5) {
            int i11 = this.f21980c;
            m02.getClass();
            return M0.d(i10, i11);
        }
        int b7 = v0Var.b(i10);
        if (b7 != -1) {
            int i12 = this.f21980c;
            m02.getClass();
            return M0.d(b7, i12);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    public final int v(int i10, v0 v0Var, C0 c0) {
        boolean z5 = c0.f21952g;
        M0 m02 = this.f21985h;
        if (!z5) {
            int i11 = this.f21980c;
            m02.getClass();
            return i10 % i11;
        }
        int i12 = this.f21984g.get(i10, -1);
        if (i12 != -1) {
            return i12;
        }
        int b7 = v0Var.b(i10);
        if (b7 != -1) {
            int i13 = this.f21980c;
            m02.getClass();
            return b7 % i13;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    public final int w(int i10, v0 v0Var, C0 c0) {
        boolean z5 = c0.f21952g;
        M0 m02 = this.f21985h;
        if (!z5) {
            m02.getClass();
            return 1;
        }
        int i11 = this.f21983f.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        if (v0Var.b(i10) != -1) {
            m02.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    public final void x(View view, int i10, boolean z5) {
        int i11;
        int i12;
        F f6 = (F) view.getLayoutParams();
        Rect rect = f6.f22295b;
        int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f6).topMargin + ((ViewGroup.MarginLayoutParams) f6).bottomMargin;
        int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) f6).leftMargin + ((ViewGroup.MarginLayoutParams) f6).rightMargin;
        int t9 = t(f6.f21969e, f6.f21970f);
        if (this.mOrientation == 1) {
            i12 = AbstractC1381o0.getChildMeasureSpec(t9, i10, i14, ((ViewGroup.MarginLayoutParams) f6).width, false);
            i11 = AbstractC1381o0.getChildMeasureSpec(this.mOrientationHelper.l(), getHeightMode(), i13, ((ViewGroup.MarginLayoutParams) f6).height, true);
        } else {
            int childMeasureSpec = AbstractC1381o0.getChildMeasureSpec(t9, i10, i13, ((ViewGroup.MarginLayoutParams) f6).height, false);
            int childMeasureSpec2 = AbstractC1381o0.getChildMeasureSpec(this.mOrientationHelper.l(), getWidthMode(), i14, ((ViewGroup.MarginLayoutParams) f6).width, true);
            i11 = childMeasureSpec;
            i12 = childMeasureSpec2;
        }
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        if (z5 ? shouldReMeasureChild(view, i12, i11, c1383p0) : shouldMeasureChild(view, i12, i11, c1383p0)) {
            view.measure(i12, i11);
        }
    }

    public final void y(int i10) {
        if (i10 == this.f21980c) {
            return;
        }
        this.f21979b = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(j0.f.f(i10, "Span count should be at least 1. Provided "));
        }
        this.f21980c = i10;
        this.f21985h.e();
        requestLayout();
    }

    public final void z() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        r(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            F f6 = new F((ViewGroup.MarginLayoutParams) layoutParams);
            f6.f21969e = -1;
            f6.f21970f = 0;
            return f6;
        }
        F f10 = new F(layoutParams);
        f10.f21969e = -1;
        f10.f21970f = 0;
        return f10;
    }

    public GridLayoutManager(int i10) {
        this.f21979b = false;
        this.f21980c = -1;
        this.f21983f = new SparseIntArray();
        this.f21984g = new SparseIntArray();
        this.f21985h = new M0(2);
        this.f21986i = new Rect();
        y(i10);
    }

    public GridLayoutManager(int i10, int i11) {
        super(1, false);
        this.f21979b = false;
        this.f21980c = -1;
        this.f21983f = new SparseIntArray();
        this.f21984g = new SparseIntArray();
        this.f21985h = new M0(2);
        this.f21986i = new Rect();
        y(i10);
    }
}
