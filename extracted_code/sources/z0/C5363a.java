package z0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.AbstractC4635g;

/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5363a {

    /* renamed from: a, reason: collision with root package name */
    public float f58654a = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: b, reason: collision with root package name */
    public float f58655b = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: c, reason: collision with root package name */
    public float f58656c = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: d, reason: collision with root package name */
    public float f58657d = BitmapDescriptorFactory.HUE_RED;

    public final void a(float f6, float f10, float f11, float f12) {
        this.f58654a = Math.max(f6, this.f58654a);
        this.f58655b = Math.max(f10, this.f58655b);
        this.f58656c = Math.min(f11, this.f58656c);
        this.f58657d = Math.min(f12, this.f58657d);
    }

    public final boolean b() {
        return (this.f58654a >= this.f58656c) | (this.f58655b >= this.f58657d);
    }

    public final String toString() {
        return "MutableRect(" + AbstractC4635g.e(this.f58654a) + ", " + AbstractC4635g.e(this.f58655b) + ", " + AbstractC4635g.e(this.f58656c) + ", " + AbstractC4635g.e(this.f58657d) + ')';
    }
}
