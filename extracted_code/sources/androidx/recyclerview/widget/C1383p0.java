package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: androidx.recyclerview.widget.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1383p0 extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public G0 f22294a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f22295b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f22296c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22297d;

    public C1383p0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22295b = new Rect();
        this.f22296c = true;
        this.f22297d = false;
    }

    public C1383p0(int i10, int i11) {
        super(i10, i11);
        this.f22295b = new Rect();
        this.f22296c = true;
        this.f22297d = false;
    }

    public C1383p0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f22295b = new Rect();
        this.f22296c = true;
        this.f22297d = false;
    }

    public C1383p0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f22295b = new Rect();
        this.f22296c = true;
        this.f22297d = false;
    }

    public C1383p0(C1383p0 c1383p0) {
        super((ViewGroup.LayoutParams) c1383p0);
        this.f22295b = new Rect();
        this.f22296c = true;
        this.f22297d = false;
    }
}
