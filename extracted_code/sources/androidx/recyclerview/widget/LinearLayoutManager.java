package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* loaded from: classes3.dex */
public class LinearLayoutManager extends AbstractC1381o0 implements L, A0 {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final O mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final P mLayoutChunkResult;
    private Q mLayoutState;
    int mOrientation;
    Y mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new S();

        /* renamed from: a, reason: collision with root package name */
        public int f22011a;

        /* renamed from: b, reason: collision with root package name */
        public int f22012b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f22013c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f22011a);
            parcel.writeInt(this.f22012b);
            parcel.writeInt(this.f22013c ? 1 : 0);
        }
    }

    public LinearLayoutManager() {
        this(1, false);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(C0 c0, int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(c0);
        if (this.mLayoutState.f22075f == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void collectAdjacentPrefetchPositions(int i10, int i11, C0 c0, InterfaceC1377m0 interfaceC1377m0) {
        if (this.mOrientation != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        ensureLayoutState();
        o(i10 > 0 ? 1 : -1, Math.abs(i10), true, c0);
        collectPrefetchPositionsForLayoutState(c0, this.mLayoutState, interfaceC1377m0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void collectInitialPrefetchPositions(int i10, InterfaceC1377m0 interfaceC1377m0) {
        boolean z5;
        int i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || (i11 = savedState.f22011a) < 0) {
            n();
            z5 = this.mShouldReverseLayout;
            i11 = this.mPendingScrollPosition;
            if (i11 == -1) {
                i11 = z5 ? i10 - 1 : 0;
            }
        } else {
            z5 = savedState.f22013c;
        }
        int i12 = z5 ? -1 : 1;
        for (int i13 = 0; i13 < this.mInitialPrefetchItemCount && i11 >= 0 && i11 < i10; i13++) {
            ((C) interfaceC1377m0).a(i11, 0);
            i11 += i12;
        }
    }

    public void collectPrefetchPositionsForLayoutState(C0 c0, Q q5, InterfaceC1377m0 interfaceC1377m0) {
        int i10 = q5.f22073d;
        if (i10 < 0 || i10 >= c0.b()) {
            return;
        }
        ((C) interfaceC1377m0).a(i10, Math.max(0, q5.f22076g));
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeHorizontalScrollExtent(C0 c0) {
        return d(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeHorizontalScrollOffset(C0 c0) {
        return e(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeHorizontalScrollRange(C0 c0) {
        return f(c0);
    }

    @Override // androidx.recyclerview.widget.A0
    public PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = (i10 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i11, BitmapDescriptorFactory.HUE_RED) : new PointF(BitmapDescriptorFactory.HUE_RED, i11);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeVerticalScrollExtent(C0 c0) {
        return d(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeVerticalScrollOffset(C0 c0) {
        return e(c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int computeVerticalScrollRange(C0 c0) {
        return f(c0);
    }

    public int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.mOrientation == 0) {
                return -1;
            }
            return INVALID_OFFSET;
        }
        if (i10 == 33) {
            if (this.mOrientation == 1) {
                return -1;
            }
            return INVALID_OFFSET;
        }
        if (i10 == 66) {
            if (this.mOrientation == 0) {
                return 1;
            }
            return INVALID_OFFSET;
        }
        if (i10 == 130 && this.mOrientation == 1) {
            return 1;
        }
        return INVALID_OFFSET;
    }

    public Q createLayoutState() {
        Q q5 = new Q();
        q5.f22070a = true;
        q5.f22077h = 0;
        q5.f22078i = 0;
        q5.f22080k = null;
        return q5;
    }

    public final int d(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC1356c.b(c0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int e(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC1356c.c(c0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public final int f(C0 c0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC1356c.d(c0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public int fill(v0 v0Var, Q q5, C0 c0, boolean z5) {
        int i10;
        int i11 = q5.f22072c;
        int i12 = q5.f22076g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                q5.f22076g = i12 + i11;
            }
            l(v0Var, q5);
        }
        int i13 = q5.f22072c + q5.f22077h;
        P p10 = this.mLayoutChunkResult;
        while (true) {
            if ((!q5.f22081l && i13 <= 0) || (i10 = q5.f22073d) < 0 || i10 >= c0.b()) {
                break;
            }
            p10.f22061a = 0;
            p10.f22062b = false;
            p10.f22063c = false;
            p10.f22064d = false;
            layoutChunk(v0Var, c0, q5, p10);
            if (!p10.f22062b) {
                int i14 = q5.f22071b;
                int i15 = p10.f22061a;
                q5.f22071b = (q5.f22075f * i15) + i14;
                if (!p10.f22063c || q5.f22080k != null || !c0.f21952g) {
                    q5.f22072c -= i15;
                    i13 -= i15;
                }
                int i16 = q5.f22076g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    q5.f22076g = i17;
                    int i18 = q5.f22072c;
                    if (i18 < 0) {
                        q5.f22076g = i17 + i18;
                    }
                    l(v0Var, q5);
                }
                if (z5 && p10.f22064d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - q5.f22072c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z5, boolean z6) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z5, z6) : findOneVisibleChild(getChildCount() - 1, -1, z5, z6);
    }

    public View findFirstVisibleChildClosestToStart(boolean z5, boolean z6) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z5, z6) : findOneVisibleChild(0, getChildCount(), z5, z6);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i10, int i11) {
        int i12;
        int i13;
        ensureLayoutState();
        if (i11 <= i10 && i11 >= i10) {
            return getChildAt(i10);
        }
        if (this.mOrientationHelper.e(getChildAt(i10)) < this.mOrientationHelper.k()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i10, i11, i12, i13) : this.mVerticalBoundCheck.a(i10, i11, i12, i13);
    }

    public View findOneVisibleChild(int i10, int i11, boolean z5, boolean z6) {
        ensureLayoutState();
        int i12 = z5 ? 24579 : 320;
        int i13 = z6 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i10, i11, i12, i13) : this.mVerticalBoundCheck.a(i10, i11, i12, i13);
    }

    public View findReferenceChild(v0 v0Var, C0 c0, boolean z5, boolean z6) {
        int i10;
        int i11;
        int i12;
        ensureLayoutState();
        int childCount = getChildCount();
        if (z6) {
            i11 = getChildCount() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = childCount;
            i11 = 0;
            i12 = 1;
        }
        int b7 = c0.b();
        int k10 = this.mOrientationHelper.k();
        int g8 = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i11 != i10) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            int e10 = this.mOrientationHelper.e(childAt);
            int b8 = this.mOrientationHelper.b(childAt);
            if (position >= 0 && position < b7) {
                if (!((C1383p0) childAt.getLayoutParams()).f22294a.isRemoved()) {
                    boolean z10 = b8 <= k10 && e10 < k10;
                    boolean z11 = e10 >= g8 && b8 > g8;
                    if (!z10 && !z11) {
                        return childAt;
                    }
                    if (z5) {
                        if (!z11) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    } else {
                        if (!z10) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i11 += i12;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i10 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i10) {
                return childAt;
            }
        }
        return super.findViewByPosition(i10);
    }

    public final int g(int i10, v0 v0Var, C0 c0, boolean z5) {
        int g8;
        int g9 = this.mOrientationHelper.g() - i10;
        if (g9 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(-g9, v0Var, c0);
        int i12 = i10 + i11;
        if (!z5 || (g8 = this.mOrientationHelper.g() - i12) <= 0) {
            return i11;
        }
        this.mOrientationHelper.o(g8);
        return g8 + i11;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public C1383p0 generateDefaultLayoutParams() {
        return new C1383p0(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(C0 c0) {
        if (c0.f21946a != -1) {
            return this.mOrientationHelper.l();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public final int h(int i10, v0 v0Var, C0 c0, boolean z5) {
        int k10;
        int k11 = i10 - this.mOrientationHelper.k();
        if (k11 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(k11, v0Var, c0);
        int i12 = i10 + i11;
        if (!z5 || (k10 = i12 - this.mOrientationHelper.k()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.o(-k10);
        return i11 - k10;
    }

    public final View i() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public final View j() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public final void k() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            getPosition(childAt);
            this.mOrientationHelper.e(childAt);
        }
    }

    public final void l(v0 v0Var, Q q5) {
        if (!q5.f22070a || q5.f22081l) {
            return;
        }
        int i10 = q5.f22076g;
        int i11 = q5.f22078i;
        if (q5.f22075f == -1) {
            int childCount = getChildCount();
            if (i10 < 0) {
                return;
            }
            int f6 = (this.mOrientationHelper.f() - i10) + i11;
            if (this.mShouldReverseLayout) {
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (this.mOrientationHelper.e(childAt) < f6 || this.mOrientationHelper.n(childAt) < f6) {
                        m(v0Var, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = childCount - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View childAt2 = getChildAt(i14);
                if (this.mOrientationHelper.e(childAt2) < f6 || this.mOrientationHelper.n(childAt2) < f6) {
                    m(v0Var, i13, i14);
                    return;
                }
            }
            return;
        }
        if (i10 < 0) {
            return;
        }
        int i15 = i10 - i11;
        int childCount2 = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i16 = 0; i16 < childCount2; i16++) {
                View childAt3 = getChildAt(i16);
                if (this.mOrientationHelper.b(childAt3) > i15 || this.mOrientationHelper.m(childAt3) > i15) {
                    m(v0Var, 0, i16);
                    return;
                }
            }
            return;
        }
        int i17 = childCount2 - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            View childAt4 = getChildAt(i18);
            if (this.mOrientationHelper.b(childAt4) > i15 || this.mOrientationHelper.m(childAt4) > i15) {
                m(v0Var, i17, i18);
                return;
            }
        }
    }

    public void layoutChunk(v0 v0Var, C0 c0, Q q5, P p10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int paddingLeft;
        int d7;
        int i14;
        int i15;
        View b7 = q5.b(v0Var);
        if (b7 == null) {
            p10.f22062b = true;
            return;
        }
        C1383p0 c1383p0 = (C1383p0) b7.getLayoutParams();
        if (q5.f22080k == null) {
            if (this.mShouldReverseLayout == (q5.f22075f == -1)) {
                addView(b7);
            } else {
                addView(b7, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (q5.f22075f == -1)) {
                addDisappearingView(b7);
            } else {
                addDisappearingView(b7, 0);
            }
        }
        measureChildWithMargins(b7, 0, 0);
        p10.f22061a = this.mOrientationHelper.c(b7);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                d7 = getWidth() - getPaddingRight();
                paddingLeft = d7 - this.mOrientationHelper.d(b7);
            } else {
                paddingLeft = getPaddingLeft();
                d7 = this.mOrientationHelper.d(b7) + paddingLeft;
            }
            if (q5.f22075f == -1) {
                i15 = q5.f22071b;
                i14 = i15 - p10.f22061a;
            } else {
                i14 = q5.f22071b;
                i15 = p10.f22061a + i14;
            }
            int i16 = paddingLeft;
            i13 = i14;
            i12 = i16;
            i11 = i15;
            i10 = d7;
        } else {
            int paddingTop = getPaddingTop();
            int d8 = this.mOrientationHelper.d(b7) + paddingTop;
            if (q5.f22075f == -1) {
                int i17 = q5.f22071b;
                i12 = i17 - p10.f22061a;
                i10 = i17;
                i11 = d8;
            } else {
                int i18 = q5.f22071b;
                i10 = p10.f22061a + i18;
                i11 = d8;
                i12 = i18;
            }
            i13 = paddingTop;
        }
        layoutDecoratedWithMargins(b7, i12, i13, i10, i11);
        if (c1383p0.f22294a.isRemoved() || c1383p0.f22294a.isUpdated()) {
            p10.f22063c = true;
        }
        p10.f22064d = b7.hasFocusable();
    }

    public final void m(v0 v0Var, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                removeAndRecycleViewAt(i10, v0Var);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                removeAndRecycleViewAt(i12, v0Var);
            }
        }
    }

    public final void n() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public final void o(int i10, int i11, boolean z5, C0 c0) {
        int k10;
        this.mLayoutState.f22081l = resolveIsInfinite();
        this.mLayoutState.f22075f = i10;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c0, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z6 = i10 == 1;
        Q q5 = this.mLayoutState;
        int i12 = z6 ? max2 : max;
        q5.f22077h = i12;
        if (!z6) {
            max = max2;
        }
        q5.f22078i = max;
        if (z6) {
            q5.f22077h = this.mOrientationHelper.h() + i12;
            View i13 = i();
            Q q10 = this.mLayoutState;
            q10.f22074e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(i13);
            Q q11 = this.mLayoutState;
            q10.f22073d = position + q11.f22074e;
            q11.f22071b = this.mOrientationHelper.b(i13);
            k10 = this.mOrientationHelper.b(i13) - this.mOrientationHelper.g();
        } else {
            View j10 = j();
            Q q12 = this.mLayoutState;
            q12.f22077h = this.mOrientationHelper.k() + q12.f22077h;
            Q q13 = this.mLayoutState;
            q13.f22074e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(j10);
            Q q14 = this.mLayoutState;
            q13.f22073d = position2 + q14.f22074e;
            q14.f22071b = this.mOrientationHelper.e(j10);
            k10 = (-this.mOrientationHelper.e(j10)) + this.mOrientationHelper.k();
        }
        Q q15 = this.mLayoutState;
        q15.f22072c = i11;
        if (z5) {
            q15.f22072c = i11 - k10;
        }
        q15.f22076g = k10;
    }

    public void onAnchorReady(v0 v0Var, C0 c0, O o3, int i10) {
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void onDetachedFromWindow(RecyclerView recyclerView, v0 v0Var) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(v0Var);
            v0Var.f22323a.clear();
            v0Var.f();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public View onFocusSearchFailed(View view, int i10, v0 v0Var, C0 c0) {
        int convertFocusDirectionToLayoutDirection;
        n();
        if (getChildCount() != 0 && (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) != Integer.MIN_VALUE) {
            ensureLayoutState();
            o(convertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.l() * MAX_SCROLL_FACTOR), false, c0);
            Q q5 = this.mLayoutState;
            q5.f22076g = INVALID_OFFSET;
            q5.f22070a = false;
            fill(v0Var, q5, c0, true);
            View findOnePartiallyOrCompletelyInvisibleChild = convertFocusDirectionToLayoutDirection == -1 ? this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
            View j10 = convertFocusDirectionToLayoutDirection == -1 ? j() : i();
            if (!j10.hasFocusable()) {
                return findOnePartiallyOrCompletelyInvisibleChild;
            }
            if (findOnePartiallyOrCompletelyInvisibleChild != null) {
                return j10;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void onLayoutChildren(v0 v0Var, C0 c0) {
        View findReferenceChild;
        int i10;
        int e10;
        int i11;
        int i12;
        int i13;
        int i14;
        int g8;
        int i15;
        View findViewByPosition;
        int e11;
        int i16;
        int i17;
        int i18 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && c0.b() == 0) {
            removeAndRecycleAllViews(v0Var);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && (i17 = savedState.f22011a) >= 0) {
            this.mPendingScrollPosition = i17;
        }
        ensureLayoutState();
        this.mLayoutState.f22070a = false;
        n();
        View focusedChild = getFocusedChild();
        O o3 = this.mAnchorInfo;
        if (!o3.f22054e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            o3.d();
            O o10 = this.mAnchorInfo;
            o10.f22053d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (!c0.f21952g && (i10 = this.mPendingScrollPosition) != -1) {
                if (i10 < 0 || i10 >= c0.b()) {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = INVALID_OFFSET;
                } else {
                    int i19 = this.mPendingScrollPosition;
                    o10.f22051b = i19;
                    SavedState savedState2 = this.mPendingSavedState;
                    if (savedState2 != null && savedState2.f22011a >= 0) {
                        boolean z5 = savedState2.f22013c;
                        o10.f22053d = z5;
                        if (z5) {
                            o10.f22052c = this.mOrientationHelper.g() - this.mPendingSavedState.f22012b;
                        } else {
                            o10.f22052c = this.mOrientationHelper.k() + this.mPendingSavedState.f22012b;
                        }
                    } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                        View findViewByPosition2 = findViewByPosition(i19);
                        if (findViewByPosition2 == null) {
                            if (getChildCount() > 0) {
                                o10.f22053d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                            }
                            o10.a();
                        } else if (this.mOrientationHelper.c(findViewByPosition2) > this.mOrientationHelper.l()) {
                            o10.a();
                        } else if (this.mOrientationHelper.e(findViewByPosition2) - this.mOrientationHelper.k() < 0) {
                            o10.f22052c = this.mOrientationHelper.k();
                            o10.f22053d = false;
                        } else if (this.mOrientationHelper.g() - this.mOrientationHelper.b(findViewByPosition2) < 0) {
                            o10.f22052c = this.mOrientationHelper.g();
                            o10.f22053d = true;
                        } else {
                            if (o10.f22053d) {
                                int b7 = this.mOrientationHelper.b(findViewByPosition2);
                                Y y6 = this.mOrientationHelper;
                                e10 = (Integer.MIN_VALUE == y6.f22203b ? 0 : y6.l() - y6.f22203b) + b7;
                            } else {
                                e10 = this.mOrientationHelper.e(findViewByPosition2);
                            }
                            o10.f22052c = e10;
                        }
                    } else {
                        boolean z6 = this.mShouldReverseLayout;
                        o10.f22053d = z6;
                        if (z6) {
                            o10.f22052c = this.mOrientationHelper.g() - this.mPendingScrollPositionOffset;
                        } else {
                            o10.f22052c = this.mOrientationHelper.k() + this.mPendingScrollPositionOffset;
                        }
                    }
                    this.mAnchorInfo.f22054e = true;
                }
            }
            if (getChildCount() != 0) {
                View focusedChild2 = getFocusedChild();
                if (focusedChild2 != null) {
                    C1383p0 c1383p0 = (C1383p0) focusedChild2.getLayoutParams();
                    if (!c1383p0.f22294a.isRemoved() && c1383p0.f22294a.getLayoutPosition() >= 0 && c1383p0.f22294a.getLayoutPosition() < c0.b()) {
                        o10.c(focusedChild2, getPosition(focusedChild2));
                        this.mAnchorInfo.f22054e = true;
                    }
                }
                boolean z10 = this.mLastStackFromEnd;
                boolean z11 = this.mStackFromEnd;
                if (z10 == z11 && (findReferenceChild = findReferenceChild(v0Var, c0, o10.f22053d, z11)) != null) {
                    o10.b(findReferenceChild, getPosition(findReferenceChild));
                    if (!c0.f21952g && supportsPredictiveItemAnimations()) {
                        int e12 = this.mOrientationHelper.e(findReferenceChild);
                        int b8 = this.mOrientationHelper.b(findReferenceChild);
                        int k10 = this.mOrientationHelper.k();
                        int g9 = this.mOrientationHelper.g();
                        boolean z12 = b8 <= k10 && e12 < k10;
                        boolean z13 = e12 >= g9 && b8 > g9;
                        if (z12 || z13) {
                            if (o10.f22053d) {
                                k10 = g9;
                            }
                            o10.f22052c = k10;
                        }
                    }
                    this.mAnchorInfo.f22054e = true;
                }
            }
            o10.a();
            o10.f22051b = this.mStackFromEnd ? c0.b() - 1 : 0;
            this.mAnchorInfo.f22054e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.e(focusedChild) >= this.mOrientationHelper.g() || this.mOrientationHelper.b(focusedChild) <= this.mOrientationHelper.k())) {
            this.mAnchorInfo.c(focusedChild, getPosition(focusedChild));
        }
        Q q5 = this.mLayoutState;
        q5.f22075f = q5.f22079j >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c0, iArr);
        int k11 = this.mOrientationHelper.k() + Math.max(0, this.mReusableIntPair[0]);
        int h6 = this.mOrientationHelper.h() + Math.max(0, this.mReusableIntPair[1]);
        if (c0.f21952g && (i15 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (findViewByPosition = findViewByPosition(i15)) != null) {
            if (this.mShouldReverseLayout) {
                i16 = this.mOrientationHelper.g() - this.mOrientationHelper.b(findViewByPosition);
                e11 = this.mPendingScrollPositionOffset;
            } else {
                e11 = this.mOrientationHelper.e(findViewByPosition) - this.mOrientationHelper.k();
                i16 = this.mPendingScrollPositionOffset;
            }
            int i20 = i16 - e11;
            if (i20 > 0) {
                k11 += i20;
            } else {
                h6 -= i20;
            }
        }
        O o11 = this.mAnchorInfo;
        if (!o11.f22053d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i18 = 1;
        }
        onAnchorReady(v0Var, c0, o11, i18);
        detachAndScrapAttachedViews(v0Var);
        this.mLayoutState.f22081l = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.f22078i = 0;
        O o12 = this.mAnchorInfo;
        if (o12.f22053d) {
            q(o12.f22051b, o12.f22052c);
            Q q10 = this.mLayoutState;
            q10.f22077h = k11;
            fill(v0Var, q10, c0, false);
            Q q11 = this.mLayoutState;
            i12 = q11.f22071b;
            int i21 = q11.f22073d;
            int i22 = q11.f22072c;
            if (i22 > 0) {
                h6 += i22;
            }
            O o13 = this.mAnchorInfo;
            p(o13.f22051b, o13.f22052c);
            Q q12 = this.mLayoutState;
            q12.f22077h = h6;
            q12.f22073d += q12.f22074e;
            fill(v0Var, q12, c0, false);
            Q q13 = this.mLayoutState;
            i11 = q13.f22071b;
            int i23 = q13.f22072c;
            if (i23 > 0) {
                q(i21, i12);
                Q q14 = this.mLayoutState;
                q14.f22077h = i23;
                fill(v0Var, q14, c0, false);
                i12 = this.mLayoutState.f22071b;
            }
        } else {
            p(o12.f22051b, o12.f22052c);
            Q q15 = this.mLayoutState;
            q15.f22077h = h6;
            fill(v0Var, q15, c0, false);
            Q q16 = this.mLayoutState;
            i11 = q16.f22071b;
            int i24 = q16.f22073d;
            int i25 = q16.f22072c;
            if (i25 > 0) {
                k11 += i25;
            }
            O o14 = this.mAnchorInfo;
            q(o14.f22051b, o14.f22052c);
            Q q17 = this.mLayoutState;
            q17.f22077h = k11;
            q17.f22073d += q17.f22074e;
            fill(v0Var, q17, c0, false);
            Q q18 = this.mLayoutState;
            int i26 = q18.f22071b;
            int i27 = q18.f22072c;
            if (i27 > 0) {
                p(i24, i11);
                Q q19 = this.mLayoutState;
                q19.f22077h = i27;
                fill(v0Var, q19, c0, false);
                i11 = this.mLayoutState.f22071b;
            }
            i12 = i26;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int g10 = g(i11, v0Var, c0, true);
                i13 = i12 + g10;
                i14 = i11 + g10;
                g8 = h(i13, v0Var, c0, false);
            } else {
                int h10 = h(i12, v0Var, c0, true);
                i13 = i12 + h10;
                i14 = i11 + h10;
                g8 = g(i14, v0Var, c0, false);
            }
            i12 = i13 + g8;
            i11 = i14 + g8;
        }
        if (c0.f21956k && getChildCount() != 0 && !c0.f21952g && supportsPredictiveItemAnimations()) {
            List list = v0Var.f22326d;
            int size = list.size();
            int position = getPosition(getChildAt(0));
            int i28 = 0;
            int i29 = 0;
            for (int i30 = 0; i30 < size; i30++) {
                G0 g02 = (G0) list.get(i30);
                if (!g02.isRemoved()) {
                    if ((g02.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        i28 += this.mOrientationHelper.c(g02.itemView);
                    } else {
                        i29 += this.mOrientationHelper.c(g02.itemView);
                    }
                }
            }
            this.mLayoutState.f22080k = list;
            if (i28 > 0) {
                q(getPosition(j()), i12);
                Q q20 = this.mLayoutState;
                q20.f22077h = i28;
                q20.f22072c = 0;
                q20.a(null);
                fill(v0Var, this.mLayoutState, c0, false);
            }
            if (i29 > 0) {
                p(getPosition(i()), i11);
                Q q21 = this.mLayoutState;
                q21.f22077h = i29;
                q21.f22072c = 0;
                q21.a(null);
                fill(v0Var, this.mLayoutState, c0, false);
            }
            this.mLayoutState.f22080k = null;
        }
        if (c0.f21952g) {
            this.mAnchorInfo.d();
        } else {
            Y y10 = this.mOrientationHelper;
            y10.f22203b = y10.l();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void onLayoutCompleted(C0 c0) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = INVALID_OFFSET;
        this.mAnchorInfo.d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.f22011a = -1;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f22011a = savedState.f22011a;
            savedState2.f22012b = savedState.f22012b;
            savedState2.f22013c = savedState.f22013c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (getChildCount() <= 0) {
            savedState3.f22011a = -1;
            return savedState3;
        }
        ensureLayoutState();
        boolean z5 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState3.f22013c = z5;
        if (z5) {
            View i10 = i();
            savedState3.f22012b = this.mOrientationHelper.g() - this.mOrientationHelper.b(i10);
            savedState3.f22011a = getPosition(i10);
            return savedState3;
        }
        View j10 = j();
        savedState3.f22011a = getPosition(j10);
        savedState3.f22012b = this.mOrientationHelper.e(j10) - this.mOrientationHelper.k();
        return savedState3;
    }

    public final void p(int i10, int i11) {
        this.mLayoutState.f22072c = this.mOrientationHelper.g() - i11;
        Q q5 = this.mLayoutState;
        q5.f22074e = this.mShouldReverseLayout ? -1 : 1;
        q5.f22073d = i10;
        q5.f22075f = 1;
        q5.f22071b = i11;
        q5.f22076g = INVALID_OFFSET;
    }

    @Override // androidx.recyclerview.widget.L
    public void prepareForDrop(View view, View view2, int i10, int i11) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        n();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c2 = position < position2 ? (char) 1 : (char) 65535;
        if (this.mShouldReverseLayout) {
            if (c2 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.g() - (this.mOrientationHelper.c(view) + this.mOrientationHelper.e(view2)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.g() - this.mOrientationHelper.b(view2));
                return;
            }
        }
        if (c2 == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.e(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.b(view2) - this.mOrientationHelper.c(view));
        }
    }

    public final void q(int i10, int i11) {
        this.mLayoutState.f22072c = i11 - this.mOrientationHelper.k();
        Q q5 = this.mLayoutState;
        q5.f22073d = i10;
        q5.f22074e = this.mShouldReverseLayout ? 1 : -1;
        q5.f22075f = -1;
        q5.f22071b = i11;
        q5.f22076g = INVALID_OFFSET;
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.i() == 0 && this.mOrientationHelper.f() == 0;
    }

    public int scrollBy(int i10, v0 v0Var, C0 c0) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f22070a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int abs = Math.abs(i10);
        o(i11, abs, true, c0);
        Q q5 = this.mLayoutState;
        int fill = fill(v0Var, q5, c0, false) + q5.f22076g;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i10 = i11 * fill;
        }
        this.mOrientationHelper.o(-i10);
        this.mLayoutState.f22079j = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int scrollHorizontallyBy(int i10, v0 v0Var, C0 c0) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i10, v0Var, c0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = INVALID_OFFSET;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.f22011a = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.f22011a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public int scrollVerticallyBy(int i10, v0 v0Var, C0 c0) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i10, v0Var, c0);
    }

    public void setInitialPrefetchItemCount(int i10) {
        this.mInitialPrefetchItemCount = i10;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(j0.f.f(i10, "invalid orientation:"));
        }
        assertNotInLayoutOrScroll(null);
        if (i10 != this.mOrientation || this.mOrientationHelper == null) {
            Y a2 = Y.a(this, i10);
            this.mOrientationHelper = a2;
            this.mAnchorInfo.f22050a = a2;
            this.mOrientation = i10;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z5) {
        this.mRecycleChildrenOnDetach = z5;
    }

    public void setReverseLayout(boolean z5) {
        assertNotInLayoutOrScroll(null);
        if (z5 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z5;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z5) {
        this.mSmoothScrollbarEnabled = z5;
    }

    public void setStackFromEnd(boolean z5) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z5) {
            return;
        }
        this.mStackFromEnd = z5;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public void smoothScrollToPosition(RecyclerView recyclerView, C0 c0, int i10) {
        T t9 = new T(recyclerView.getContext());
        t9.setTargetPosition(i10);
        startSmoothScroll(t9);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        getChildCount();
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int e10 = this.mOrientationHelper.e(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i10 = 1; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                int position2 = getPosition(childAt);
                int e11 = this.mOrientationHelper.e(childAt);
                if (position2 < position) {
                    k();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    sb2.append(e11 < e10);
                    throw new RuntimeException(sb2.toString());
                }
                if (e11 > e10) {
                    k();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i11 = 1; i11 < getChildCount(); i11++) {
            View childAt2 = getChildAt(i11);
            int position3 = getPosition(childAt2);
            int e12 = this.mOrientationHelper.e(childAt2);
            if (position3 < position) {
                k();
                StringBuilder sb3 = new StringBuilder("detected invalid position. loc invalid? ");
                sb3.append(e12 < e10);
                throw new RuntimeException(sb3.toString());
            }
            if (e12 < e10) {
                k();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public LinearLayoutManager(int i10, boolean z5) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = INVALID_OFFSET;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new O();
        this.mLayoutChunkResult = new P();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i10);
        setReverseLayout(z5);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = INVALID_OFFSET;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new O();
        this.mLayoutChunkResult = new P();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        C1379n0 properties = AbstractC1381o0.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f22274a);
        setReverseLayout(properties.f22276c);
        setStackFromEnd(properties.f22277d);
    }
}
