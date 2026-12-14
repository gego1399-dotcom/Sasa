package N6;

import E6.E;
import Y6.m;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class a implements E {

    /* renamed from: a, reason: collision with root package name */
    public final AnimatedImageDrawable f10562a;

    public a(AnimatedImageDrawable animatedImageDrawable) {
        this.f10562a = animatedImageDrawable;
    }

    @Override // E6.E
    public final void b() {
        this.f10562a.stop();
        this.f10562a.clearAnimationCallbacks();
    }

    @Override // E6.E
    public final Class c() {
        return Drawable.class;
    }

    @Override // E6.E
    public final Object get() {
        return this.f10562a;
    }

    @Override // E6.E
    public final int getSize() {
        return m.d(Bitmap.Config.ARGB_8888) * this.f10562a.getIntrinsicHeight() * this.f10562a.getIntrinsicWidth() * 2;
    }
}
