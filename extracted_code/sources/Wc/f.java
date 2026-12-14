package Wc;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class f extends Tc.f {

    /* renamed from: q, reason: collision with root package name */
    public final RectF f17873q;

    public f(Tc.j jVar, RectF rectF) {
        super(jVar);
        this.f17873q = rectF;
    }

    @Override // Tc.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f17875y = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f17873q = fVar.f17873q;
    }
}
