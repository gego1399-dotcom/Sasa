package com.google.android.material.carousel;

import A.i0;
import Gc.a;
import Gc.b;
import Gc.c;
import Gc.d;
import Gc.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.A0;
import androidx.recyclerview.widget.AbstractC1381o0;
import androidx.recyclerview.widget.C0;
import androidx.recyclerview.widget.C1383p0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import j0.f;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public class CarouselLayoutManager extends AbstractC1381o0 implements A0 {

    /* renamed from: b, reason: collision with root package name */
    public final i0 f31212b;

    /* renamed from: c, reason: collision with root package name */
    public e f31213c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnLayoutChangeListener f31214d;

    public CarouselLayoutManager() {
        i0 i0Var = new i0();
        new c();
        this.f31214d = new a(0, this);
        this.f31212b = i0Var;
        requestLayout();
        setOrientation(0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean canScrollHorizontally() {
        return d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean canScrollVertically() {
        return !d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollExtent(C0 c0) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollOffset(C0 c0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeHorizontalScrollRange(C0 c0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.A0
    public final PointF computeScrollVectorForPosition(int i10) {
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollExtent(C0 c0) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollOffset(C0 c0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int computeVerticalScrollRange(C0 c0) {
        return 0;
    }

    public final boolean d() {
        return this.f31213c.f5727a == 0;
    }

    public final boolean e() {
        return d() && getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final C1383p0 generateDefaultLayoutParams() {
        return new C1383p0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        rect.centerY();
        if (d()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void measureChildWithMargins(View view, int i10, int i11) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        Context context = recyclerView.getContext();
        i0 i0Var = this.f31212b;
        float f6 = i0Var.f141a;
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            f6 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        i0Var.f141a = f6;
        float f10 = i0Var.f142b;
        if (f10 <= BitmapDescriptorFactory.HUE_RED) {
            f10 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        i0Var.f142b = f10;
        requestLayout();
        recyclerView.addOnLayoutChangeListener(this.f31214d);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onDetachedFromWindow(RecyclerView recyclerView, v0 v0Var) {
        onDetachedFromWindow(recyclerView);
        recyclerView.removeOnLayoutChangeListener(this.f31214d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0027, code lost:
    
        if (r6 != 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0031, code lost:
    
        if (e() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0035, code lost:
    
        if (r6 == 1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x003e, code lost:
    
        if (e() != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.AbstractC1381o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r4, int r5, androidx.recyclerview.widget.v0 r6, androidx.recyclerview.widget.C0 r7) {
        /*
            r3 = this;
            int r6 = r3.getChildCount()
            if (r6 != 0) goto L8
            goto L83
        L8:
            Gc.e r6 = r3.f31213c
            int r6 = r6.f5727a
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = -1
            r1 = 1
            if (r5 == r1) goto L33
            r2 = 2
            if (r5 == r2) goto L29
            r2 = 17
            if (r5 == r2) goto L38
            r2 = 33
            if (r5 == r2) goto L35
            r2 = 66
            if (r5 == r2) goto L2b
            r2 = 130(0x82, float:1.82E-43)
            if (r5 == r2) goto L27
        L25:
            r5 = r7
            goto L41
        L27:
            if (r6 != r1) goto L25
        L29:
            r5 = r1
            goto L41
        L2b:
            if (r6 != 0) goto L25
            boolean r5 = r3.e()
            if (r5 == 0) goto L29
        L33:
            r5 = r0
            goto L41
        L35:
            if (r6 != r1) goto L25
            goto L33
        L38:
            if (r6 != 0) goto L25
            boolean r5 = r3.e()
            if (r5 == 0) goto L33
            goto L29
        L41:
            if (r5 != r7) goto L44
            goto L83
        L44:
            r6 = 0
            if (r5 != r0) goto L78
            int r4 = r3.getPosition(r4)
            if (r4 != 0) goto L4e
            goto L83
        L4e:
            android.view.View r4 = r3.getChildAt(r6)
            int r4 = r3.getPosition(r4)
            int r4 = r4 - r1
            if (r4 < 0) goto L67
            int r5 = r3.getItemCount()
            if (r4 < r5) goto L60
            goto L67
        L60:
            Gc.e r4 = r3.f31213c
            r4.h()
            r4 = 0
            throw r4
        L67:
            boolean r4 = r3.e()
            if (r4 == 0) goto L73
            int r4 = r3.getChildCount()
            int r6 = r4 + (-1)
        L73:
            android.view.View r4 = r3.getChildAt(r6)
            return r4
        L78:
            int r4 = r3.getPosition(r4)
            int r5 = r3.getItemCount()
            int r5 = r5 - r1
            if (r4 != r5) goto L85
        L83:
            r4 = 0
            return r4
        L85:
            int r4 = r3.getChildCount()
            int r4 = r4 - r1
            android.view.View r4 = r3.getChildAt(r4)
            int r4 = r3.getPosition(r4)
            int r4 = r4 + r1
            if (r4 < 0) goto La3
            int r5 = r3.getItemCount()
            if (r4 < r5) goto L9c
            goto La3
        L9c:
            Gc.e r4 = r3.f31213c
            r4.h()
            r4 = 0
            throw r4
        La3:
            boolean r4 = r3.e()
            if (r4 == 0) goto Laa
            goto Lb0
        Laa:
            int r4 = r3.getChildCount()
            int r6 = r4 + (-1)
        Lb0:
            android.view.View r4 = r3.getChildAt(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.C0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutChildren(v0 v0Var, C0 c0) {
        if (c0.b() > 0) {
            if ((d() ? getWidth() : getHeight()) > BitmapDescriptorFactory.HUE_RED) {
                e();
                measureChildWithMargins(v0Var.k(0, Long.MAX_VALUE).itemView, 0, 0);
                throw null;
            }
        }
        removeAndRecycleAllViews(v0Var);
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void onLayoutCompleted(C0 c0) {
        if (getChildCount() == 0) {
            return;
        }
        getPosition(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollHorizontallyBy(int i10, v0 v0Var, C0 c0) {
        if (!d() || getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        measureChildWithMargins(v0Var.k(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void scrollToPosition(int i10) {
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final int scrollVerticallyBy(int i10, v0 v0Var, C0 c0) {
        if (!canScrollVertically() || getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        measureChildWithMargins(v0Var.k(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    public final void setOrientation(int i10) {
        d dVar;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(f.f(i10, "invalid orientation:"));
        }
        assertNotInLayoutOrScroll(null);
        e eVar = this.f31213c;
        if (eVar == null || i10 != eVar.f5727a) {
            if (i10 == 0) {
                dVar = new d(this, 1);
            } else {
                if (i10 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                dVar = new d(this, 0);
            }
            this.f31213c = dVar;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1381o0
    public final void smoothScrollToPosition(RecyclerView recyclerView, C0 c0, int i10) {
        b bVar = new b(this, recyclerView.getContext());
        bVar.setTargetPosition(i10);
        startSmoothScroll(bVar);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        new c();
        this.f31214d = new a(0, this);
        this.f31212b = new i0();
        requestLayout();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58498e);
            obtainStyledAttributes.getInt(0, 0);
            requestLayout();
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
