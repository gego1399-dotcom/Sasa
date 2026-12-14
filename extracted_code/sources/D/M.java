package D;

import android.content.Context;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.AbstractC4629a;

/* loaded from: classes3.dex */
public final class M extends EdgeEffect {

    /* renamed from: a, reason: collision with root package name */
    public final float f2843a;

    /* renamed from: b, reason: collision with root package name */
    public float f2844b;

    public M(Context context) {
        super(context);
        this.f2843a = AbstractC4629a.a(context).f54246a * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i10) {
        this.f2844b = BitmapDescriptorFactory.HUE_RED;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f6, float f10) {
        this.f2844b = BitmapDescriptorFactory.HUE_RED;
        super.onPull(f6, f10);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f2844b = BitmapDescriptorFactory.HUE_RED;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f6) {
        this.f2844b = BitmapDescriptorFactory.HUE_RED;
        super.onPull(f6);
    }
}
