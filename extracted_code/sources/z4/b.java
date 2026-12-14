package z4;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class b extends Animatable2.AnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Hc.a f58991a;

    public b(Hc.a aVar) {
        this.f58991a = aVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f58991a.f6320b.f31228o;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        com.google.android.material.checkbox.b bVar = this.f58991a.f6320b;
        ColorStateList colorStateList = bVar.f31228o;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(bVar.f31232s, colorStateList.getDefaultColor()));
        }
    }
}
