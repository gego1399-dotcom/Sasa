package T0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import java.util.HashMap;

/* renamed from: T0.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0898d0 extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f15371a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f15372b;

    public C0898d0(Context context) {
        super(context);
        setClipChildren(false);
        this.f15371a = new HashMap();
        this.f15372b = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<t1.h, LayoutNode> getHolderToLayoutNode() {
        return this.f15371a;
    }

    public final HashMap<LayoutNode, t1.h> getLayoutNodeToHolder() {
        return this.f15372b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        for (t1.h hVar : this.f15371a.keySet()) {
            hVar.layout(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (!(View.MeasureSpec.getMode(i10) == 1073741824)) {
            P0.a.a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i11) == 1073741824)) {
            P0.a.a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        for (t1.h hVar : this.f15371a.keySet()) {
            int i13 = hVar.u;
            if (i13 != Integer.MIN_VALUE && (i12 = hVar.f55052v) != Integer.MIN_VALUE) {
                hVar.measure(i13, i12);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutNode layoutNode = (LayoutNode) this.f15371a.get(childAt);
            if (childAt.isLayoutRequested() && layoutNode != null) {
                LayoutNode.a0(layoutNode, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
