package Pc;

import android.R;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.E;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class a extends E {

    /* renamed from: g, reason: collision with root package name */
    public static final int[][] f12437g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f12438e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12439f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f12438e == null) {
            int z5 = AbstractC5192a.z(this, com.talabat.R.attr.colorControlActivated);
            int z6 = AbstractC5192a.z(this, com.talabat.R.attr.colorOnSurface);
            int z10 = AbstractC5192a.z(this, com.talabat.R.attr.colorSurface);
            this.f12438e = new ColorStateList(f12437g, new int[]{AbstractC5192a.I(1.0f, z10, z5), AbstractC5192a.I(0.54f, z10, z6), AbstractC5192a.I(0.38f, z10, z6), AbstractC5192a.I(0.38f, z10, z6)});
        }
        return this.f12438e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f12439f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f12439f = z5;
        if (z5) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
