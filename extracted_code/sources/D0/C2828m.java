package d0;

import A0.C0076u;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* renamed from: d0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2828m extends RippleDrawable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f41576a;

    /* renamed from: b, reason: collision with root package name */
    public C0076u f41577b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f41578c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f41579d;

    public C2828m(boolean z5) {
        super(ColorStateList.valueOf(-16777216), null, z5 ? new ColorDrawable(-1) : null);
        this.f41576a = z5;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f41576a) {
            this.f41579d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f41579d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f41579d;
    }
}
