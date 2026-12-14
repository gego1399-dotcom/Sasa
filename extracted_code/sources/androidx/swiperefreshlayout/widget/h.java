package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public final class h extends Animation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f22568b;

    public /* synthetic */ h(SwipeRefreshLayout swipeRefreshLayout, int i10) {
        this.f22567a = i10;
        this.f22568b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f6, Transformation transformation) {
        switch (this.f22567a) {
            case 0:
                SwipeRefreshLayout swipeRefreshLayout = this.f22568b;
                int abs = !swipeRefreshLayout.mUsingCustomStart ? swipeRefreshLayout.mSpinnerOffsetEnd - Math.abs(swipeRefreshLayout.mOriginalOffsetTop) : swipeRefreshLayout.mSpinnerOffsetEnd;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((swipeRefreshLayout.mFrom + ((int) ((abs - r1) * f6))) - swipeRefreshLayout.mCircleView.getTop());
                e eVar = swipeRefreshLayout.mProgress;
                float f10 = 1.0f - f6;
                d dVar = eVar.f22556a;
                if (f10 != dVar.f22548p) {
                    dVar.f22548p = f10;
                }
                eVar.invalidateSelf();
                break;
            case 1:
                SwipeRefreshLayout swipeRefreshLayout2 = this.f22568b;
                float f11 = swipeRefreshLayout2.mStartingScale;
                swipeRefreshLayout2.setAnimationProgress(((-f11) * f6) + f11);
                swipeRefreshLayout2.moveToStart(f6);
                break;
            case 2:
                this.f22568b.setAnimationProgress(f6);
                break;
            case 3:
                this.f22568b.setAnimationProgress(1.0f - f6);
                break;
            default:
                this.f22568b.moveToStart(f6);
                break;
        }
    }
}
