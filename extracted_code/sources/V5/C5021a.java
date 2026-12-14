package v5;

import android.location.Location;
import com.baseflow.geolocator.GeolocatorLocationService;
import mi.AbstractC4307q;
import x5.n;

/* renamed from: v5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5021a implements n, w5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sh.h f56628b;

    public /* synthetic */ C5021a(Sh.h hVar, int i10) {
        this.f56627a = i10;
        this.f56628b = hVar;
    }

    @Override // x5.n
    public void a(Location location) {
        int i10 = this.f56627a;
        Sh.h hVar = this.f56628b;
        switch (i10) {
            case 0:
                int i11 = GeolocatorLocationService.f24289k;
                hVar.success(Qf.b.w(location));
                break;
            default:
                hVar.success(Qf.b.w(location));
                break;
        }
    }

    @Override // w5.a
    public void onError(int i10) {
        int i11 = this.f56627a;
        Sh.h hVar = this.f56628b;
        switch (i11) {
            case 1:
                int i12 = GeolocatorLocationService.f24289k;
                hVar.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
                break;
            default:
                hVar.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
                break;
        }
    }
}
