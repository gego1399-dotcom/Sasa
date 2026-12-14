package com.shakebugs.shake.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;

/* loaded from: classes4.dex */
public class n5 extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    private final int f40864a;

    /* renamed from: b, reason: collision with root package name */
    private final int f40865b;

    /* renamed from: c, reason: collision with root package name */
    private ImageView f40866c;

    /* renamed from: d, reason: collision with root package name */
    private ImageView f40867d;

    /* renamed from: e, reason: collision with root package name */
    private RelativeLayout.LayoutParams f40868e;

    /* renamed from: f, reason: collision with root package name */
    private RelativeLayout.LayoutParams f40869f;

    /* renamed from: g, reason: collision with root package name */
    private RelativeLayout f40870g;

    /* renamed from: h, reason: collision with root package name */
    private RelativeLayout.LayoutParams f40871h;

    /* renamed from: i, reason: collision with root package name */
    private int f40872i;

    public n5(Context context) {
        super(context);
        this.f40864a = (int) ua.a(getContext(), 24.0f);
        this.f40865b = (int) ua.a(getContext(), 3.0f);
        f();
    }

    private void f() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.f40868e = layoutParams;
        layoutParams.addRule(13, -1);
        RelativeLayout.LayoutParams layoutParams2 = this.f40868e;
        int i10 = this.f40865b;
        layoutParams2.setMargins(i10, i10, i10, i10);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        this.f40869f = layoutParams3;
        layoutParams3.addRule(13, -1);
        ImageView imageView = new ImageView(getContext());
        this.f40866c = imageView;
        imageView.setImageResource(R.drawable.shake_sdk_palette_color_inner_circle);
        this.f40866c.setLayoutParams(this.f40868e);
        ImageView imageView2 = new ImageView(getContext());
        this.f40867d = imageView2;
        imageView2.setLayoutParams(this.f40869f);
        this.f40867d.setImageResource(R.drawable.shake_sdk_palette_color_outter_circle);
        int i11 = this.f40864a;
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(i11, i11);
        this.f40871h = layoutParams4;
        layoutParams4.addRule(13, -1);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.f40870g = relativeLayout;
        relativeLayout.setLayoutParams(this.f40871h);
        this.f40870g.addView(this.f40867d);
        this.f40870g.addView(this.f40866c);
        addView(this.f40870g);
        d();
        e();
    }

    private void h() {
        ShakeThemeLoader P5 = t7.P();
        if (P5 != null) {
            this.f40866c.setColorFilter(P5.getBackgroundColor(), PorterDuff.Mode.SRC_IN);
        }
        this.f40867d.setColorFilter(this.f40872i, PorterDuff.Mode.SRC_IN);
    }

    public void e() {
        RelativeLayout.LayoutParams layoutParams = this.f40871h;
        layoutParams.width = 0;
        layoutParams.height = 0;
        this.f40870g.setLayoutParams(layoutParams);
    }

    public void g() {
        RelativeLayout.LayoutParams layoutParams = this.f40868e;
        int i10 = this.f40864a;
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f40866c.setLayoutParams(layoutParams);
    }

    public int getColor() {
        return this.f40872i;
    }

    public void setColor(int i10) {
        this.f40872i = i10;
        h();
    }

    public Animator a() {
        ValueAnimator ofInt = ValueAnimator.ofInt(this.f40864a, 0);
        ofInt.setDuration(100L);
        ofInt.addUpdateListener(new G1(this, 1));
        return ofInt;
    }

    public Animator b() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.f40864a);
        ofInt.setDuration(100L);
        ofInt.addUpdateListener(new G1(this, 0));
        return ofInt;
    }

    public Animator c() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.f40864a);
        ofInt.setDuration(100L);
        ofInt.addUpdateListener(new G1(this, 2));
        return ofInt;
    }

    public void d() {
        RelativeLayout.LayoutParams layoutParams = this.f40868e;
        layoutParams.width = 0;
        layoutParams.height = 0;
        this.f40866c.setLayoutParams(layoutParams);
    }
}
