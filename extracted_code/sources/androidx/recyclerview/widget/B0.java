package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public abstract class B0 {
    private AbstractC1381o0 mLayoutManager;
    private boolean mPendingInitialRun;
    private RecyclerView mRecyclerView;
    private final z0 mRecyclingAction;
    private boolean mRunning;
    private boolean mStarted;
    private int mTargetPosition = -1;
    private View mTargetView;

    public B0() {
        z0 z0Var = new z0();
        z0Var.f22345d = -1;
        z0Var.f22347f = false;
        z0Var.f22348g = 0;
        z0Var.f22342a = 0;
        z0Var.f22343b = 0;
        z0Var.f22344c = LinearLayoutManager.INVALID_OFFSET;
        z0Var.f22346e = null;
        this.mRecyclingAction = z0Var;
    }

    public PointF computeScrollVectorForPosition(int i10) {
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof A0) {
            return ((A0) layoutManager).computeScrollVectorForPosition(i10);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + A0.class.getCanonicalName());
        return null;
    }

    public View findViewByPosition(int i10) {
        return this.mRecyclerView.n.findViewByPosition(i10);
    }

    public int getChildCount() {
        return this.mRecyclerView.n.getChildCount();
    }

    public int getChildPosition(View view) {
        this.mRecyclerView.getClass();
        G0 K5 = RecyclerView.K(view);
        if (K5 != null) {
            return K5.getLayoutPosition();
        }
        return -1;
    }

    public AbstractC1381o0 getLayoutManager() {
        return this.mLayoutManager;
    }

    public int getTargetPosition() {
        return this.mTargetPosition;
    }

    @Deprecated
    public void instantScrollToPosition(int i10) {
        this.mRecyclerView.f0(i10);
    }

    public boolean isPendingInitialRun() {
        return this.mPendingInitialRun;
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public void normalize(PointF pointF) {
        float f6 = pointF.x;
        float f10 = pointF.y;
        float sqrt = (float) Math.sqrt((f10 * f10) + (f6 * f6));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public void onAnimation(int i10, int i11) {
        PointF computeScrollVectorForPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.mTargetPosition == -1 || recyclerView == null) {
            stop();
        }
        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
            float f6 = computeScrollVectorForPosition.x;
            if (f6 != BitmapDescriptorFactory.HUE_RED || computeScrollVectorForPosition.y != BitmapDescriptorFactory.HUE_RED) {
                recyclerView.e0((int) Math.signum(f6), (int) Math.signum(computeScrollVectorForPosition.y), null);
            }
        }
        this.mPendingInitialRun = false;
        View view = this.mTargetView;
        if (view != null) {
            if (getChildPosition(view) == this.mTargetPosition) {
                onTargetFound(this.mTargetView, recyclerView.f22120W0, this.mRecyclingAction);
                this.mRecyclingAction.a(recyclerView);
                stop();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.mTargetView = null;
            }
        }
        if (this.mRunning) {
            onSeekTargetStep(i10, i11, recyclerView.f22120W0, this.mRecyclingAction);
            z0 z0Var = this.mRecyclingAction;
            boolean z5 = z0Var.f22345d >= 0;
            z0Var.a(recyclerView);
            if (z5 && this.mRunning) {
                this.mPendingInitialRun = true;
                recyclerView.f22116T0.b();
            }
        }
    }

    public void onChildAttachedToWindow(View view) {
        if (getChildPosition(view) == getTargetPosition()) {
            this.mTargetView = view;
        }
    }

    public abstract void onSeekTargetStep(int i10, int i11, C0 c0, z0 z0Var);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void onTargetFound(View view, C0 c0, z0 z0Var);

    public void setTargetPosition(int i10) {
        this.mTargetPosition = i10;
    }

    public void start(RecyclerView recyclerView, AbstractC1381o0 abstractC1381o0) {
        F0 f02 = recyclerView.f22116T0;
        f02.f21977g.removeCallbacks(f02);
        f02.f21973c.abortAnimation();
        if (this.mStarted) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.mRecyclerView = recyclerView;
        this.mLayoutManager = abstractC1381o0;
        int i10 = this.mTargetPosition;
        if (i10 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f22120W0.f21946a = i10;
        this.mRunning = true;
        this.mPendingInitialRun = true;
        this.mTargetView = findViewByPosition(getTargetPosition());
        onStart();
        this.mRecyclerView.f22116T0.b();
        this.mStarted = true;
    }

    public final void stop() {
        if (this.mRunning) {
            this.mRunning = false;
            onStop();
            this.mRecyclerView.f22120W0.f21946a = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }
}
