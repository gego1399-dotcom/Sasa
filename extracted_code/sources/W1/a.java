package W1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f17215a;

    /* renamed from: b, reason: collision with root package name */
    public int f17216b;

    /* renamed from: c, reason: collision with root package name */
    public float f17217c;

    /* renamed from: d, reason: collision with root package name */
    public float f17218d;

    /* renamed from: e, reason: collision with root package name */
    public long f17219e;

    /* renamed from: f, reason: collision with root package name */
    public long f17220f;

    /* renamed from: g, reason: collision with root package name */
    public long f17221g;

    /* renamed from: h, reason: collision with root package name */
    public float f17222h;

    /* renamed from: i, reason: collision with root package name */
    public int f17223i;

    public final float a(long j10) {
        if (j10 < this.f17219e) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        long j11 = this.f17221g;
        if (j11 < 0 || j10 < j11) {
            return c.b((j10 - r0) / this.f17215a, BitmapDescriptorFactory.HUE_RED, 1.0f) * 0.5f;
        }
        float f6 = this.f17222h;
        return (c.b((j10 - j11) / this.f17223i, BitmapDescriptorFactory.HUE_RED, 1.0f) * f6) + (1.0f - f6);
    }
}
