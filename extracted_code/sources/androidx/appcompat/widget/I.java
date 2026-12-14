package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import k.AbstractC3997a;

/* loaded from: classes3.dex */
public final class I extends D {

    /* renamed from: d, reason: collision with root package name */
    public final H f20364d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f20365e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f20366f;

    /* renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f20367g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20368h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f20369i;

    public I(H h6) {
        super(h6);
        this.f20366f = null;
        this.f20367g = null;
        this.f20368h = false;
        this.f20369i = false;
        this.f20364d = h6;
    }

    @Override // androidx.appcompat.widget.D
    public final void a(AttributeSet attributeSet, int i10) {
        super.a(attributeSet, R.attr.seekBarStyle);
        H h6 = this.f20364d;
        Context context = h6.getContext();
        int[] iArr = AbstractC3997a.f50286g;
        com.google.android.gms.auth.api.signin.internal.i J10 = com.google.android.gms.auth.api.signin.internal.i.J(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        R1.W.k(h6, h6.getContext(), iArr, attributeSet, (TypedArray) J10.f28678c, R.attr.seekBarStyle);
        Drawable A9 = J10.A(0);
        if (A9 != null) {
            h6.setThumb(A9);
        }
        Drawable z5 = J10.z(1);
        Drawable drawable = this.f20365e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f20365e = z5;
        if (z5 != null) {
            z5.setCallback(h6);
            z5.setLayoutDirection(h6.getLayoutDirection());
            if (z5.isStateful()) {
                z5.setState(h6.getDrawableState());
            }
            c();
        }
        h6.invalidate();
        if (typedArray.hasValue(3)) {
            this.f20367g = AbstractC1249q0.c(typedArray.getInt(3, -1), this.f20367g);
            this.f20369i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f20366f = J10.x(2);
            this.f20368h = true;
        }
        J10.K();
        c();
    }

    public final void c() {
        Drawable drawable = this.f20365e;
        if (drawable != null) {
            if (this.f20368h || this.f20369i) {
                Drawable mutate = drawable.mutate();
                this.f20365e = mutate;
                if (this.f20368h) {
                    mutate.setTintList(this.f20366f);
                }
                if (this.f20369i) {
                    this.f20365e.setTintMode(this.f20367g);
                }
                if (this.f20365e.isStateful()) {
                    this.f20365e.setState(this.f20364d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f20365e != null) {
            int max = this.f20364d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f20365e.getIntrinsicWidth();
                int intrinsicHeight = this.f20365e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f20365e.setBounds(-i10, -i11, i10, i11);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f20365e.draw(canvas);
                    canvas.translate(width, BitmapDescriptorFactory.HUE_RED);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
