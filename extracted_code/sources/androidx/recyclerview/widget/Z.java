package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class Z extends T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1353a0 f22205a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C1353a0 c1353a0, Context context) {
        super(context);
        this.f22205a = c1353a0;
    }

    @Override // androidx.recyclerview.widget.T
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.T
    public final int calculateTimeForScrolling(int i10) {
        return Math.min(100, super.calculateTimeForScrolling(i10));
    }

    @Override // androidx.recyclerview.widget.T, androidx.recyclerview.widget.B0
    public final void onTargetFound(View view, C0 c0, z0 z0Var) {
        C1353a0 c1353a0 = this.f22205a;
        int[] a2 = c1353a0.a(c1353a0.f22210a.getLayoutManager(), view);
        int i10 = a2[0];
        int i11 = a2[1];
        int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
        if (calculateTimeForDeceleration > 0) {
            DecelerateInterpolator decelerateInterpolator = this.mDecelerateInterpolator;
            z0Var.f22342a = i10;
            z0Var.f22343b = i11;
            z0Var.f22344c = calculateTimeForDeceleration;
            z0Var.f22346e = decelerateInterpolator;
            z0Var.f22347f = true;
        }
    }
}
