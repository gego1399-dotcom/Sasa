package Z1;

import Dc.f;
import R1.W;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: v, reason: collision with root package name */
    public static final c f19092v = new c();

    /* renamed from: a, reason: collision with root package name */
    public int f19093a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19094b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f19096d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f19097e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f19098f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f19099g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f19100h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f19101i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f19102j;

    /* renamed from: k, reason: collision with root package name */
    public int f19103k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f19104l;
    public final float m;
    public final float n;

    /* renamed from: o, reason: collision with root package name */
    public final int f19105o;

    /* renamed from: p, reason: collision with root package name */
    public final OverScroller f19106p;

    /* renamed from: q, reason: collision with root package name */
    public final k f19107q;

    /* renamed from: r, reason: collision with root package name */
    public View f19108r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f19109s;

    /* renamed from: t, reason: collision with root package name */
    public final CoordinatorLayout f19110t;

    /* renamed from: c, reason: collision with root package name */
    public int f19095c = -1;
    public final f u = new f(12, this);

    public d(Context context, CoordinatorLayout coordinatorLayout, k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f19110t = coordinatorLayout;
        this.f19107q = kVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f19105o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f19094b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f19106p = new OverScroller(context, f19092v);
    }

    public final void a() {
        this.f19095c = -1;
        float[] fArr = this.f19096d;
        if (fArr != null) {
            Arrays.fill(fArr, BitmapDescriptorFactory.HUE_RED);
            Arrays.fill(this.f19097e, BitmapDescriptorFactory.HUE_RED);
            Arrays.fill(this.f19098f, BitmapDescriptorFactory.HUE_RED);
            Arrays.fill(this.f19099g, BitmapDescriptorFactory.HUE_RED);
            Arrays.fill(this.f19100h, 0);
            Arrays.fill(this.f19101i, 0);
            Arrays.fill(this.f19102j, 0);
            this.f19103k = 0;
        }
        VelocityTracker velocityTracker = this.f19104l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f19104l = null;
        }
    }

    public final void b(View view, int i10) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f19110t;
        if (parent != coordinatorLayout) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + coordinatorLayout + ")");
        }
        this.f19108r = view;
        this.f19095c = i10;
        this.f19107q.O(view, i10);
        n(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(android.view.View r4, float r5, float r6) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            goto L45
        L4:
            kotlin.jvm.internal.k r1 = r3.f19107q
            int r4 = r1.H(r4)
            r2 = 1
            if (r4 <= 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r0
        L10:
            int r1 = r1.I()
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r0
        L19:
            if (r4 == 0) goto L29
            if (r1 == 0) goto L29
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r4 = r3.f19094b
            int r4 = r4 * r4
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L29:
            if (r4 == 0) goto L37
            float r4 = java.lang.Math.abs(r5)
            int r5 = r3.f19094b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L37:
            if (r1 == 0) goto L45
            float r4 = java.lang.Math.abs(r6)
            int r5 = r3.f19094b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
        L44:
            return r2
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.d.c(android.view.View, float, float):boolean");
    }

    public final void d(int i10) {
        float[] fArr = this.f19096d;
        if (fArr != null) {
            int i11 = this.f19103k;
            int i12 = 1 << i10;
            if ((i11 & i12) != 0) {
                fArr[i10] = 0.0f;
                this.f19097e[i10] = 0.0f;
                this.f19098f[i10] = 0.0f;
                this.f19099g[i10] = 0.0f;
                this.f19100h[i10] = 0;
                this.f19101i[i10] = 0;
                this.f19102j[i10] = 0;
                this.f19103k = (~i12) & i11;
            }
        }
    }

    public final int e(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        float width = this.f19110t.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i11);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    public final boolean f() {
        if (this.f19093a == 2) {
            OverScroller overScroller = this.f19106p;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f19108r.getLeft();
            int top = currY - this.f19108r.getTop();
            if (left != 0) {
                View view = this.f19108r;
                WeakHashMap weakHashMap = W.f13115a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f19108r;
                WeakHashMap weakHashMap2 = W.f13115a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f19107q.Q(this.f19108r, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f19110t.post(this.u);
            }
        }
        return this.f19093a == 2;
    }

    public final View g(int i10, int i11) {
        CoordinatorLayout coordinatorLayout = this.f19110t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f19107q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i10, int i11, int i12, int i13) {
        float f6;
        float f10;
        float f11;
        float f12;
        int left = this.f19108r.getLeft();
        int top = this.f19108r.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f19106p;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            n(0);
            return false;
        }
        View view = this.f19108r;
        int i16 = (int) this.n;
        int i17 = (int) this.m;
        int abs = Math.abs(i12);
        if (abs < i16) {
            i12 = 0;
        } else if (abs > i17) {
            i12 = i12 > 0 ? i17 : -i17;
        }
        int abs2 = Math.abs(i13);
        if (abs2 < i16) {
            i13 = 0;
        } else if (abs2 > i17) {
            i13 = i13 > 0 ? i17 : -i17;
        }
        int abs3 = Math.abs(i14);
        int abs4 = Math.abs(i15);
        int abs5 = Math.abs(i12);
        int abs6 = Math.abs(i13);
        int i18 = abs5 + abs6;
        int i19 = abs3 + abs4;
        if (i12 != 0) {
            f6 = abs5;
            f10 = i18;
        } else {
            f6 = abs3;
            f10 = i19;
        }
        float f13 = f6 / f10;
        if (i13 != 0) {
            f11 = abs6;
            f12 = i18;
        } else {
            f11 = abs4;
            f12 = i19;
        }
        float f14 = f11 / f12;
        k kVar = this.f19107q;
        overScroller.startScroll(left, top, i14, i15, (int) ((e(i15, i13, kVar.I()) * f14) + (e(i14, i12, kVar.H(view)) * f13)));
        n(2);
        return true;
    }

    public final boolean i(int i10) {
        if ((this.f19103k & (1 << i10)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void j(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f19104l == null) {
            this.f19104l = VelocityTracker.obtain();
        }
        this.f19104l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View g8 = g((int) x10, (int) y6);
            l(x10, y6, pointerId);
            q(g8, pointerId);
            int i12 = this.f19100h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f19093a == 1) {
                k();
            }
            a();
            return;
        }
        k kVar = this.f19107q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f19093a == 1) {
                    this.f19109s = true;
                    kVar.R(this.f19108r, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                    this.f19109s = false;
                    if (this.f19093a == 1) {
                        n(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y10 = motionEvent.getY(actionIndex);
                l(x11, y10, pointerId2);
                if (this.f19093a == 0) {
                    q(g((int) x11, (int) y10), pointerId2);
                    int i13 = this.f19100h[pointerId2];
                    return;
                }
                int i14 = (int) x11;
                int i15 = (int) y10;
                View view = this.f19108r;
                if (view != null && i14 >= view.getLeft() && i14 < view.getRight() && i15 >= view.getTop() && i15 < view.getBottom()) {
                    i11 = 1;
                }
                if (i11 != 0) {
                    q(this.f19108r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f19093a == 1 && pointerId3 == this.f19095c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i11 >= pointerCount) {
                        i10 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i11);
                    if (pointerId4 != this.f19095c) {
                        View g9 = g((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                        View view2 = this.f19108r;
                        if (g9 == view2 && q(view2, pointerId4)) {
                            i10 = this.f19095c;
                            break;
                        }
                    }
                    i11++;
                }
                if (i10 == -1) {
                    k();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f19093a == 1) {
            if (i(this.f19095c)) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f19095c);
                float x12 = motionEvent.getX(findPointerIndex);
                float y11 = motionEvent.getY(findPointerIndex);
                float[] fArr = this.f19098f;
                int i16 = this.f19095c;
                int i17 = (int) (x12 - fArr[i16]);
                int i18 = (int) (y11 - this.f19099g[i16]);
                int left = this.f19108r.getLeft() + i17;
                int top = this.f19108r.getTop() + i18;
                int left2 = this.f19108r.getLeft();
                int top2 = this.f19108r.getTop();
                if (i17 != 0) {
                    left = kVar.p(this.f19108r, left);
                    WeakHashMap weakHashMap = W.f13115a;
                    this.f19108r.offsetLeftAndRight(left - left2);
                }
                if (i18 != 0) {
                    top = kVar.q(this.f19108r, top);
                    WeakHashMap weakHashMap2 = W.f13115a;
                    this.f19108r.offsetTopAndBottom(top - top2);
                }
                if (i17 != 0 || i18 != 0) {
                    kVar.Q(this.f19108r, left, top);
                }
                m(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i11 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i11);
            if (i(pointerId5)) {
                float x13 = motionEvent.getX(i11);
                float y12 = motionEvent.getY(i11);
                float f6 = x13 - this.f19096d[pointerId5];
                float f10 = y12 - this.f19097e[pointerId5];
                Math.abs(f6);
                Math.abs(f10);
                int i19 = this.f19100h[pointerId5];
                Math.abs(f10);
                Math.abs(f6);
                int i20 = this.f19100h[pointerId5];
                Math.abs(f6);
                Math.abs(f10);
                int i21 = this.f19100h[pointerId5];
                Math.abs(f10);
                Math.abs(f6);
                int i22 = this.f19100h[pointerId5];
                if (this.f19093a != 1) {
                    View g10 = g((int) x13, (int) y12);
                    if (c(g10, f6, f10) && q(g10, pointerId5)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i11++;
        }
        m(motionEvent);
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f19104l;
        float f6 = this.m;
        velocityTracker.computeCurrentVelocity(1000, f6);
        float xVelocity = this.f19104l.getXVelocity(this.f19095c);
        float abs = Math.abs(xVelocity);
        float f10 = this.n;
        if (abs < f10) {
            xVelocity = 0.0f;
        } else if (abs > f6) {
            xVelocity = xVelocity > BitmapDescriptorFactory.HUE_RED ? f6 : -f6;
        }
        float yVelocity = this.f19104l.getYVelocity(this.f19095c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f10) {
            f6 = 0.0f;
        } else if (abs2 <= f6) {
            f6 = yVelocity;
        } else if (yVelocity <= BitmapDescriptorFactory.HUE_RED) {
            f6 = -f6;
        }
        this.f19109s = true;
        this.f19107q.R(this.f19108r, xVelocity, f6);
        this.f19109s = false;
        if (this.f19093a == 1) {
            n(0);
        }
    }

    public final void l(float f6, float f10, int i10) {
        float[] fArr = this.f19096d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f19097e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f19098f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f19099g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f19100h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f19101i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f19102j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f19096d = fArr2;
            this.f19097e = fArr3;
            this.f19098f = fArr4;
            this.f19099g = fArr5;
            this.f19100h = iArr;
            this.f19101i = iArr2;
            this.f19102j = iArr3;
        }
        float[] fArr9 = this.f19096d;
        this.f19098f[i10] = f6;
        fArr9[i10] = f6;
        float[] fArr10 = this.f19097e;
        this.f19099g[i10] = f10;
        fArr10[i10] = f10;
        int[] iArr7 = this.f19100h;
        int i12 = (int) f6;
        int i13 = (int) f10;
        CoordinatorLayout coordinatorLayout = this.f19110t;
        int left = coordinatorLayout.getLeft();
        int i14 = this.f19105o;
        int i15 = i12 < left + i14 ? 1 : 0;
        if (i13 < coordinatorLayout.getTop() + i14) {
            i15 |= 4;
        }
        if (i12 > coordinatorLayout.getRight() - i14) {
            i15 |= 2;
        }
        if (i13 > coordinatorLayout.getBottom() - i14) {
            i15 |= 8;
        }
        iArr7[i10] = i15;
        this.f19103k |= 1 << i10;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (i(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y6 = motionEvent.getY(i10);
                this.f19098f[pointerId] = x10;
                this.f19099g[pointerId] = y6;
            }
        }
    }

    public final void n(int i10) {
        this.f19110t.removeCallbacks(this.u);
        if (this.f19093a != i10) {
            this.f19093a = i10;
            this.f19107q.P(i10);
            if (this.f19093a == 0) {
                this.f19108r = null;
            }
        }
    }

    public final boolean o(int i10, int i11) {
        if (this.f19109s) {
            return h(i10, i11, (int) this.f19104l.getXVelocity(this.f19095c), (int) this.f19104l.getYVelocity(this.f19095c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (r12 != r11) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.d.p(android.view.MotionEvent):boolean");
    }

    public final boolean q(View view, int i10) {
        if (view == this.f19108r && this.f19095c == i10) {
            return true;
        }
        if (view == null || !this.f19107q.Z(view, i10)) {
            return false;
        }
        this.f19095c = i10;
        b(view, i10);
        return true;
    }
}
