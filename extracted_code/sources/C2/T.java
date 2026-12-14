package C2;

import P.C0655c;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2312a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2313b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2314c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2315d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2316e;

    public T(BluetoothManager bluetoothManager) {
        this.f2314c = bluetoothManager;
        Looper myLooper = Looper.myLooper();
        Intrinsics.checkNotNull(myLooper);
        this.f2315d = new Handler(myLooper);
        this.f2316e = new LinkedList();
    }

    public void a(final boolean z5, final boolean z6) {
        K k10 = (K) this.f2315d;
        if (z5 && z6) {
            k10.c(new Runnable() { // from class: C2.Q
                @Override // java.lang.Runnable
                public final void run() {
                    Ae.d.g((Ae.d) T.this.f2314c, z5, z6);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        K k11 = (K) this.f2316e;
        k11.f2281a.postDelayed(new A2.j(4, this, atomicBoolean), 1000L);
        k10.c(new Runnable() { // from class: C2.S
            @Override // java.lang.Runnable
            public final void run() {
                T t9 = T.this;
                t9.getClass();
                atomicBoolean.set(false);
                Ae.d.g((Ae.d) t9.f2314c, z5, z6);
            }
        });
    }

    public void b(boolean z5) {
        if (this.f2313b == z5) {
            return;
        }
        this.f2313b = z5;
        if (this.f2312a) {
            a(true, z5);
        }
    }

    public void c(List filters, ScanSettings settings, ScanCallback callback) {
        Intrinsics.d(filters, "filters");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(callback, "callback");
        long currentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = (LinkedList) this.f2316e;
        CollectionsKt.k0(linkedList, new C0655c(currentTimeMillis, 8));
        if (linkedList.size() < 5) {
            this.f2312a = false;
            linkedList.addLast(Long.valueOf(currentTimeMillis));
            try {
                BluetoothLeScanner bluetoothLeScanner = ((BluetoothManager) this.f2314c).getAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.startScan((List<ScanFilter>) filters, settings, callback);
                }
                this.f2313b = true;
                return;
            } catch (Exception e10) {
                Log.e("UniversalBlePlugin", "Failed to start Scan : " + e10);
                this.f2313b = false;
                return;
            }
        }
        if (this.f2312a) {
            Log.e("UniversalBlePlugin", "startScan: too frequent, awaiting scan..");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            callback.onScanFailed(6);
        }
        this.f2312a = true;
        long longValue = ((((Number) CollectionsKt.J(linkedList)).longValue() + 30000) - currentTimeMillis) + 2000;
        Log.e("UniversalBlePlugin", "startScan: too frequent, schedule auto-start after " + longValue + " ms " + linkedList);
        ((Handler) this.f2315d).postDelayed(new La.e(this, filters, settings, callback, 17), longValue);
    }

    public T(Context context, Looper looper, I i10) {
        this.f2314c = new Ae.d(context.getApplicationContext(), 1);
        this.f2315d = i10.a(looper, null);
        this.f2316e = i10.a(Looper.getMainLooper(), null);
    }

    public T(Context context, String str, Hh.H callback, boolean z5, boolean z6) {
        Intrinsics.d(context, "context");
        Intrinsics.d(callback, "callback");
        this.f2314c = context;
        this.f2315d = str;
        this.f2316e = callback;
        this.f2312a = z5;
        this.f2313b = z6;
    }
}
