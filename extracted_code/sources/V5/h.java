package v5;

import Sh.i;
import Sh.j;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import y5.C5323a;

/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final C5323a f56655a;

    /* renamed from: b, reason: collision with root package name */
    public j f56656b;

    /* renamed from: c, reason: collision with root package name */
    public Context f56657c;

    /* renamed from: d, reason: collision with root package name */
    public Activity f56658d;

    /* renamed from: e, reason: collision with root package name */
    public GeolocatorLocationService f56659e;

    /* renamed from: f, reason: collision with root package name */
    public final x5.e f56660f;

    /* renamed from: g, reason: collision with root package name */
    public x5.g f56661g;

    public h(C5323a c5323a, x5.e eVar) {
        this.f56655a = c5323a;
        this.f56660f = eVar;
    }

    public final void a(boolean z5) {
        x5.e eVar;
        x5.e eVar2;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = this.f56659e;
        if (geolocatorLocationService == null || (!z5 ? geolocatorLocationService.f24292c == 0 : geolocatorLocationService.f24293d == 1)) {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            geolocatorLocationService.f24293d--;
            x5.g gVar = geolocatorLocationService.f24296g;
            if (gVar != null && (eVar2 = geolocatorLocationService.f24295f) != null) {
                eVar2.f57414a.remove(gVar);
                gVar.f();
            }
            GeolocatorLocationService geolocatorLocationService2 = this.f56659e;
            if (geolocatorLocationService2.f24291b) {
                geolocatorLocationService2.stopForeground(1);
                geolocatorLocationService2.b();
                geolocatorLocationService2.f24291b = false;
                geolocatorLocationService2.f24299j = null;
            }
        }
        x5.g gVar2 = this.f56661g;
        if (gVar2 == null || (eVar = this.f56660f) == null) {
            return;
        }
        eVar.f57414a.remove(gVar2);
        gVar2.f();
        this.f56661g = null;
    }

    public final void b() {
        if (this.f56656b == null) {
            return;
        }
        a(false);
        this.f56656b.a(null);
        this.f56656b = null;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        a(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[Catch: b -> 0x012d, TRY_LEAVE, TryCatch #0 {b -> 0x012d, blocks: (B:3:0x0002, B:9:0x001a), top: B:2:0x0002 }] */
    @Override // Sh.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onListen(java.lang.Object r9, Sh.g r10) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v5.h.onListen(java.lang.Object, Sh.g):void");
    }
}
