package com.baseflow.geolocator;

import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import ud.C4922b;
import v5.BinderC5022b;
import x5.C5186b;
import x5.e;
import x5.g;

/* loaded from: classes.dex */
public class GeolocatorLocationService extends Service {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f24289k = 0;

    /* renamed from: g, reason: collision with root package name */
    public g f24296g;

    /* renamed from: a, reason: collision with root package name */
    public final BinderC5022b f24290a = new BinderC5022b(this);

    /* renamed from: b, reason: collision with root package name */
    public boolean f24291b = false;

    /* renamed from: c, reason: collision with root package name */
    public int f24292c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f24293d = 0;

    /* renamed from: e, reason: collision with root package name */
    public Activity f24294e = null;

    /* renamed from: f, reason: collision with root package name */
    public e f24295f = null;

    /* renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f24297h = null;

    /* renamed from: i, reason: collision with root package name */
    public WifiManager.WifiLock f24298i = null;

    /* renamed from: j, reason: collision with root package name */
    public C4922b f24299j = null;

    public final void a(C5186b c5186b) {
        WifiManager wifiManager;
        PowerManager powerManager;
        b();
        if (c5186b.f() && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f24297h = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            this.f24297h.acquire();
        }
        if (!c5186b.g() || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(Build.VERSION.SDK_INT < 29 ? 3 : 4, "GeolocatorLocationService:WifiLock");
        this.f24298i = createWifiLock;
        createWifiLock.setReferenceCounted(false);
        this.f24298i.acquire();
    }

    public final void b() {
        PowerManager.WakeLock wakeLock = this.f24297h;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f24297h.release();
            this.f24297h = null;
        }
        WifiManager.WifiLock wifiLock = this.f24298i;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f24298i.release();
        this.f24298i = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f24290a;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        e eVar;
        this.f24293d--;
        g gVar = this.f24296g;
        if (gVar != null && (eVar = this.f24295f) != null) {
            eVar.f57414a.remove(gVar);
            gVar.f();
        }
        if (this.f24291b) {
            stopForeground(1);
            b();
            this.f24291b = false;
            this.f24299j = null;
        }
        this.f24295f = null;
        this.f24299j = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        return 1;
    }
}
