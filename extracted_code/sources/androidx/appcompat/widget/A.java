package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import k.AbstractC3997a;

/* loaded from: classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f20242a;

    /* renamed from: b, reason: collision with root package name */
    public Z0 f20243b;

    /* renamed from: c, reason: collision with root package name */
    public int f20244c = 0;

    public A(ImageView imageView) {
        this.f20242a = imageView;
    }

    public final void a() {
        Z0 z02;
        ImageView imageView = this.f20242a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC1249q0.a(drawable);
        }
        if (drawable == null || (z02 = this.f20243b) == null) {
            return;
        }
        C1255u.e(drawable, z02, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int resourceId;
        ImageView imageView = this.f20242a;
        Context context = imageView.getContext();
        int[] iArr = AbstractC3997a.f50285f;
        com.google.android.gms.auth.api.signin.internal.i J10 = com.google.android.gms.auth.api.signin.internal.i.J(context, attributeSet, iArr, i10);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        R1.W.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) J10.f28678c, i10);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = Hf.c.D(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1249q0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(J10.x(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC1249q0.c(typedArray.getInt(3, -1), null));
            }
            J10.K();
        } catch (Throwable th2) {
            J10.K();
            throw th2;
        }
    }
}
