package P6;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class b extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12359a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12360b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f12359a = i10;
        this.f12360b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f12359a) {
            case 1:
                return ((Drawable.ConstantState) this.f12360b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f12359a) {
            case 0:
                return 0;
            default:
                return ((Drawable.ConstantState) this.f12360b).getChangingConfigurations();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f12359a) {
            case 0:
                return new c(this);
            default:
                z4.e eVar = new z4.e(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f12360b).newDrawable();
                eVar.f59002a = newDrawable;
                newDrawable.setCallback(eVar.f59001f);
                return eVar;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f12359a) {
            case 0:
                return new c(this);
            default:
                z4.e eVar = new z4.e(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f12360b).newDrawable(resources);
                eVar.f59002a = newDrawable;
                newDrawable.setCallback(eVar.f59001f);
                return eVar;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f12359a) {
            case 1:
                z4.e eVar = new z4.e(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f12360b).newDrawable(resources, theme);
                eVar.f59002a = newDrawable;
                newDrawable.setCallback(eVar.f59001f);
                return eVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
