package Wc;

import R1.W;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: A, reason: collision with root package name */
    public ColorStateList f17922A;

    /* renamed from: B, reason: collision with root package name */
    public Typeface f17923B;

    /* renamed from: a, reason: collision with root package name */
    public final int f17924a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17925b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17926c;

    /* renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f17927d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f17928e;

    /* renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f17929f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f17930g;

    /* renamed from: h, reason: collision with root package name */
    public final TextInputLayout f17931h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f17932i;

    /* renamed from: j, reason: collision with root package name */
    public int f17933j;

    /* renamed from: k, reason: collision with root package name */
    public FrameLayout f17934k;

    /* renamed from: l, reason: collision with root package name */
    public AnimatorSet f17935l;
    public final float m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f17936o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f17937p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17938q;

    /* renamed from: r, reason: collision with root package name */
    public AppCompatTextView f17939r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f17940s;

    /* renamed from: t, reason: collision with root package name */
    public int f17941t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f17942v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f17943w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17944x;

    /* renamed from: y, reason: collision with root package name */
    public AppCompatTextView f17945y;

    /* renamed from: z, reason: collision with root package name */
    public int f17946z;

    public q(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f17930g = context;
        this.f17931h = textInputLayout;
        this.m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f17924a = Ol.d.L(context, R.attr.motionDurationShort4, 217);
        this.f17925b = Ol.d.L(context, R.attr.motionDurationMedium4, 167);
        this.f17926c = Ol.d.L(context, R.attr.motionDurationShort4, 167);
        this.f17927d = Ol.d.M(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC5415a.f59146d);
        LinearInterpolator linearInterpolator = AbstractC5415a.f59143a;
        this.f17928e = Ol.d.M(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f17929f = Ol.d.M(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(AppCompatTextView appCompatTextView, int i10) {
        if (this.f17932i == null && this.f17934k == null) {
            Context context = this.f17930g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f17932i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f17932i;
            TextInputLayout textInputLayout = this.f17931h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f17934k = new FrameLayout(context);
            this.f17932i.addView(this.f17934k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i10 == 0 || i10 == 1) {
            this.f17934k.setVisibility(0);
            this.f17934k.addView(appCompatTextView);
        } else {
            this.f17932i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f17932i.setVisibility(0);
        this.f17933j++;
    }

    public final void b() {
        if (this.f17932i != null) {
            TextInputLayout textInputLayout = this.f17931h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f17930g;
                boolean V10 = kotlin.jvm.internal.j.V(context);
                LinearLayout linearLayout = this.f17932i;
                WeakHashMap weakHashMap = W.f13115a;
                int paddingStart = editText.getPaddingStart();
                if (V10) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (V10) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (V10) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f17935l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z5, AppCompatTextView appCompatTextView, int i10, int i11, int i12) {
        if (appCompatTextView == null || !z5) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            boolean z6 = i12 == i10;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, z6 ? 1.0f : 0.0f);
            int i13 = this.f17926c;
            ofFloat.setDuration(z6 ? this.f17925b : i13);
            ofFloat.setInterpolator(z6 ? this.f17928e : this.f17929f);
            if (i10 == i12 && i11 != 0) {
                ofFloat.setStartDelay(i13);
            }
            arrayList.add(ofFloat);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.m, BitmapDescriptorFactory.HUE_RED);
            ofFloat2.setDuration(this.f17924a);
            ofFloat2.setInterpolator(this.f17927d);
            ofFloat2.setStartDelay(i13);
            arrayList.add(ofFloat2);
        }
    }

    public final TextView e(int i10) {
        if (i10 == 1) {
            return this.f17939r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f17945y;
    }

    public final void f() {
        this.f17937p = null;
        c();
        if (this.n == 1) {
            if (!this.f17944x || TextUtils.isEmpty(this.f17943w)) {
                this.f17936o = 0;
            } else {
                this.f17936o = 2;
            }
        }
        i(this.n, this.f17936o, h(this.f17939r, ""));
    }

    public final void g(AppCompatTextView appCompatTextView, int i10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f17932i;
        if (linearLayout == null) {
            return;
        }
        if ((i10 == 0 || i10 == 1) && (frameLayout = this.f17934k) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i11 = this.f17933j - 1;
        this.f17933j = i11;
        LinearLayout linearLayout2 = this.f17932i;
        if (i11 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = W.f13115a;
        TextInputLayout textInputLayout = this.f17931h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f17936o == this.n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i10, int i11, boolean z5) {
        TextView e10;
        TextView e11;
        q qVar = this;
        if (i10 == i11) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            qVar.f17935l = animatorSet;
            ArrayList arrayList = new ArrayList();
            qVar.d(arrayList, qVar.f17944x, qVar.f17945y, 2, i10, i11);
            qVar.d(arrayList, qVar.f17938q, qVar.f17939r, 1, i10, i11);
            int size = arrayList.size();
            long j10 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Animator animator = (Animator) arrayList.get(i12);
                j10 = Math.max(j10, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
            ofInt.setDuration(j10);
            arrayList.add(0, ofInt);
            animatorSet.playTogether(arrayList);
            o oVar = new o(this, i11, e(i10), i10, qVar.e(i11));
            qVar = this;
            animatorSet.addListener(oVar);
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (e11 = qVar.e(i11)) != null) {
                e11.setVisibility(0);
                e11.setAlpha(1.0f);
            }
            if (i10 != 0 && (e10 = e(i10)) != null) {
                e10.setVisibility(4);
                if (i10 == 1) {
                    e10.setText((CharSequence) null);
                }
            }
            qVar.n = i11;
        }
        TextInputLayout textInputLayout = qVar.f17931h;
        textInputLayout.r();
        textInputLayout.u(z5, false);
        textInputLayout.x();
    }
}
