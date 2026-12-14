package Fc;

import R1.W;
import Rj.J;
import Tc.g;
import Tc.i;
import Tc.j;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.WeakHashMap;
import yc.AbstractC5339a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: y, reason: collision with root package name */
    public static final double f5114y = Math.cos(Math.toRadians(45.0d));

    /* renamed from: z, reason: collision with root package name */
    public static final ColorDrawable f5115z;

    /* renamed from: a, reason: collision with root package name */
    public final MaterialCardView f5116a;

    /* renamed from: c, reason: collision with root package name */
    public final g f5118c;

    /* renamed from: d, reason: collision with root package name */
    public final g f5119d;

    /* renamed from: e, reason: collision with root package name */
    public int f5120e;

    /* renamed from: f, reason: collision with root package name */
    public int f5121f;

    /* renamed from: g, reason: collision with root package name */
    public int f5122g;

    /* renamed from: h, reason: collision with root package name */
    public int f5123h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f5124i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f5125j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f5126k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f5127l;
    public j m;
    public ColorStateList n;

    /* renamed from: o, reason: collision with root package name */
    public RippleDrawable f5128o;

    /* renamed from: p, reason: collision with root package name */
    public LayerDrawable f5129p;

    /* renamed from: q, reason: collision with root package name */
    public g f5130q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5132s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f5133t;
    public final TimeInterpolator u;

    /* renamed from: v, reason: collision with root package name */
    public final int f5134v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5135w;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f5117b = new Rect();

    /* renamed from: r, reason: collision with root package name */
    public boolean f5131r = false;

    /* renamed from: x, reason: collision with root package name */
    public float f5136x = BitmapDescriptorFactory.HUE_RED;

    static {
        f5115z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public d(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f5116a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, i11);
        this.f5118c = gVar;
        gVar.i(materialCardView.getContext());
        gVar.m();
        Dl.c e10 = gVar.f15743a.f15728a.e();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, AbstractC5339a.f58497d, i10, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            float dimension = obtainStyledAttributes.getDimension(3, BitmapDescriptorFactory.HUE_RED);
            e10.f3587e = new Tc.a(dimension);
            e10.f3588f = new Tc.a(dimension);
            e10.f3589g = new Tc.a(dimension);
            e10.f3590h = new Tc.a(dimension);
        }
        this.f5119d = new g();
        h(e10.a());
        this.u = Ol.d.M(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC5415a.f59143a);
        this.f5134v = Ol.d.L(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.f5135w = Ol.d.L(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    public static float b(J j10, float f6) {
        return j10 instanceof i ? (float) ((1.0d - f5114y) * f6) : j10 instanceof Tc.d ? f6 / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    public final float a() {
        J j10 = this.m.f15764a;
        g gVar = this.f5118c;
        return Math.max(Math.max(b(j10, gVar.g()), b(this.m.f15765b, gVar.f15743a.f15728a.f15769f.a(gVar.f()))), Math.max(b(this.m.f15766c, gVar.f15743a.f15728a.f15770g.a(gVar.f())), b(this.m.f15767d, gVar.f15743a.f15728a.f15771h.a(gVar.f()))));
    }

    public final LayerDrawable c() {
        if (this.f5128o == null) {
            int[] iArr = Rc.a.f13927a;
            this.f5130q = new g(this.m);
            this.f5128o = new RippleDrawable(this.f5126k, null, this.f5130q);
        }
        if (this.f5129p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f5128o, this.f5119d, this.f5125j});
            this.f5129p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f5129p;
    }

    public final c d(Drawable drawable) {
        int i10;
        int i11;
        MaterialCardView materialCardView = this.f5116a;
        if (materialCardView.getUseCompatPadding()) {
            float maxCardElevation = materialCardView.getMaxCardElevation() * 1.5f;
            boolean i12 = i();
            float f6 = BitmapDescriptorFactory.HUE_RED;
            int ceil = (int) Math.ceil(maxCardElevation + (i12 ? a() : 0.0f));
            float maxCardElevation2 = materialCardView.getMaxCardElevation();
            if (i()) {
                f6 = a();
            }
            i10 = (int) Math.ceil(maxCardElevation2 + f6);
            i11 = ceil;
        } else {
            i10 = 0;
            i11 = 0;
        }
        return new c(drawable, i10, i11, i10, i11);
    }

    public final void e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (this.f5129p != null) {
            MaterialCardView materialCardView = this.f5116a;
            if (materialCardView.getUseCompatPadding()) {
                float maxCardElevation = materialCardView.getMaxCardElevation() * 1.5f;
                boolean i16 = i();
                float f6 = BitmapDescriptorFactory.HUE_RED;
                i12 = (int) Math.ceil((maxCardElevation + (i16 ? a() : 0.0f)) * 2.0f);
                float maxCardElevation2 = materialCardView.getMaxCardElevation();
                if (i()) {
                    f6 = a();
                }
                i13 = (int) Math.ceil((maxCardElevation2 + f6) * 2.0f);
            } else {
                i12 = 0;
                i13 = 0;
            }
            int i17 = this.f5122g;
            int i18 = (i17 & 8388613) == 8388613 ? ((i10 - this.f5120e) - this.f5121f) - i13 : this.f5120e;
            int i19 = (i17 & 80) == 80 ? this.f5120e : ((i11 - this.f5120e) - this.f5121f) - i12;
            int i20 = (i17 & 8388613) == 8388613 ? this.f5120e : ((i10 - this.f5120e) - this.f5121f) - i13;
            int i21 = (i17 & 80) == 80 ? ((i11 - this.f5120e) - this.f5121f) - i12 : this.f5120e;
            WeakHashMap weakHashMap = W.f13115a;
            if (materialCardView.getLayoutDirection() == 1) {
                i15 = i20;
                i14 = i18;
            } else {
                i14 = i20;
                i15 = i18;
            }
            this.f5129p.setLayerInset(2, i15, i21, i14, i19);
        }
    }

    public final void f(boolean z5, boolean z6) {
        Drawable drawable = this.f5125j;
        if (drawable != null) {
            float f6 = BitmapDescriptorFactory.HUE_RED;
            if (!z6) {
                drawable.setAlpha(z5 ? 255 : 0);
                if (z5) {
                    f6 = 1.0f;
                }
                this.f5136x = f6;
                return;
            }
            if (z5) {
                f6 = 1.0f;
            }
            float f10 = z5 ? 1.0f - this.f5136x : this.f5136x;
            ValueAnimator valueAnimator = this.f5133t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f5133t = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f5136x, f6);
            this.f5133t = ofFloat;
            ofFloat.addUpdateListener(new b(0, this));
            this.f5133t.setInterpolator(this.u);
            this.f5133t.setDuration((long) ((z5 ? this.f5134v : this.f5135w) * f10));
            this.f5133t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f5125j = mutate;
            mutate.setTintList(this.f5127l);
            f(this.f5116a.isChecked(), false);
        } else {
            this.f5125j = f5115z;
        }
        LayerDrawable layerDrawable = this.f5129p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f5125j);
        }
    }

    public final void h(j jVar) {
        this.m = jVar;
        g gVar = this.f5118c;
        gVar.setShapeAppearanceModel(jVar);
        gVar.f15762w = !gVar.f15743a.f15728a.d(gVar.f());
        g gVar2 = this.f5119d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(jVar);
        }
        g gVar3 = this.f5130q;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(jVar);
        }
    }

    public final boolean i() {
        MaterialCardView materialCardView = this.f5116a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        g gVar = this.f5118c;
        return gVar.f15743a.f15728a.d(gVar.f()) && materialCardView.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.f5116a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.f5124i;
        Drawable c2 = j() ? c() : this.f5119d;
        this.f5124i = c2;
        if (drawable != c2) {
            MaterialCardView materialCardView = this.f5116a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(c2);
            } else {
                materialCardView.setForeground(d(c2));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r1.f15743a.f15728a.d(r1.f()) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            r6 = this;
            com.google.android.material.card.MaterialCardView r0 = r6.f5116a
            boolean r1 = r0.getPreventCornerOverlap()
            r2 = 0
            if (r1 == 0) goto L1a
            Tc.g r1 = r6.f5118c
            Tc.f r3 = r1.f15743a
            Tc.j r3 = r3.f15728a
            android.graphics.RectF r1 = r1.f()
            boolean r1 = r3.d(r1)
            if (r1 != 0) goto L1a
            goto L20
        L1a:
            boolean r1 = r6.i()
            if (r1 == 0) goto L25
        L20:
            float r1 = r6.a()
            goto L26
        L25:
            r1 = r2
        L26:
            boolean r3 = r0.getPreventCornerOverlap()
            if (r3 == 0) goto L3e
            boolean r3 = r0.getUseCompatPadding()
            if (r3 == 0) goto L3e
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = Fc.d.f5114y
            double r2 = r2 - r4
            float r4 = r0.getCardViewRadius()
            double r4 = (double) r4
            double r2 = r2 * r4
            float r2 = (float) r2
        L3e:
            float r1 = r1 - r2
            int r1 = (int) r1
            android.graphics.Rect r2 = r6.f5117b
            int r3 = r2.left
            int r3 = r3 + r1
            int r4 = r2.top
            int r4 = r4 + r1
            int r5 = r2.right
            int r5 = r5 + r1
            int r2 = r2.bottom
            int r2 = r2 + r1
            r0.setAncestorContentPadding(r3, r4, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Fc.d.l():void");
    }

    public final void m() {
        boolean z5 = this.f5131r;
        MaterialCardView materialCardView = this.f5116a;
        if (!z5) {
            materialCardView.setBackgroundInternal(d(this.f5118c));
        }
        materialCardView.setForeground(d(this.f5124i));
    }
}
