package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class B extends AbstractC1373k0 implements InterfaceC1386r0 {

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f21915C = {R.attr.state_pressed};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f21916D = new int[0];

    /* renamed from: A, reason: collision with root package name */
    public int f21917A;

    /* renamed from: B, reason: collision with root package name */
    public final RunnableC1393x f21918B;

    /* renamed from: a, reason: collision with root package name */
    public final int f21919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21920b;

    /* renamed from: c, reason: collision with root package name */
    public final StateListDrawable f21921c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f21922d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21923e;

    /* renamed from: f, reason: collision with root package name */
    public final int f21924f;

    /* renamed from: g, reason: collision with root package name */
    public final StateListDrawable f21925g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f21926h;

    /* renamed from: i, reason: collision with root package name */
    public final int f21927i;

    /* renamed from: j, reason: collision with root package name */
    public final int f21928j;

    /* renamed from: k, reason: collision with root package name */
    public int f21929k;

    /* renamed from: l, reason: collision with root package name */
    public int f21930l;
    public float m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f21931o;

    /* renamed from: p, reason: collision with root package name */
    public float f21932p;

    /* renamed from: s, reason: collision with root package name */
    public final RecyclerView f21935s;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f21941z;

    /* renamed from: q, reason: collision with root package name */
    public int f21933q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f21934r = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f21936t = false;
    public boolean u = false;

    /* renamed from: v, reason: collision with root package name */
    public int f21937v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f21938w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f21939x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    public final int[] f21940y = new int[2];

    public B(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        int i13 = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.f21941z = ofFloat;
        this.f21917A = 0;
        RunnableC1393x runnableC1393x = new RunnableC1393x(i13, this);
        this.f21918B = runnableC1393x;
        C1394y c1394y = new C1394y(this);
        this.f21921c = stateListDrawable;
        this.f21922d = drawable;
        this.f21925g = stateListDrawable2;
        this.f21926h = drawable2;
        this.f21923e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f21924f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f21927i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f21928j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f21919a = i11;
        this.f21920b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C1395z(this));
        ofFloat.addUpdateListener(new A(i13, this));
        RecyclerView recyclerView2 = this.f21935s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.a0(this);
            RecyclerView recyclerView3 = this.f21935s;
            recyclerView3.f22153q.remove(this);
            if (recyclerView3.f22154r == this) {
                recyclerView3.f22154r = null;
            }
            ArrayList arrayList = this.f21935s.f22122Y0;
            if (arrayList != null) {
                arrayList.remove(c1394y);
            }
            this.f21935s.removeCallbacks(runnableC1393x);
        }
        this.f21935s = recyclerView;
        recyclerView.g(this);
        this.f21935s.f22153q.add(this);
        this.f21935s.h(c1394y);
    }

    public static int e(float f6, float f10, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 != 0) {
            int i14 = i10 - i12;
            int i15 = (int) (((f10 - f6) / i13) * i14);
            int i16 = i11 + i15;
            if (i16 < i14 && i16 >= 0) {
                return i15;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final void a(boolean z5) {
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final boolean b(MotionEvent motionEvent) {
        int i10 = this.f21937v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean d7 = d(motionEvent.getX(), motionEvent.getY());
        boolean c2 = c(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!d7 && !c2) {
            return false;
        }
        if (c2) {
            this.f21938w = 1;
            this.f21932p = (int) motionEvent.getX();
        } else if (d7) {
            this.f21938w = 2;
            this.m = (int) motionEvent.getY();
        }
        f(2);
        return true;
    }

    public final boolean c(float f6, float f10) {
        if (f10 < this.f21934r - this.f21927i) {
            return false;
        }
        int i10 = this.f21931o;
        int i11 = this.n;
        return f6 >= ((float) (i10 - (i11 / 2))) && f6 <= ((float) ((i11 / 2) + i10));
    }

    public final boolean d(float f6, float f10) {
        WeakHashMap weakHashMap = R1.W.f13115a;
        int layoutDirection = this.f21935s.getLayoutDirection();
        int i10 = this.f21923e;
        if (layoutDirection == 1) {
            if (f6 > i10) {
                return false;
            }
        } else if (f6 < this.f21933q - i10) {
            return false;
        }
        int i11 = this.f21930l;
        int i12 = this.f21929k / 2;
        return f10 >= ((float) (i11 - i12)) && f10 <= ((float) (i12 + i11));
    }

    public final void f(int i10) {
        RunnableC1393x runnableC1393x = this.f21918B;
        StateListDrawable stateListDrawable = this.f21921c;
        if (i10 == 2 && this.f21937v != 2) {
            stateListDrawable.setState(f21915C);
            this.f21935s.removeCallbacks(runnableC1393x);
        }
        if (i10 == 0) {
            this.f21935s.invalidate();
        } else {
            g();
        }
        if (this.f21937v == 2 && i10 != 2) {
            stateListDrawable.setState(f21916D);
            this.f21935s.removeCallbacks(runnableC1393x);
            this.f21935s.postDelayed(runnableC1393x, 1200);
        } else if (i10 == 1) {
            this.f21935s.removeCallbacks(runnableC1393x);
            this.f21935s.postDelayed(runnableC1393x, 1500);
        }
        this.f21937v = i10;
    }

    public final void g() {
        int i10 = this.f21917A;
        ValueAnimator valueAnimator = this.f21941z;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f21917A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.AbstractC1373k0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C0 c0) {
        int i10 = this.f21933q;
        RecyclerView recyclerView2 = this.f21935s;
        if (i10 != recyclerView2.getWidth() || this.f21934r != recyclerView2.getHeight()) {
            this.f21933q = recyclerView2.getWidth();
            this.f21934r = recyclerView2.getHeight();
            f(0);
            return;
        }
        if (this.f21917A != 0) {
            if (this.f21936t) {
                int i11 = this.f21933q;
                int i12 = this.f21923e;
                int i13 = i11 - i12;
                int i14 = this.f21930l;
                int i15 = this.f21929k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f21921c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f21924f;
                int i18 = this.f21934r;
                Drawable drawable = this.f21922d;
                drawable.setBounds(0, 0, i17, i18);
                WeakHashMap weakHashMap = R1.W.f13115a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i12, i16);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i12, -i16);
                } else {
                    canvas.translate(i13, BitmapDescriptorFactory.HUE_RED);
                    drawable.draw(canvas);
                    canvas.translate(BitmapDescriptorFactory.HUE_RED, i16);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i13, -i16);
                }
            }
            if (this.u) {
                int i19 = this.f21934r;
                int i20 = this.f21927i;
                int i21 = i19 - i20;
                int i22 = this.f21931o;
                int i23 = this.n;
                int i24 = i22 - (i23 / 2);
                StateListDrawable stateListDrawable2 = this.f21925g;
                stateListDrawable2.setBounds(0, 0, i23, i20);
                int i25 = this.f21933q;
                int i26 = this.f21928j;
                Drawable drawable2 = this.f21926h;
                drawable2.setBounds(0, 0, i25, i26);
                canvas.translate(BitmapDescriptorFactory.HUE_RED, i21);
                drawable2.draw(canvas);
                canvas.translate(i24, BitmapDescriptorFactory.HUE_RED);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i24, -i21);
            }
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final void onTouchEvent(MotionEvent motionEvent) {
        if (this.f21937v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean d7 = d(motionEvent.getX(), motionEvent.getY());
            boolean c2 = c(motionEvent.getX(), motionEvent.getY());
            if (d7 || c2) {
                if (c2) {
                    this.f21938w = 1;
                    this.f21932p = (int) motionEvent.getX();
                } else if (d7) {
                    this.f21938w = 2;
                    this.m = (int) motionEvent.getY();
                }
                f(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f21937v == 2) {
            this.m = BitmapDescriptorFactory.HUE_RED;
            this.f21932p = BitmapDescriptorFactory.HUE_RED;
            f(1);
            this.f21938w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f21937v == 2) {
            g();
            int i10 = this.f21938w;
            int i11 = this.f21920b;
            if (i10 == 1) {
                float x10 = motionEvent.getX();
                int[] iArr = this.f21940y;
                iArr[0] = i11;
                int i12 = this.f21933q - i11;
                iArr[1] = i12;
                float max = Math.max(i11, Math.min(i12, x10));
                if (Math.abs(this.f21931o - max) >= 2.0f) {
                    int e10 = e(this.f21932p, max, iArr, this.f21935s.computeHorizontalScrollRange(), this.f21935s.computeHorizontalScrollOffset(), this.f21933q);
                    if (e10 != 0) {
                        this.f21935s.scrollBy(e10, 0);
                    }
                    this.f21932p = max;
                }
            }
            if (this.f21938w == 2) {
                float y6 = motionEvent.getY();
                int[] iArr2 = this.f21939x;
                iArr2[0] = i11;
                int i13 = this.f21934r - i11;
                iArr2[1] = i13;
                float max2 = Math.max(i11, Math.min(i13, y6));
                if (Math.abs(this.f21930l - max2) < 2.0f) {
                    return;
                }
                int e11 = e(this.m, max2, iArr2, this.f21935s.computeVerticalScrollRange(), this.f21935s.computeVerticalScrollOffset(), this.f21934r);
                if (e11 != 0) {
                    this.f21935s.scrollBy(0, e11);
                }
                this.m = max2;
            }
        }
    }
}
