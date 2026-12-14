package com.shakebugs.shake.internal;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.android.material.card.MaterialCardView;
import com.shakebugs.shake.R;

/* loaded from: classes4.dex */
public class h6 {

    /* renamed from: v, reason: collision with root package name */
    public static int f40598v;

    /* renamed from: a, reason: collision with root package name */
    private WindowManager f40599a;

    /* renamed from: b, reason: collision with root package name */
    private int f40600b;

    /* renamed from: c, reason: collision with root package name */
    private int f40601c;

    /* renamed from: d, reason: collision with root package name */
    private int f40602d;

    /* renamed from: e, reason: collision with root package name */
    private int f40603e;

    /* renamed from: f, reason: collision with root package name */
    private float f40604f;

    /* renamed from: g, reason: collision with root package name */
    private float f40605g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f40606h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f40607i;

    /* renamed from: j, reason: collision with root package name */
    private final View f40608j;

    /* renamed from: k, reason: collision with root package name */
    private final View f40609k;

    /* renamed from: l, reason: collision with root package name */
    private final View f40610l;
    private final View m;
    private final ImageView n;

    /* renamed from: o, reason: collision with root package name */
    private final View f40611o;

    /* renamed from: p, reason: collision with root package name */
    private final ProgressBar f40612p;

    /* renamed from: q, reason: collision with root package name */
    private WindowManager.LayoutParams f40613q;

    /* renamed from: r, reason: collision with root package name */
    private h f40614r;

    /* renamed from: s, reason: collision with root package name */
    private ValueAnimator f40615s;

    /* renamed from: t, reason: collision with root package name */
    private int f40616t = 25;
    private final View.OnTouchListener u = new X(this);

    public interface h {
        void a();

        void a(float f6, float f10);

        void b();
    }

    public h6(Context context, boolean z5, boolean z6, boolean z10) {
        View inflate = LayoutInflater.from(new ContextThemeWrapper(context, R.style.shake_sdk_AppTheme)).inflate(R.layout.shake_sdk_view_report_button, (ViewGroup) null);
        this.f40608j = inflate;
        this.f40609k = inflate.findViewById(R.id.container);
        this.f40610l = inflate.findViewById(R.id.report_button_container);
        this.m = inflate.findViewById(R.id.recording_button_container);
        this.n = (ImageView) inflate.findViewById(R.id.image_recording_button);
        this.f40611o = inflate.findViewById(R.id.screenshot_button_container);
        this.f40612p = (ProgressBar) inflate.findViewById(R.id.screen_recording_progressbar);
        a(z5, z6, z10);
        this.f40607i = false;
    }

    public boolean c() {
        return this.f40607i;
    }

    private int c(Context context) {
        return a(context).widthPixels;
    }

    public void b(Activity activity) {
        ValueAnimator valueAnimator = this.f40615s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f40615s.removeAllUpdateListeners();
            this.f40615s.end();
        }
        WindowManager windowManager = activity.getWindowManager();
        this.f40599a = windowManager;
        try {
            windowManager.removeViewImmediate(this.f40608j);
            this.f40607i = false;
        } catch (IllegalArgumentException e10) {
            d4.a("Cannot detach report bubble", e10);
        }
    }

    public void a(boolean z5, boolean z6, boolean z10) {
        this.f40610l.setVisibility((!z5 || z6 || z10) ? 8 : 0);
        this.f40610l.setOnClickListener(new Y(this));
        this.f40608j.setOnTouchListener(this.u);
        this.f40610l.setOnTouchListener(this.u);
        this.m.setVisibility(z6 ? 0 : 8);
        if (t7.F().b() && z6) {
            this.n.setImageResource(R.drawable.shake_sdk_ic_recording_stop_icon);
            this.f40609k.setBackgroundResource(R.drawable.shake_sdk_button_report_red_background);
            this.f40612p.setVisibility(0);
            this.f40612p.setRotation(-90.0f);
            a();
        } else {
            this.f40612p.setVisibility(8);
        }
        this.m.setOnClickListener(new Z(this));
        this.m.setOnTouchListener(this.u);
        this.f40611o.setVisibility(z10 ? 0 : 8);
        this.f40611o.setOnClickListener(new A0(this));
        this.f40611o.setOnTouchListener(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WindowManager.LayoutParams b() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2, 8, -3);
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
        WindowManager.LayoutParams layoutParams2 = this.f40613q;
        if (layoutParams2 == null) {
            int i10 = this.f40616t;
            layoutParams.x = i10;
            layoutParams.y = i10;
            return layoutParams;
        }
        layoutParams.x = layoutParams2.x;
        layoutParams.y = layoutParams2.y;
        return layoutParams;
    }

    private int b(Context context) {
        return a(context).heightPixels;
    }

    public void a(Activity activity) {
        this.f40600b = c(activity);
        this.f40601c = b((Context) activity);
        this.f40616t = (int) ua.a(activity, 25.0f);
        this.f40613q = b();
        this.f40599a = activity.getWindowManager();
        this.f40608j.setVisibility(0);
        this.f40599a.addView(this.f40608j, this.f40613q);
        View findViewById = this.f40608j.findViewById(R.id.image_report_button);
        if (findViewById != null) {
            findViewById.setBackground(null);
        }
        View findViewById2 = this.f40608j.findViewById(R.id.image_recording_button);
        if (findViewById2 != null) {
            findViewById2.setBackground(null);
        }
        float b7 = a6.b(activity, "bubble_x_percent");
        float b8 = a6.b(activity, "bubble_y_percent");
        if (b7 != -1.0f && b8 != -1.0f) {
            a((int) (this.f40600b * b7), (int) (this.f40601c * b8));
        }
        View view = this.f40608j;
        view.setElevation(ua.a(view.getContext(), 4));
        this.f40608j.getViewTreeObserver().addOnGlobalLayoutListener(new B0(this, b7, b8));
        this.f40607i = true;
    }

    public void a(h hVar) {
        this.f40614r = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, int i11) {
        WindowManager.LayoutParams layoutParams = this.f40613q;
        int i12 = layoutParams.x;
        int i13 = this.f40600b;
        if (i12 > i13) {
            layoutParams.x = i13 - this.f40603e;
        } else {
            layoutParams.x = i10;
        }
        int i14 = layoutParams.y;
        int i15 = this.f40601c;
        if (i14 > i15) {
            layoutParams.y = i15 - this.f40602d;
        } else {
            layoutParams.y = i11;
        }
        this.f40599a.updateViewLayout(this.f40608j, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z5) {
        if (this.f40606h == z5) {
            return;
        }
        this.f40613q.width = z5 ? (int) (this.f40608j.getWidth() * 1.03d) : -2;
        this.f40613q.height = z5 ? (int) (this.f40608j.getHeight() * 1.03d) : -2;
        int i10 = z5 ? 7 : 4;
        View view = this.f40608j;
        view.setElevation(ua.a(view.getContext(), i10));
        this.f40599a.updateViewLayout(this.f40608j, this.f40613q);
        this.f40606h = z5;
    }

    private void a() {
        this.f40612p.setMax(1500);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.f40612p.getMax());
        this.f40615s = ofInt;
        ofInt.setDuration(15000L);
        this.f40615s.setInterpolator(new LinearInterpolator());
        this.f40615s.setRepeatCount(-1);
        this.f40615s.addListener(new C0(this));
        this.f40615s.addUpdateListener(new Dc.b(2, this));
        this.f40615s.start();
    }

    private DisplayMetrics a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics;
    }
}
