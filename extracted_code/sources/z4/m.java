package z4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class m extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public int f59040a;

    /* renamed from: b, reason: collision with root package name */
    public l f59041b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f59042c;

    /* renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f59043d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f59044e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f59045f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f59046g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f59047h;

    /* renamed from: i, reason: collision with root package name */
    public int f59048i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f59049j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f59050k;

    /* renamed from: l, reason: collision with root package name */
    public Paint f59051l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f59040a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new o(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new o(this);
    }
}
