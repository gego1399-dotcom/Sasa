package androidx.recyclerview.widget;

import A.AbstractC0032a;
import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public abstract class J {
    private static final Interpolator sDragScrollInterpolator = new I(0);
    private static final Interpolator sDragViewScrollCapInterpolator = new I(1);
    private int mCachedMaxScrollSpeed = -1;

    public static int convertToRelativeDirection(int i10, int i11) {
        int i12;
        int i13 = i10 & 789516;
        if (i13 == 0) {
            return i10;
        }
        int i14 = i10 & (~i13);
        if (i11 == 0) {
            i12 = i13 << 2;
        } else {
            int i15 = i13 << 1;
            i14 |= (-789517) & i15;
            i12 = (i15 & 789516) << 2;
        }
        return i14 | i12;
    }

    public static int makeFlag(int i10, int i11) {
        return i11 << (i10 * 8);
    }

    public static int makeMovementFlags(int i10, int i11) {
        return makeFlag(2, i10) | makeFlag(1, i11) | makeFlag(0, i11 | i10);
    }

    public boolean canDropOver(RecyclerView recyclerView, G0 g02, G0 g03) {
        return true;
    }

    public G0 chooseDropTarget(G0 g02, List<G0> list, int i10, int i11) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        int width = g02.itemView.getWidth() + i10;
        int height = g02.itemView.getHeight() + i11;
        int left2 = i10 - g02.itemView.getLeft();
        int top2 = i11 - g02.itemView.getTop();
        int size = list.size();
        G0 g03 = null;
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            G0 g04 = list.get(i13);
            if (left2 > 0 && (right = g04.itemView.getRight() - width) < 0 && g04.itemView.getRight() > g02.itemView.getRight() && (abs4 = Math.abs(right)) > i12) {
                g03 = g04;
                i12 = abs4;
            }
            if (left2 < 0 && (left = g04.itemView.getLeft() - i10) > 0 && g04.itemView.getLeft() < g02.itemView.getLeft() && (abs3 = Math.abs(left)) > i12) {
                g03 = g04;
                i12 = abs3;
            }
            if (top2 < 0 && (top = g04.itemView.getTop() - i11) > 0 && g04.itemView.getTop() < g02.itemView.getTop() && (abs2 = Math.abs(top)) > i12) {
                g03 = g04;
                i12 = abs2;
            }
            if (top2 > 0 && (bottom = g04.itemView.getBottom() - height) < 0 && g04.itemView.getBottom() > g02.itemView.getBottom() && (abs = Math.abs(bottom)) > i12) {
                g03 = g04;
                i12 = abs;
            }
        }
        return g03;
    }

    public void clearView(RecyclerView recyclerView, G0 g02) {
        View view = g02.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = R1.W.f13115a;
            view.setElevation(floatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    public int convertToAbsoluteDirection(int i10, int i11) {
        int i12;
        int i13 = i10 & 3158064;
        if (i13 == 0) {
            return i10;
        }
        int i14 = i10 & (~i13);
        if (i11 == 0) {
            i12 = i13 >> 2;
        } else {
            int i15 = i13 >> 1;
            i14 |= (-3158065) & i15;
            i12 = (i15 & 3158064) >> 2;
        }
        return i14 | i12;
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView, G0 g02) {
        int movementFlags = getMovementFlags(recyclerView, g02);
        WeakHashMap weakHashMap = R1.W.f13115a;
        return convertToAbsoluteDirection(movementFlags, recyclerView.getLayoutDirection());
    }

    public long getAnimationDuration(RecyclerView recyclerView, int i10, float f6, float f10) {
        AbstractC1371j0 itemAnimator = recyclerView.getItemAnimator();
        return itemAnimator == null ? i10 == 8 ? 200L : 250L : i10 == 8 ? itemAnimator.f22248e : itemAnimator.f22247d;
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public float getMoveThreshold(G0 g02) {
        return 0.5f;
    }

    public abstract int getMovementFlags(RecyclerView recyclerView, G0 g02);

    public float getSwipeEscapeVelocity(float f6) {
        return f6;
    }

    public float getSwipeThreshold(G0 g02) {
        return 0.5f;
    }

    public float getSwipeVelocityThreshold(float f6) {
        return f6;
    }

    public boolean hasDragFlag(RecyclerView recyclerView, G0 g02) {
        return (getAbsoluteMovementFlags(recyclerView, g02) & 16711680) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
        if (this.mCachedMaxScrollSpeed == -1) {
            this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (sDragScrollInterpolator.getInterpolation(j10 <= 2000 ? j10 / 2000.0f : 1.0f) * ((int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)) * ((int) Math.signum(i11)) * this.mCachedMaxScrollSpeed)));
        return interpolation == 0 ? i11 > 0 ? 1 : -1 : interpolation;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, G0 g02, float f6, float f10, int i10, boolean z5) {
        View view = g02.itemView;
        if (z5 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = R1.W.f13115a;
            Float valueOf = Float.valueOf(view.getElevation());
            int childCount = recyclerView.getChildCount();
            float f11 = BitmapDescriptorFactory.HUE_RED;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = R1.W.f13115a;
                    float elevation = childAt.getElevation();
                    if (elevation > f11) {
                        f11 = elevation;
                    }
                }
            }
            view.setElevation(f11 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f6);
        view.setTranslationY(f10);
    }

    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, G0 g02, float f6, float f10, int i10, boolean z5) {
        View view = g02.itemView;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, G0 g02, List<H> list, int i10, float f6, float f10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            H h6 = list.get(i11);
            G0 g03 = h6.f21991e;
            float f11 = h6.f21987a;
            float f12 = h6.f21989c;
            if (f11 == f12) {
                h6.f21995i = g03.itemView.getTranslationX();
            } else {
                h6.f21995i = AbstractC0032a.a(f12, f11, h6.m, f11);
            }
            float f13 = h6.f21988b;
            float f14 = h6.f21990d;
            if (f13 == f14) {
                h6.f21996j = g03.itemView.getTranslationY();
            } else {
                h6.f21996j = AbstractC0032a.a(f14, f13, h6.m, f13);
            }
            int save = canvas.save();
            onChildDraw(canvas, recyclerView, h6.f21991e, h6.f21995i, h6.f21996j, h6.f21992f, false);
            canvas.restoreToCount(save);
        }
        if (g02 != null) {
            int save2 = canvas.save();
            onChildDraw(canvas, recyclerView, g02, f6, f10, i10, true);
            canvas.restoreToCount(save2);
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, G0 g02, List<H> list, int i10, float f6, float f10) {
        int size = list.size();
        boolean z5 = false;
        for (int i11 = 0; i11 < size; i11++) {
            H h6 = list.get(i11);
            int save = canvas.save();
            onChildDrawOver(canvas, recyclerView, h6.f21991e, h6.f21995i, h6.f21996j, h6.f21992f, false);
            canvas.restoreToCount(save);
        }
        if (g02 != null) {
            int save2 = canvas.save();
            onChildDrawOver(canvas, recyclerView, g02, f6, f10, i10, true);
            canvas.restoreToCount(save2);
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            H h10 = list.get(i12);
            boolean z6 = h10.f21998l;
            if (z6 && !h10.f21994h) {
                list.remove(i12);
            } else if (!z6) {
                z5 = true;
            }
        }
        if (z5) {
            recyclerView.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMoved(RecyclerView recyclerView, G0 g02, int i10, G0 g03, int i11, int i12, int i13) {
        AbstractC1381o0 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof L) {
            ((L) layoutManager).prepareForDrop(g02.itemView, g03.itemView, i12, i13);
            return;
        }
        if (layoutManager.canScrollHorizontally()) {
            if (layoutManager.getDecoratedLeft(g03.itemView) <= recyclerView.getPaddingLeft()) {
                recyclerView.f0(i11);
            }
            if (layoutManager.getDecoratedRight(g03.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.f0(i11);
            }
        }
        if (layoutManager.canScrollVertically()) {
            if (layoutManager.getDecoratedTop(g03.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.f0(i11);
            }
            if (layoutManager.getDecoratedBottom(g03.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.f0(i11);
            }
        }
    }

    public void onSelectedChanged(G0 g02, int i10) {
    }
}
