package d0;

import A0.C0076u;
import A0.M;
import Ye.p;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;
import z0.C5367e;

/* renamed from: d0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2824i extends View {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f41565f = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f41566g = new int[0];

    /* renamed from: a, reason: collision with root package name */
    public C2828m f41567a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f41568b;

    /* renamed from: c, reason: collision with root package name */
    public Long f41569c;

    /* renamed from: d, reason: collision with root package name */
    public p f41570d;

    /* renamed from: e, reason: collision with root package name */
    public Function0 f41571e;

    private final void setRippleState(boolean z5) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f41570d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.f41569c;
        long longValue = currentAnimationTimeMillis - (l10 != null ? l10.longValue() : 0L);
        if (z5 || longValue >= 5) {
            int[] iArr = z5 ? f41565f : f41566g;
            C2828m c2828m = this.f41567a;
            if (c2828m != null) {
                c2828m.setState(iArr);
            }
        } else {
            p pVar = new p(9, this);
            this.f41570d = pVar;
            postDelayed(pVar, 50L);
        }
        this.f41569c = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C2824i c2824i) {
        C2828m c2828m = c2824i.f41567a;
        if (c2828m != null) {
            c2828m.setState(f41566g);
        }
        c2824i.f41570d = null;
    }

    public final void b(G.l lVar, boolean z5, long j10, int i10, long j11, float f6, Function0 function0) {
        if (this.f41567a == null || !Intrinsics.areEqual(Boolean.valueOf(z5), this.f41568b)) {
            C2828m c2828m = new C2828m(z5);
            setBackground(c2828m);
            this.f41567a = c2828m;
            this.f41568b = Boolean.valueOf(z5);
        }
        C2828m c2828m2 = this.f41567a;
        Intrinsics.checkNotNull(c2828m2);
        this.f41571e = function0;
        e(j10, i10, j11, f6);
        if (z5) {
            c2828m2.setHotspot(Float.intBitsToFloat((int) (lVar.f5283a >> 32)), C5364b.d(lVar.f5283a));
        } else {
            c2828m2.setHotspot(c2828m2.getBounds().centerX(), c2828m2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f41571e = null;
        p pVar = this.f41570d;
        if (pVar != null) {
            removeCallbacks(pVar);
            p pVar2 = this.f41570d;
            Intrinsics.checkNotNull(pVar2);
            pVar2.run();
        } else {
            C2828m c2828m = this.f41567a;
            if (c2828m != null) {
                c2828m.setState(f41566g);
            }
        }
        C2828m c2828m2 = this.f41567a;
        if (c2828m2 == null) {
            return;
        }
        c2828m2.setVisible(false, false);
        unscheduleDrawable(c2828m2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(long j10, int i10, long j11, float f6) {
        C2828m c2828m = this.f41567a;
        if (c2828m == null) {
            return;
        }
        Integer num = c2828m.f41578c;
        if (num == null || num.intValue() != i10) {
            c2828m.f41578c = Integer.valueOf(i10);
            c2828m.setRadius(i10);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f6 *= 2;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        long b7 = C0076u.b(f6, j11);
        C0076u c0076u = c2828m.f41577b;
        if (!(c0076u == null ? false : C0076u.c(c0076u.f328a, b7))) {
            c2828m.f41577b = new C0076u(b7);
            c2828m.setColor(ColorStateList.valueOf(M.y(b7)));
        }
        Rect rect = new Rect(0, 0, Mj.a.R(C5367e.d(j10)), Mj.a.R(C5367e.b(j10)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c2828m.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Function0 function0 = this.f41571e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
