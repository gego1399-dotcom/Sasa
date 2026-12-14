package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class F0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public int f21971a;

    /* renamed from: b, reason: collision with root package name */
    public int f21972b;

    /* renamed from: c, reason: collision with root package name */
    public OverScroller f21973c;

    /* renamed from: d, reason: collision with root package name */
    public Interpolator f21974d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21975e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21976f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f21977g;

    public F0(RecyclerView recyclerView) {
        this.f21977g = recyclerView;
        I i10 = RecyclerView.f22089v1;
        this.f21974d = i10;
        this.f21975e = false;
        this.f21976f = false;
        this.f21973c = new OverScroller(recyclerView.getContext(), i10);
    }

    public final void a(int i10, int i11) {
        RecyclerView recyclerView = this.f21977g;
        recyclerView.setScrollState(2);
        this.f21972b = 0;
        this.f21971a = 0;
        Interpolator interpolator = this.f21974d;
        I i12 = RecyclerView.f22089v1;
        if (interpolator != i12) {
            this.f21974d = i12;
            this.f21973c = new OverScroller(recyclerView.getContext(), i12);
        }
        this.f21973c.fling(0, 0, i10, i11, LinearLayoutManager.INVALID_OFFSET, Integer.MAX_VALUE, LinearLayoutManager.INVALID_OFFSET, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f21975e) {
            this.f21976f = true;
            return;
        }
        RecyclerView recyclerView = this.f21977g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = R1.W.f13115a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i10, int i11, int i12, Interpolator interpolator) {
        RecyclerView recyclerView = this.f21977g;
        if (i12 == Integer.MIN_VALUE) {
            int abs = Math.abs(i10);
            int abs2 = Math.abs(i11);
            boolean z5 = abs > abs2;
            int width = z5 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z5) {
                abs = abs2;
            }
            i12 = Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }
        int i13 = i12;
        if (interpolator == null) {
            interpolator = RecyclerView.f22089v1;
        }
        if (this.f21974d != interpolator) {
            this.f21974d = interpolator;
            this.f21973c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f21972b = 0;
        this.f21971a = 0;
        recyclerView.setScrollState(2);
        this.f21973c.startScroll(0, 0, i10, i11, i13);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12;
        int i13;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f21977g;
        int[] iArr = recyclerView.f22141i1;
        if (recyclerView.n == null) {
            recyclerView.removeCallbacks(this);
            this.f21973c.abortAnimation();
            return;
        }
        this.f21976f = false;
        this.f21975e = true;
        recyclerView.n();
        OverScroller overScroller = this.f21973c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i14 = currX - this.f21971a;
            int i15 = currY - this.f21972b;
            this.f21971a = currX;
            this.f21972b = currY;
            int m = RecyclerView.m(i14, recyclerView.f22099I, recyclerView.f22101K, recyclerView.getWidth());
            int m6 = RecyclerView.m(i15, recyclerView.f22100J, recyclerView.f22102L, recyclerView.getHeight());
            int[] iArr2 = recyclerView.f22141i1;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.t(m, m6, iArr2, null, 1)) {
                m -= iArr[0];
                m6 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(m, m6);
            }
            if (recyclerView.m != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.e0(m, m6, iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                int i18 = m - i16;
                int i19 = m6 - i17;
                B0 b0 = recyclerView.n.mSmoothScroller;
                if (b0 != null && !b0.isPendingInitialRun() && b0.isRunning()) {
                    int b7 = recyclerView.f22120W0.b();
                    if (b7 == 0) {
                        b0.stop();
                    } else if (b0.getTargetPosition() >= b7) {
                        b0.setTargetPosition(b7 - 1);
                        b0.onAnimation(i16, i17);
                    } else {
                        b0.onAnimation(i16, i17);
                    }
                }
                i10 = i18;
                i12 = i16;
                i11 = i19;
                i13 = i17;
            } else {
                i10 = m;
                i11 = m6;
                i12 = 0;
                i13 = 0;
            }
            if (!recyclerView.f22152p.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f22141i1;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.u(i12, i13, i10, i11, null, 1, iArr3);
            int i20 = i10 - iArr[0];
            int i21 = i11 - iArr[1];
            if (i12 != 0 || i13 != 0) {
                recyclerView.v(i12, i13);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z5 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i20 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i21 != 0));
            B0 b02 = recyclerView.n.mSmoothScroller;
            if ((b02 == null || !b02.isPendingInitialRun()) && z5) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i22 = i20 < 0 ? -currVelocity : i20 > 0 ? currVelocity : 0;
                    if (i21 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i21 <= 0) {
                        currVelocity = 0;
                    }
                    if (i22 < 0) {
                        recyclerView.x();
                        if (recyclerView.f22099I.isFinished()) {
                            recyclerView.f22099I.onAbsorb(-i22);
                        }
                    } else if (i22 > 0) {
                        recyclerView.y();
                        if (recyclerView.f22101K.isFinished()) {
                            recyclerView.f22101K.onAbsorb(i22);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.z();
                        if (recyclerView.f22100J.isFinished()) {
                            recyclerView.f22100J.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.w();
                        if (recyclerView.f22102L.isFinished()) {
                            recyclerView.f22102L.onAbsorb(currVelocity);
                        }
                    }
                    if (i22 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = R1.W.f13115a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.f22087t1) {
                    C c2 = recyclerView.V0;
                    int[] iArr4 = c2.f21944c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    c2.f21945d = 0;
                }
            } else {
                b();
                E e10 = recyclerView.f22117U0;
                if (e10 != null) {
                    e10.a(recyclerView, i12, i13);
                }
            }
        }
        B0 b03 = recyclerView.n.mSmoothScroller;
        if (b03 != null && b03.isPendingInitialRun()) {
            b03.onAnimation(0, 0);
        }
        this.f21975e = false;
        if (!this.f21976f) {
            recyclerView.setScrollState(0);
            recyclerView.k0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = R1.W.f13115a;
            recyclerView.postOnAnimation(this);
        }
    }
}
