package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public final class g extends Animation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22565b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f22566c;

    public g(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f22566c = swipeRefreshLayout;
        this.f22564a = i10;
        this.f22565b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f6, Transformation transformation) {
        this.f22566c.mProgress.setAlpha((int) (((this.f22565b - r0) * f6) + this.f22564a));
    }
}
