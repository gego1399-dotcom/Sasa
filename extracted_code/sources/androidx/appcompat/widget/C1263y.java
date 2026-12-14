package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import k.AbstractC3997a;

/* renamed from: androidx.appcompat.widget.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1263y {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f20628a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.plugin.platform.y f20629b;

    public C1263y(TextView textView) {
        this.f20628a = textView;
        this.f20629b = new io.flutter.plugin.platform.y(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((Qb.a) this.f20629b.f47495b).q(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f20628a.getContext().obtainStyledAttributes(attributeSet, AbstractC3997a.f50288i, i10, 0);
        try {
            boolean z5 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            d(z5);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void c(boolean z5) {
        ((Qb.a) this.f20629b.f47495b).B(z5);
    }

    public final void d(boolean z5) {
        ((Qb.a) this.f20629b.f47495b).C(z5);
    }
}
