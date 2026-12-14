package Wc;

import Na.Q;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class d extends n {

    /* renamed from: e, reason: collision with root package name */
    public final int f17864e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17865f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f17866g;

    /* renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f17867h;

    /* renamed from: i, reason: collision with root package name */
    public EditText f17868i;

    /* renamed from: j, reason: collision with root package name */
    public final Q f17869j;

    /* renamed from: k, reason: collision with root package name */
    public final a f17870k;

    /* renamed from: l, reason: collision with root package name */
    public AnimatorSet f17871l;
    public ValueAnimator m;

    public d(m mVar) {
        super(mVar);
        this.f17869j = new Q(2, this);
        this.f17870k = new a(0, this);
        this.f17864e = Ol.d.L(mVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f17865f = Ol.d.L(mVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f17866g = Ol.d.M(mVar.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC5415a.f59143a);
        this.f17867h = Ol.d.M(mVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59146d);
    }

    @Override // Wc.n
    public final void a() {
        if (this.f17913b.f17906p != null) {
            return;
        }
        s(t());
    }

    @Override // Wc.n
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // Wc.n
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // Wc.n
    public final View.OnFocusChangeListener e() {
        return this.f17870k;
    }

    @Override // Wc.n
    public final View.OnClickListener f() {
        return this.f17869j;
    }

    @Override // Wc.n
    public final View.OnFocusChangeListener g() {
        return this.f17870k;
    }

    @Override // Wc.n
    public final void l(EditText editText) {
        this.f17868i = editText;
        this.f17912a.setEndIconVisible(t());
    }

    @Override // Wc.n
    public final void o(boolean z5) {
        if (this.f17913b.f17906p == null) {
            return;
        }
        s(z5);
    }

    @Override // Wc.n
    public final void q() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f17867h);
        ofFloat.setDuration(this.f17865f);
        final int i10 = 1;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Wc.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f17861b;

            {
                this.f17861b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i10) {
                    case 0:
                        d dVar = this.f17861b;
                        dVar.getClass();
                        dVar.f17915d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f17861b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f17915d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        TimeInterpolator timeInterpolator = this.f17866g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i11 = this.f17864e;
        ofFloat2.setDuration(i11);
        final int i12 = 0;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Wc.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f17861b;

            {
                this.f17861b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i12) {
                    case 0:
                        d dVar = this.f17861b;
                        dVar.getClass();
                        dVar.f17915d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f17861b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f17915d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17871l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f17871l.addListener(new c(this, i12));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i11);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Wc.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f17861b;

            {
                this.f17861b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i12) {
                    case 0:
                        d dVar = this.f17861b;
                        dVar.getClass();
                        dVar.f17915d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f17861b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f17915d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        this.m = ofFloat3;
        ofFloat3.addListener(new c(this, i10));
    }

    @Override // Wc.n
    public final void r() {
        EditText editText = this.f17868i;
        if (editText != null) {
            editText.post(new A2.b(25, this));
        }
    }

    public final void s(boolean z5) {
        boolean z6 = this.f17913b.d() == z5;
        if (z5 && !this.f17871l.isRunning()) {
            this.m.cancel();
            this.f17871l.start();
            if (z6) {
                this.f17871l.end();
                return;
            }
            return;
        }
        if (z5) {
            return;
        }
        this.f17871l.cancel();
        this.m.start();
        if (z6) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.f17868i;
        if (editText != null) {
            return (editText.hasFocus() || this.f17915d.hasFocus()) && this.f17868i.getText().length() > 0;
        }
        return false;
    }
}
