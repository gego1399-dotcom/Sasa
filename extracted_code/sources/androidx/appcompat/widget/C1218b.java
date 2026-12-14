package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.appcompat.widget.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1218b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final ActionBarContainer f20490a;

    public C1218b(ActionBarContainer actionBarContainer) {
        this.f20490a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f20490a;
        if (actionBarContainer.f20260g) {
            Drawable drawable = actionBarContainer.f20259f;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f20257d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f20258e;
        if (drawable3 == null || !actionBarContainer.f20261h) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f20490a;
        if (actionBarContainer.f20260g) {
            if (actionBarContainer.f20259f != null) {
                actionBarContainer.f20257d.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f20257d;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
