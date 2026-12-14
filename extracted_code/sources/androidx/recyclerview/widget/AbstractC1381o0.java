package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import g4.AbstractC3353a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: androidx.recyclerview.widget.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1381o0 {
    boolean mAutoMeasure;
    C1368i mChildHelper;
    private int mHeight;
    private int mHeightMode;
    R0 mHorizontalBoundCheck;
    private final Q0 mHorizontalBoundCheckCallback;
    boolean mIsAttachedToWindow;
    private boolean mItemPrefetchEnabled;
    private boolean mMeasurementCacheEnabled;
    int mPrefetchMaxCountObserved;
    boolean mPrefetchMaxObservedInInitialPrefetch;
    RecyclerView mRecyclerView;
    boolean mRequestedSimpleAnimations;
    B0 mSmoothScroller;
    R0 mVerticalBoundCheck;
    private final Q0 mVerticalBoundCheckCallback;
    private int mWidth;
    private int mWidthMode;

    public AbstractC1381o0() {
        C1375l0 c1375l0 = new C1375l0(this, 0);
        this.mHorizontalBoundCheckCallback = c1375l0;
        C1375l0 c1375l02 = new C1375l0(this, 1);
        this.mVerticalBoundCheckCallback = c1375l02;
        this.mHorizontalBoundCheck = new R0(c1375l0);
        this.mVerticalBoundCheck = new R0(c1375l02);
        this.mRequestedSimpleAnimations = false;
        this.mIsAttachedToWindow = false;
        this.mAutoMeasure = false;
        this.mMeasurementCacheEnabled = true;
        this.mItemPrefetchEnabled = true;
    }

    public static boolean b(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
        }
        return true;
    }

    public static int chooseSize(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i11, i12) : size : Math.min(size, Math.max(i11, i12));
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        if (r3 >= 0) goto L5;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
        /*
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L10
            if (r3 < 0) goto Le
        Lc:
            r2 = r0
            goto L1e
        Le:
            r3 = r2
            goto L1e
        L10:
            if (r3 < 0) goto L13
            goto Lc
        L13:
            r4 = -1
            if (r3 != r4) goto L18
            r3 = r1
            goto Lc
        L18:
            r4 = -2
            if (r3 != r4) goto Le
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1
        L1e:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1381o0.getChildMeasureSpec(int, int, int, boolean):int");
    }

    public static C1379n0 getProperties(Context context, AttributeSet attributeSet, int i10, int i11) {
        C1379n0 c1379n0 = new C1379n0();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3353a.f45206a, i10, i11);
        c1379n0.f22274a = obtainStyledAttributes.getInt(0, 1);
        c1379n0.f22275b = obtainStyledAttributes.getInt(10, 1);
        c1379n0.f22276c = obtainStyledAttributes.getBoolean(9, false);
        c1379n0.f22277d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return c1379n0;
    }

    public final void a(View view, int i10, boolean z5) {
        G0 K5 = RecyclerView.K(view);
        if (z5 || K5.isRemoved()) {
            y.U u = (y.U) this.mRecyclerView.f22136g.f22039a;
            S0 s02 = (S0) u.get(K5);
            if (s02 == null) {
                s02 = S0.a();
                u.put(K5, s02);
            }
            s02.f22164a |= 1;
        } else {
            this.mRecyclerView.f22136g.i(K5);
        }
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        if (K5.wasReturnedFromScrap() || K5.isScrap()) {
            if (K5.isScrap()) {
                K5.unScrap();
            } else {
                K5.clearReturnedFromScrapFlag();
            }
            this.mChildHelper.b(view, i10, view.getLayoutParams(), false);
        } else if (view.getParent() == this.mRecyclerView) {
            int j10 = this.mChildHelper.j(view);
            if (i10 == -1) {
                i10 = this.mChildHelper.e();
            }
            if (j10 == -1) {
                StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb2.append(this.mRecyclerView.indexOfChild(view));
                throw new IllegalStateException(Re.j.o(this.mRecyclerView, sb2));
            }
            if (j10 != i10) {
                this.mRecyclerView.n.moveView(j10, i10);
            }
        } else {
            this.mChildHelper.a(view, i10, false);
            c1383p0.f22296c = true;
            B0 b0 = this.mSmoothScroller;
            if (b0 != null && b0.isRunning()) {
                this.mSmoothScroller.onChildAttachedToWindow(view);
            }
        }
        if (c1383p0.f22297d) {
            K5.itemView.invalidate();
            c1383p0.f22297d = false;
        }
    }

    public void addDisappearingView(View view) {
        addDisappearingView(view, -1);
    }

    public void addView(View view) {
        addView(view, -1);
    }

    public void assertInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.N()) {
            return;
        }
        if (str != null) {
            throw new IllegalStateException(Re.j.o(recyclerView, j0.f.m(str)));
        }
        throw new IllegalStateException(Re.j.o(recyclerView, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public void attachView(View view, int i10, C1383p0 c1383p0) {
        G0 K5 = RecyclerView.K(view);
        if (K5.isRemoved()) {
            y.U u = (y.U) this.mRecyclerView.f22136g.f22039a;
            S0 s02 = (S0) u.get(K5);
            if (s02 == null) {
                s02 = S0.a();
                u.put(K5, s02);
            }
            s02.f22164a |= 1;
        } else {
            this.mRecyclerView.f22136g.i(K5);
        }
        this.mChildHelper.b(view, i10, c1383p0, K5.isRemoved());
    }

    public final void c(v0 v0Var, int i10, View view) {
        G0 K5 = RecyclerView.K(view);
        if (K5.shouldIgnore()) {
            return;
        }
        if (K5.isInvalid() && !K5.isRemoved() && !this.mRecyclerView.m.hasStableIds()) {
            removeViewAt(i10);
            v0Var.i(K5);
        } else {
            detachViewAt(i10);
            v0Var.j(view);
            this.mRecyclerView.f22136g.i(K5);
        }
    }

    public void calculateItemDecorationsForChild(View view, Rect rect) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public boolean checkLayoutParams(C1383p0 c1383p0) {
        return c1383p0 != null;
    }

    public void collectAdjacentPrefetchPositions(int i10, int i11, C0 c0, InterfaceC1377m0 interfaceC1377m0) {
    }

    public void collectInitialPrefetchPositions(int i10, InterfaceC1377m0 interfaceC1377m0) {
    }

    public abstract int computeHorizontalScrollExtent(C0 c0);

    public abstract int computeHorizontalScrollOffset(C0 c0);

    public abstract int computeHorizontalScrollRange(C0 c0);

    public abstract int computeVerticalScrollExtent(C0 c0);

    public abstract int computeVerticalScrollOffset(C0 c0);

    public abstract int computeVerticalScrollRange(C0 c0);

    public void detachAndScrapAttachedViews(v0 v0Var) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            c(v0Var, childCount, getChildAt(childCount));
        }
    }

    public void detachAndScrapView(View view, v0 v0Var) {
        c(v0Var, this.mChildHelper.j(view), view);
    }

    public void detachAndScrapViewAt(int i10, v0 v0Var) {
        c(v0Var, i10, getChildAt(i10));
    }

    public void detachView(View view) {
        int j10 = this.mChildHelper.j(view);
        if (j10 >= 0) {
            this.mChildHelper.c(j10);
        }
    }

    public void detachViewAt(int i10) {
        getChildAt(i10);
        this.mChildHelper.c(i10);
    }

    public void dispatchAttachedToWindow(RecyclerView recyclerView) {
        this.mIsAttachedToWindow = true;
        onAttachedToWindow(recyclerView);
    }

    public void dispatchDetachedFromWindow(RecyclerView recyclerView, v0 v0Var) {
        this.mIsAttachedToWindow = false;
        onDetachedFromWindow(recyclerView, v0Var);
    }

    public void endAnimation(View view) {
        AbstractC1371j0 abstractC1371j0 = this.mRecyclerView.f22103M;
        if (abstractC1371j0 != null) {
            abstractC1371j0.d(RecyclerView.K(view));
        }
    }

    public View findContainingItemView(View view) {
        View C9;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (C9 = recyclerView.C(view)) == null || this.mChildHelper.f22240c.contains(C9)) {
            return null;
        }
        return C9;
    }

    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            G0 K5 = RecyclerView.K(childAt);
            if (K5 != null && K5.getLayoutPosition() == i10 && !K5.shouldIgnore() && (this.mRecyclerView.f22120W0.f21952g || !K5.isRemoved())) {
                return childAt;
            }
        }
        return null;
    }

    public abstract C1383p0 generateDefaultLayoutParams();

    public C1383p0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1383p0 ? new C1383p0((C1383p0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1383p0((ViewGroup.MarginLayoutParams) layoutParams) : new C1383p0(layoutParams);
    }

    public int getBaseline() {
        return -1;
    }

    public int getBottomDecorationHeight(View view) {
        return ((C1383p0) view.getLayoutParams()).f22295b.bottom;
    }

    public View getChildAt(int i10) {
        C1368i c1368i = this.mChildHelper;
        if (c1368i != null) {
            return c1368i.d(i10);
        }
        return null;
    }

    public int getChildCount() {
        C1368i c1368i = this.mChildHelper;
        if (c1368i != null) {
            return c1368i.e();
        }
        return 0;
    }

    public boolean getClipToPadding() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.f22138h;
    }

    public int getColumnCountForAccessibility(v0 v0Var, C0 c0) {
        return -1;
    }

    public int getDecoratedBottom(View view) {
        return getBottomDecorationHeight(view) + view.getBottom();
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        int[] iArr = RecyclerView.p1;
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        Rect rect2 = c1383p0.f22295b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c1383p0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c1383p0).bottomMargin);
    }

    public int getDecoratedLeft(View view) {
        return view.getLeft() - getLeftDecorationWidth(view);
    }

    public int getDecoratedMeasuredHeight(View view) {
        Rect rect = ((C1383p0) view.getLayoutParams()).f22295b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int getDecoratedMeasuredWidth(View view) {
        Rect rect = ((C1383p0) view.getLayoutParams()).f22295b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int getDecoratedRight(View view) {
        return getRightDecorationWidth(view) + view.getRight();
    }

    public int getDecoratedTop(View view) {
        return view.getTop() - getTopDecorationHeight(view);
    }

    public View getFocusedChild() {
        View focusedChild;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.f22240c.contains(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getHeightMode() {
        return this.mHeightMode;
    }

    public int getItemCount() {
        RecyclerView recyclerView = this.mRecyclerView;
        AbstractC1361e0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public int getItemViewType(View view) {
        return RecyclerView.K(view).getItemViewType();
    }

    public int getLayoutDirection() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = R1.W.f13115a;
        return recyclerView.getLayoutDirection();
    }

    public int getLeftDecorationWidth(View view) {
        return ((C1383p0) view.getLayoutParams()).f22295b.left;
    }

    public int getMinimumHeight() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = R1.W.f13115a;
        return recyclerView.getMinimumHeight();
    }

    public int getMinimumWidth() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = R1.W.f13115a;
        return recyclerView.getMinimumWidth();
    }

    public int getPaddingBottom() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int getPaddingEnd() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        return recyclerView.getPaddingEnd();
    }

    public int getPaddingLeft() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int getPaddingRight() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int getPaddingStart() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        return recyclerView.getPaddingStart();
    }

    public int getPaddingTop() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int getPosition(View view) {
        return ((C1383p0) view.getLayoutParams()).f22294a.getLayoutPosition();
    }

    public int getRightDecorationWidth(View view) {
        return ((C1383p0) view.getLayoutParams()).f22295b.right;
    }

    public int getRowCountForAccessibility(v0 v0Var, C0 c0) {
        return -1;
    }

    public int getSelectionModeForAccessibility(v0 v0Var, C0 c0) {
        return 0;
    }

    public int getTopDecorationHeight(View view) {
        return ((C1383p0) view.getLayoutParams()).f22295b.top;
    }

    public void getTransformedBoundingBox(View view, boolean z5, Rect rect) {
        Matrix matrix;
        if (z5) {
            Rect rect2 = ((C1383p0) view.getLayoutParams()).f22295b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.mRecyclerView.f22146l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getWidthMode() {
        return this.mWidthMode;
    }

    public boolean hasFlexibleChildInBothOrientations() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i10).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasFocus() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.hasFocus();
    }

    public void ignoreView(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.mRecyclerView;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            throw new IllegalArgumentException(Re.j.o(this.mRecyclerView, new StringBuilder("View should be fully attached to be ignored")));
        }
        G0 K5 = RecyclerView.K(view);
        K5.addFlags(128);
        this.mRecyclerView.f22136g.j(K5);
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttachedToWindow;
    }

    public abstract boolean isAutoMeasureEnabled();

    public boolean isFocused() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.isFocused();
    }

    public final boolean isItemPrefetchEnabled() {
        return this.mItemPrefetchEnabled;
    }

    public boolean isLayoutHierarchical(v0 v0Var, C0 c0) {
        return false;
    }

    public boolean isMeasurementCacheEnabled() {
        return this.mMeasurementCacheEnabled;
    }

    public boolean isSmoothScrolling() {
        B0 b0 = this.mSmoothScroller;
        return b0 != null && b0.isRunning();
    }

    public boolean isViewPartiallyVisible(View view, boolean z5, boolean z6) {
        boolean z10 = this.mHorizontalBoundCheck.b(view) && this.mVerticalBoundCheck.b(view);
        return z5 ? z10 : !z10;
    }

    public void layoutDecorated(View view, int i10, int i11, int i12, int i13) {
        Rect rect = ((C1383p0) view.getLayoutParams()).f22295b;
        view.layout(i10 + rect.left, i11 + rect.top, i12 - rect.right, i13 - rect.bottom);
    }

    public void layoutDecoratedWithMargins(View view, int i10, int i11, int i12, int i13) {
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        Rect rect = c1383p0.f22295b;
        view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) c1383p0).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c1383p0).bottomMargin);
    }

    public void measureChild(View view, int i10, int i11) {
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        Rect L10 = this.mRecyclerView.L(view);
        int i12 = L10.left + L10.right + i10;
        int i13 = L10.top + L10.bottom + i11;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + i12, ((ViewGroup.MarginLayoutParams) c1383p0).width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + i13, ((ViewGroup.MarginLayoutParams) c1383p0).height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1383p0)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void measureChildWithMargins(View view, int i10, int i11) {
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        Rect L10 = this.mRecyclerView.L(view);
        int i12 = L10.left + L10.right + i10;
        int i13 = L10.top + L10.bottom + i11;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin + ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin + i12, ((ViewGroup.MarginLayoutParams) c1383p0).width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1383p0).topMargin + ((ViewGroup.MarginLayoutParams) c1383p0).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) c1383p0).height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1383p0)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void moveView(int i10, int i11) {
        View childAt = getChildAt(i10);
        if (childAt != null) {
            detachViewAt(i10);
            attachView(childAt, i11);
        } else {
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.mRecyclerView.toString());
        }
    }

    public void offsetChildrenHorizontal(int i10) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            int e10 = recyclerView.f22134f.e();
            for (int i11 = 0; i11 < e10; i11++) {
                recyclerView.f22134f.d(i11).offsetLeftAndRight(i10);
            }
        }
    }

    public void offsetChildrenVertical(int i10) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            int e10 = recyclerView.f22134f.e();
            for (int i11 = 0; i11 < e10; i11++) {
                recyclerView.f22134f.d(i11).offsetTopAndBottom(i10);
            }
        }
    }

    public void onAdapterChanged(AbstractC1361e0 abstractC1361e0, AbstractC1361e0 abstractC1361e02) {
    }

    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
        return false;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
    }

    @Deprecated
    public void onDetachedFromWindow(RecyclerView recyclerView) {
    }

    public abstract void onDetachedFromWindow(RecyclerView recyclerView, v0 v0Var);

    public abstract View onFocusSearchFailed(View view, int i10, v0 v0Var, C0 c0);

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityEvent(recyclerView.f22128c, recyclerView.f22120W0, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(S1.f fVar) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfo(recyclerView.f22128c, recyclerView.f22120W0, fVar);
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, S1.f fVar) {
        G0 K5 = RecyclerView.K(view);
        if (K5 == null || K5.isRemoved()) {
            return;
        }
        C1368i c1368i = this.mChildHelper;
        if (c1368i.f22240c.contains(K5.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfoForItem(recyclerView.f22128c, recyclerView.f22120W0, view, fVar);
    }

    public View onInterceptFocusSearch(View view, int i10) {
        return null;
    }

    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
    }

    public void onItemsChanged(RecyclerView recyclerView) {
    }

    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11) {
    }

    public abstract void onLayoutChildren(v0 v0Var, C0 c0);

    public abstract void onLayoutCompleted(C0 c0);

    public void onMeasure(v0 v0Var, C0 c0, int i10, int i11) {
        this.mRecyclerView.o(i10, i11);
    }

    @Deprecated
    public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        return isSmoothScrolling() || recyclerView.N();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public Parcelable onSaveInstanceState() {
        return null;
    }

    public void onScrollStateChanged(int i10) {
    }

    public void onSmoothScrollerStopped(B0 b0) {
        if (this.mSmoothScroller == b0) {
            this.mSmoothScroller = null;
        }
    }

    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityAction(recyclerView.f22128c, recyclerView.f22120W0, i10, bundle);
    }

    public boolean performAccessibilityActionForItem(v0 v0Var, C0 c0, View view, int i10, Bundle bundle) {
        return false;
    }

    public void postOnAnimation(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            WeakHashMap weakHashMap = R1.W.f13115a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    public void removeAllViews() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            C1368i c1368i = this.mChildHelper;
            int f6 = c1368i.f(childCount);
            C1357c0 c1357c0 = c1368i.f22238a;
            View childAt = c1357c0.f22220a.getChildAt(f6);
            if (childAt != null) {
                if (c1368i.f22239b.N(f6)) {
                    c1368i.k(childAt);
                }
                c1357c0.h(f6);
            }
        }
    }

    public void removeAndRecycleAllViews(v0 v0Var) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!RecyclerView.K(getChildAt(childCount)).shouldIgnore()) {
                removeAndRecycleViewAt(childCount, v0Var);
            }
        }
    }

    public void removeAndRecycleScrapInt(v0 v0Var) {
        ArrayList arrayList = v0Var.f22323a;
        int size = arrayList.size();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            View view = ((G0) arrayList.get(i10)).itemView;
            G0 K5 = RecyclerView.K(view);
            if (!K5.shouldIgnore()) {
                K5.setIsRecyclable(false);
                if (K5.isTmpDetached()) {
                    this.mRecyclerView.removeDetachedView(view, false);
                }
                AbstractC1371j0 abstractC1371j0 = this.mRecyclerView.f22103M;
                if (abstractC1371j0 != null) {
                    abstractC1371j0.d(K5);
                }
                K5.setIsRecyclable(true);
                G0 K9 = RecyclerView.K(view);
                K9.mScrapContainer = null;
                K9.mInChangeScrap = false;
                K9.clearReturnedFromScrapFlag();
                v0Var.i(K9);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = v0Var.f22324b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.mRecyclerView.invalidate();
        }
    }

    public void removeAndRecycleView(View view, v0 v0Var) {
        removeView(view);
        v0Var.h(view);
    }

    public void removeAndRecycleViewAt(int i10, v0 v0Var) {
        View childAt = getChildAt(i10);
        removeViewAt(i10);
        v0Var.h(childAt);
    }

    public boolean removeCallbacks(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.removeCallbacks(runnable);
        }
        return false;
    }

    public void removeDetachedView(View view) {
        this.mRecyclerView.removeDetachedView(view, false);
    }

    public void removeView(View view) {
        C1368i c1368i = this.mChildHelper;
        C1357c0 c1357c0 = c1368i.f22238a;
        int indexOfChild = c1357c0.f22220a.indexOfChild(view);
        if (indexOfChild < 0) {
            return;
        }
        if (c1368i.f22239b.N(indexOfChild)) {
            c1368i.k(view);
        }
        c1357c0.h(indexOfChild);
    }

    public void removeViewAt(int i10) {
        if (getChildAt(i10) != null) {
            C1368i c1368i = this.mChildHelper;
            int f6 = c1368i.f(i10);
            C1357c0 c1357c0 = c1368i.f22238a;
            View childAt = c1357c0.f22220a.getChildAt(f6);
            if (childAt == null) {
                return;
            }
            if (c1368i.f22239b.N(f6)) {
                c1368i.k(childAt);
            }
            c1357c0.h(f6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b3, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.getPaddingLeft()
            int r1 = r8.getPaddingTop()
            int r2 = r8.getWidth()
            int r3 = r8.getPaddingRight()
            int r2 = r2 - r3
            int r3 = r8.getHeight()
            int r4 = r8.getPaddingBottom()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.getLayoutDirection()
            r7 = 1
            if (r3 != r7) goto L60
            if (r2 == 0) goto L5b
            goto L68
        L5b:
            int r2 = java.lang.Math.max(r6, r10)
            goto L68
        L60:
            if (r6 == 0) goto L63
            goto L67
        L63:
            int r6 = java.lang.Math.min(r4, r2)
        L67:
            r2 = r6
        L68:
            if (r1 == 0) goto L6b
            goto L6f
        L6b:
            int r1 = java.lang.Math.min(r5, r11)
        L6f:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lb6
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L80
            goto Lbb
        L80:
            int r1 = r8.getPaddingLeft()
            int r2 = r8.getPaddingTop()
            int r3 = r8.getWidth()
            int r4 = r8.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r8.getHeight()
            int r5 = r8.getPaddingBottom()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.mRecyclerView
            android.graphics.Rect r5 = r5.f22142j
            r8.getDecoratedBoundsWithMargins(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto Lbb
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto Lbb
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto Lbb
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto Lb6
            goto Lbb
        Lb6:
            if (r11 != 0) goto Lbc
            if (r10 == 0) goto Lbb
            goto Lbc
        Lbb:
            return r0
        Lbc:
            if (r12 == 0) goto Lc2
            r9.scrollBy(r11, r10)
            return r7
        Lc2:
            r9.h0(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1381o0.requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public void requestLayout() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public void requestSimpleAnimationsInNextLayout() {
        this.mRequestedSimpleAnimations = true;
    }

    public abstract int scrollHorizontallyBy(int i10, v0 v0Var, C0 c0);

    public abstract void scrollToPosition(int i10);

    public abstract int scrollVerticallyBy(int i10, v0 v0Var, C0 c0);

    @Deprecated
    public void setAutoMeasureEnabled(boolean z5) {
        this.mAutoMeasure = z5;
    }

    public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
        setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final void setItemPrefetchEnabled(boolean z5) {
        if (z5 != this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = z5;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.f22128c.m();
            }
        }
    }

    public void setMeasureSpecs(int i10, int i11) {
        this.mWidth = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        this.mWidthMode = mode;
        if (mode == 0 && !RecyclerView.f22085r1) {
            this.mWidth = 0;
        }
        this.mHeight = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        this.mHeightMode = mode2;
        if (mode2 != 0 || RecyclerView.f22085r1) {
            return;
        }
        this.mHeight = 0;
    }

    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        setMeasuredDimension(chooseSize(i10, getPaddingRight() + getPaddingLeft() + rect.width(), getMinimumWidth()), chooseSize(i11, getPaddingBottom() + getPaddingTop() + rect.height(), getMinimumHeight()));
    }

    public void setMeasuredDimensionFromChildren(int i10, int i11) {
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mRecyclerView.o(i10, i11);
            return;
        }
        int i12 = LinearLayoutManager.INVALID_OFFSET;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        int i15 = Integer.MAX_VALUE;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            Rect rect = this.mRecyclerView.f22142j;
            getDecoratedBoundsWithMargins(childAt, rect);
            int i17 = rect.left;
            if (i17 < i15) {
                i15 = i17;
            }
            int i18 = rect.right;
            if (i18 > i12) {
                i12 = i18;
            }
            int i19 = rect.top;
            if (i19 < i13) {
                i13 = i19;
            }
            int i20 = rect.bottom;
            if (i20 > i14) {
                i14 = i20;
            }
        }
        this.mRecyclerView.f22142j.set(i15, i13, i12, i14);
        setMeasuredDimension(this.mRecyclerView.f22142j, i10, i11);
    }

    public void setMeasurementCacheEnabled(boolean z5) {
        this.mMeasurementCacheEnabled = z5;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.mRecyclerView = null;
            this.mChildHelper = null;
            this.mWidth = 0;
            this.mHeight = 0;
        } else {
            this.mRecyclerView = recyclerView;
            this.mChildHelper = recyclerView.f22134f;
            this.mWidth = recyclerView.getWidth();
            this.mHeight = recyclerView.getHeight();
        }
        this.mWidthMode = 1073741824;
        this.mHeightMode = 1073741824;
    }

    public boolean shouldMeasureChild(View view, int i10, int i11, C1383p0 c1383p0) {
        return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && b(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c1383p0).width) && b(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c1383p0).height)) ? false : true;
    }

    public boolean shouldMeasureTwice() {
        return false;
    }

    public boolean shouldReMeasureChild(View view, int i10, int i11, C1383p0 c1383p0) {
        return (this.mMeasurementCacheEnabled && b(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) c1383p0).width) && b(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) c1383p0).height)) ? false : true;
    }

    public abstract void smoothScrollToPosition(RecyclerView recyclerView, C0 c0, int i10);

    public void startSmoothScroll(B0 b0) {
        B0 b02 = this.mSmoothScroller;
        if (b02 != null && b0 != b02 && b02.isRunning()) {
            this.mSmoothScroller.stop();
        }
        this.mSmoothScroller = b0;
        b0.start(this.mRecyclerView, this);
    }

    public void stopIgnoringView(View view) {
        G0 K5 = RecyclerView.K(view);
        K5.stopIgnoring();
        K5.resetInternal();
        K5.addFlags(4);
    }

    public void stopSmoothScroller() {
        B0 b0 = this.mSmoothScroller;
        if (b0 != null) {
            b0.stop();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public void addDisappearingView(View view, int i10) {
        a(view, i10, true);
    }

    public void addView(View view, int i10) {
        a(view, i10, false);
    }

    public void onInitializeAccessibilityEvent(v0 v0Var, C0 c0, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z5 = true;
        if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
            z5 = false;
        }
        accessibilityEvent.setScrollable(z5);
        AbstractC1361e0 abstractC1361e0 = this.mRecyclerView.m;
        if (abstractC1361e0 != null) {
            accessibilityEvent.setItemCount(abstractC1361e0.getItemCount());
        }
    }

    public void onInitializeAccessibilityNodeInfo(v0 v0Var, C0 c0, S1.f fVar) {
        if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
            fVar.a(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            fVar.n(true);
        }
        if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
            fVar.a(4096);
            fVar.n(true);
        }
        fVar.f14924a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(getRowCountForAccessibility(v0Var, c0), getColumnCountForAccessibility(v0Var, c0), isLayoutHierarchical(v0Var, c0), getSelectionModeForAccessibility(v0Var, c0)));
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        onItemsUpdated(recyclerView, i10, i11);
    }

    public boolean onRequestChildFocus(RecyclerView recyclerView, C0 c0, View view, View view2) {
        return onRequestChildFocus(recyclerView, view, view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean performAccessibilityAction(androidx.recyclerview.widget.v0 r3, androidx.recyclerview.widget.C0 r4, int r5, android.os.Bundle r6) {
        /*
            r2 = this;
            androidx.recyclerview.widget.RecyclerView r3 = r2.mRecyclerView
            r4 = 0
            if (r3 != 0) goto L7
            goto L93
        L7:
            int r3 = r2.getHeight()
            int r6 = r2.getWidth()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            androidx.recyclerview.widget.RecyclerView r1 = r2.mRecyclerView
            android.graphics.Matrix r1 = r1.getMatrix()
            boolean r1 = r1.isIdentity()
            if (r1 == 0) goto L30
            androidx.recyclerview.widget.RecyclerView r1 = r2.mRecyclerView
            boolean r1 = r1.getGlobalVisibleRect(r0)
            if (r1 == 0) goto L30
            int r3 = r0.height()
            int r6 = r0.width()
        L30:
            r0 = 4096(0x1000, float:5.74E-42)
            r1 = 1
            if (r5 == r0) goto L68
            r0 = 8192(0x2000, float:1.14794E-41)
            if (r5 == r0) goto L3c
            r3 = r4
            r5 = r3
            goto L8f
        L3c:
            androidx.recyclerview.widget.RecyclerView r5 = r2.mRecyclerView
            r0 = -1
            boolean r5 = r5.canScrollVertically(r0)
            if (r5 == 0) goto L51
            int r5 = r2.getPaddingTop()
            int r3 = r3 - r5
            int r5 = r2.getPaddingBottom()
            int r3 = r3 - r5
            int r3 = -r3
            goto L52
        L51:
            r3 = r4
        L52:
            androidx.recyclerview.widget.RecyclerView r5 = r2.mRecyclerView
            boolean r5 = r5.canScrollHorizontally(r0)
            if (r5 == 0) goto L66
            int r5 = r2.getPaddingLeft()
            int r6 = r6 - r5
            int r5 = r2.getPaddingRight()
            int r6 = r6 - r5
            int r5 = -r6
            goto L8f
        L66:
            r5 = r4
            goto L8f
        L68:
            androidx.recyclerview.widget.RecyclerView r5 = r2.mRecyclerView
            boolean r5 = r5.canScrollVertically(r1)
            if (r5 == 0) goto L7b
            int r5 = r2.getPaddingTop()
            int r3 = r3 - r5
            int r5 = r2.getPaddingBottom()
            int r3 = r3 - r5
            goto L7c
        L7b:
            r3 = r4
        L7c:
            androidx.recyclerview.widget.RecyclerView r5 = r2.mRecyclerView
            boolean r5 = r5.canScrollHorizontally(r1)
            if (r5 == 0) goto L66
            int r5 = r2.getPaddingLeft()
            int r6 = r6 - r5
            int r5 = r2.getPaddingRight()
            int r5 = r6 - r5
        L8f:
            if (r3 != 0) goto L94
            if (r5 != 0) goto L94
        L93:
            return r4
        L94:
            androidx.recyclerview.widget.RecyclerView r4 = r2.mRecyclerView
            r4.h0(r5, r3, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1381o0.performAccessibilityAction(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0, int, android.os.Bundle):boolean");
    }

    public boolean performAccessibilityActionForItem(View view, int i10, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityActionForItem(recyclerView.f22128c, recyclerView.f22120W0, view, i10, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r5 == 1073741824) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L1d
            if (r7 < 0) goto L12
        L10:
            r5 = r3
            goto L30
        L12:
            if (r7 != r1) goto L1a
            if (r5 == r2) goto L22
            if (r5 == 0) goto L1a
            if (r5 == r3) goto L22
        L1a:
            r5 = r6
            r7 = r5
            goto L30
        L1d:
            if (r7 < 0) goto L20
            goto L10
        L20:
            if (r7 != r1) goto L24
        L22:
            r7 = r4
            goto L30
        L24:
            if (r7 != r0) goto L1a
            if (r5 == r2) goto L2e
            if (r5 != r3) goto L2b
            goto L2e
        L2b:
            r7 = r4
            r5 = r6
            goto L30
        L2e:
            r7 = r4
            r5 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1381o0.getChildMeasureSpec(int, int, int, int, boolean):int");
    }

    public C1383p0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C1383p0(context, attributeSet);
    }

    public void onInitializeAccessibilityNodeInfoForItem(v0 v0Var, C0 c0, View view, S1.f fVar) {
    }

    public void setMeasuredDimension(int i10, int i11) {
        this.mRecyclerView.setMeasuredDimension(i10, i11);
    }

    public void attachView(View view, int i10) {
        attachView(view, i10, (C1383p0) view.getLayoutParams());
    }

    public void attachView(View view) {
        attachView(view, -1);
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z5) {
        return requestChildRectangleOnScreen(recyclerView, view, rect, z5, false);
    }
}
