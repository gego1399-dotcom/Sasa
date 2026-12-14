package G0;

import A0.AbstractC0073q;
import A0.C0076u;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: G0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0396e {

    /* renamed from: a, reason: collision with root package name */
    public final String f5361a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5362b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5363c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5364d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5365e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5366f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5367g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f5368h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5369i;

    /* renamed from: j, reason: collision with root package name */
    public final C0395d f5370j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5371k;

    public C0396e(String str, float f6, float f10, float f11, float f12, long j10, int i10, boolean z5, int i11) {
        str = (i11 & 1) != 0 ? "" : str;
        long j11 = (i11 & 32) != 0 ? C0076u.f326h : j10;
        int i12 = (i11 & 64) != 0 ? 5 : i10;
        boolean z6 = (i11 & 128) != 0 ? false : z5;
        this.f5361a = str;
        this.f5362b = f6;
        this.f5363c = f10;
        this.f5364d = f11;
        this.f5365e = f12;
        this.f5366f = j11;
        this.f5367g = i12;
        this.f5368h = z6;
        ArrayList arrayList = new ArrayList();
        this.f5369i = arrayList;
        C0395d c0395d = new C0395d(null, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, null, 1023);
        this.f5370j = c0395d;
        arrayList.add(c0395d);
    }

    public static void b(C0396e c0396e, String str, List list) {
        c0396e.a(str, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, list);
    }

    public final void a(String str, float f6, float f10, float f11, float f12, float f13, float f14, float f15, List list) {
        if (this.f5371k) {
            P0.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        this.f5369i.add(new C0395d(str, f6, f10, f11, f12, f13, f14, f15, list, 512));
    }

    public final void c(float f6, float f10, float f11, float f12, float f13, float f14, float f15, int i10, int i11, int i12, AbstractC0073q abstractC0073q, AbstractC0073q abstractC0073q2, String str, List list) {
        if (this.f5371k) {
            P0.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((C0395d) j0.f.d(1, this.f5369i)).f5360j.add(new L(f6, f10, f11, f12, f13, f14, f15, i10, i11, i12, abstractC0073q, abstractC0073q2, str, list));
    }

    public final C0397f e() {
        if (this.f5371k) {
            P0.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (this.f5369i.size() > 1) {
            f();
        }
        C0395d c0395d = this.f5370j;
        C0397f c0397f = new C0397f(this.f5361a, this.f5362b, this.f5363c, this.f5364d, this.f5365e, new I(c0395d.f5351a, c0395d.f5352b, c0395d.f5353c, c0395d.f5354d, c0395d.f5355e, c0395d.f5356f, c0395d.f5357g, c0395d.f5358h, c0395d.f5359i, c0395d.f5360j), this.f5366f, this.f5367g, this.f5368h);
        this.f5371k = true;
        return c0397f;
    }

    public final void f() {
        if (this.f5371k) {
            P0.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList = this.f5369i;
        C0395d c0395d = (C0395d) arrayList.remove(arrayList.size() - 1);
        ((C0395d) j0.f.d(1, arrayList)).f5360j.add(new I(c0395d.f5351a, c0395d.f5352b, c0395d.f5353c, c0395d.f5354d, c0395d.f5355e, c0395d.f5356f, c0395d.f5357g, c0395d.f5358h, c0395d.f5359i, c0395d.f5360j));
    }
}
