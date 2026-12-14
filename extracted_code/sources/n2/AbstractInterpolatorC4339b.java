package n2;

import A.AbstractC0032a;
import android.view.animation.Interpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: n2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractInterpolatorC4339b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f52143a;

    /* renamed from: b, reason: collision with root package name */
    public final float f52144b;

    public AbstractInterpolatorC4339b(float[] fArr) {
        this.f52143a = fArr;
        this.f52144b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float[] fArr = this.f52143a;
        int min = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f10 = this.f52144b;
        float f11 = (f6 - (min * f10)) / f10;
        float f12 = fArr[min];
        return AbstractC0032a.a(fArr[min + 1], f12, f11, f12);
    }
}
