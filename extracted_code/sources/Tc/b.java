package Tc;

import android.graphics.RectF;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f15725a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15726b;

    public b(float f6, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f15725a;
            f6 += ((b) cVar).f15726b;
        }
        this.f15725a = cVar;
        this.f15726b = f6;
    }

    @Override // Tc.c
    public final float a(RectF rectF) {
        return Math.max(BitmapDescriptorFactory.HUE_RED, this.f15725a.a(rectF) + this.f15726b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15725a.equals(bVar.f15725a) && this.f15726b == bVar.f15726b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15725a, Float.valueOf(this.f15726b)});
    }
}
