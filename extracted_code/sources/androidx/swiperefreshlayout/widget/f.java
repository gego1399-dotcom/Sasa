package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class f implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f22563b;

    public /* synthetic */ f(SwipeRefreshLayout swipeRefreshLayout, int i10) {
        this.f22562a = i10;
        this.f22563b = swipeRefreshLayout;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        j jVar;
        switch (this.f22562a) {
            case 0:
                SwipeRefreshLayout swipeRefreshLayout = this.f22563b;
                if (!swipeRefreshLayout.mRefreshing) {
                    swipeRefreshLayout.reset();
                    break;
                } else {
                    swipeRefreshLayout.mProgress.setAlpha(255);
                    swipeRefreshLayout.mProgress.start();
                    if (swipeRefreshLayout.mNotify && (jVar = swipeRefreshLayout.mListener) != null) {
                        jVar.onRefresh();
                    }
                    swipeRefreshLayout.mCurrentTargetOffsetTop = swipeRefreshLayout.mCircleView.getTop();
                    break;
                }
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout2 = this.f22563b;
                if (!swipeRefreshLayout2.mScale) {
                    swipeRefreshLayout2.startScaleDownAnimation(null);
                    break;
                }
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i10 = this.f22562a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i10 = this.f22562a;
    }
}
