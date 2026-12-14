package com.oppwa.mobile.connect.checkout.dialog;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.C1292a;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.processing.ProcessingUiComponentContainer;
import java.util.Objects;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2696f {

    /* renamed from: g, reason: collision with root package name */
    private static final int f39117g = R.id.container;

    /* renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.N f39118a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.fragment.app.k0 f39119b;

    /* renamed from: c, reason: collision with root package name */
    private final View f39120c;

    /* renamed from: d, reason: collision with root package name */
    private final int f39121d;

    /* renamed from: e, reason: collision with root package name */
    private final int f39122e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f39123f = false;

    public C2696f(androidx.fragment.app.N n) {
        this.f39118a = n;
        this.f39119b = n.getSupportFragmentManager();
        View findViewById = n.findViewById(f39117g);
        this.f39120c = findViewById;
        this.f39121d = e();
        this.f39122e = c();
        androidx.fragment.app.I b7 = b();
        if (b7 instanceof PaymentMethodSelectionUiComponentContainer) {
            a(b7, findViewById.getHeight());
        }
    }

    private int e() {
        WindowManager windowManager = (WindowManager) this.f39118a.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private boolean h() {
        androidx.fragment.app.N n = this.f39118a;
        return (n == null || n.isFinishing() || this.f39118a.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        a(this.f39120c.getHeight(), 0);
        Handler handler = new Handler(Looper.getMainLooper());
        androidx.fragment.app.N n = this.f39118a;
        Objects.requireNonNull(n);
        handler.postDelayed(new q0(5, n), 500L);
    }

    public int c() {
        return (int) ((this.f39121d * 60.0d) / 100.0d);
    }

    public int d() {
        return (int) ((this.f39121d * 35.0d) / 100.0d);
    }

    public void f() {
        String str = null;
        for (int H4 = this.f39119b.H() - 2; H4 >= 0; H4--) {
            str = this.f39119b.G(H4).f21628k;
            if (str != null) {
                break;
            }
        }
        if (str == null) {
            this.f39119b.R();
        } else {
            this.f39119b.S(-1, 0, str);
            a(str, this.f39120c.getHeight());
        }
    }

    public boolean g() {
        return b() != null;
    }

    public boolean j() {
        androidx.fragment.app.I b7 = b();
        if (b7 instanceof BillingAddressFragment) {
            return false;
        }
        return (b7 instanceof PaymentMethodSelectionUiComponentContainer) || (b7 instanceof PaymentMethodSelectionFragment) || (b7 instanceof OrderSummaryFragment) || this.f39123f;
    }

    public boolean k() {
        return this.f39123f;
    }

    private boolean c(String str) {
        return str.equals(ProcessingFragment.class.getName()) || str.equals(ProcessingUiComponentContainer.class.getName());
    }

    public void a(boolean z5) {
        this.f39123f = z5;
    }

    public androidx.fragment.app.I b() {
        return this.f39119b.C(f39117g);
    }

    private boolean b(String str) {
        return str.equals(PaymentMethodSelectionFragment.class.getName()) || str.equals(PaymentMethodSelectionUiComponentContainer.class.getName());
    }

    public void a() {
        this.f39118a.runOnUiThread(new q0(0, this));
    }

    public void a(Class<? extends androidx.fragment.app.I> cls, Bundle bundle) {
        if (h()) {
            int height = g() ? this.f39120c.getHeight() : 0;
            boolean c2 = c(cls.getName());
            androidx.fragment.app.k0 k0Var = this.f39119b;
            k0Var.getClass();
            C1292a c1292a = new C1292a(k0Var);
            int i10 = R.id.container;
            androidx.fragment.app.I d7 = c1292a.d(cls, bundle);
            if (i10 != 0) {
                c1292a.e(i10, d7, null, 2);
                int i11 = R.anim.opp_fragment_in;
                int i12 = R.anim.opp_fragment_out;
                c1292a.f21621d = i11;
                c1292a.f21622e = i12;
                c1292a.f21623f = 0;
                c1292a.f21624g = 0;
                c1292a.c(c2 ? null : cls.getName());
                c1292a.f21633r = true;
                c1292a.h();
                a(height, a(cls.getName()) ? this.f39121d : this.f39122e);
                return;
            }
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
    }

    private ValueAnimator b(int i10, int i11) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i10, i11);
        ofInt.addUpdateListener(new l0(this, ofInt));
        ofInt.setDuration(500L);
        return ofInt;
    }

    public void a(androidx.fragment.app.I i10) {
        int height = g() ? this.f39120c.getHeight() : 0;
        a(i10, i10 instanceof ProcessingFragment);
        a(i10, height);
    }

    private void a(androidx.fragment.app.I i10, int i11) {
        a(i10.getClass().getName(), i11);
    }

    private void a(String str, int i10) {
        a(i10, a(str) ? this.f39121d : this.f39122e);
    }

    private boolean a(String str) {
        if (Utils.isScreenOrientationLandscape(this.f39118a)) {
            return true;
        }
        return (b(str) || c(str)) ? false : true;
    }

    private void a(androidx.fragment.app.I i10, boolean z5) {
        if (h()) {
            androidx.fragment.app.k0 k0Var = this.f39119b;
            k0Var.getClass();
            C1292a c1292a = new C1292a(k0Var);
            int i11 = f39117g;
            if (i11 != 0) {
                c1292a.e(i11, i10, null, 2);
                int i12 = R.anim.opp_fragment_in;
                int i13 = R.anim.opp_fragment_out;
                c1292a.f21621d = i12;
                c1292a.f21622e = i13;
                c1292a.f21623f = 0;
                c1292a.f21624g = 0;
                c1292a.c(z5 ? null : i10.getClass().getName());
                c1292a.h();
                return;
            }
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
    }

    public void a(int i10, int i11) {
        if (this.f39120c.getHeight() != i11) {
            ValueAnimator b7 = b(i10, i11);
            androidx.fragment.app.N n = this.f39118a;
            Objects.requireNonNull(b7);
            n.runOnUiThread(new q0(6, b7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = this.f39120c.getLayoutParams();
        layoutParams.height = intValue;
        this.f39120c.setLayoutParams(layoutParams);
    }
}
