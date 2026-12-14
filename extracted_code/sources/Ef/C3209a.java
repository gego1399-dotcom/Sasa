package ef;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: ef.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3209a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f44078a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f44079b;

    /* renamed from: c, reason: collision with root package name */
    public int f44080c = -1;

    public C3209a(Context context) {
        this.f44079b = context.getDrawable(2131230851);
        this.f44078a = context.getDrawable(2131230852);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f44079b.draw(canvas);
        canvas.drawColor(this.f44080c, PorterDuff.Mode.SRC_IN);
        this.f44078a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f44079b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i10, int i11, int i12, int i13) {
        this.f44079b.setBounds(i10, i11, i12, i13);
        this.f44078a.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        this.f44079b.setBounds(rect);
        this.f44078a.setBounds(rect);
    }
}
