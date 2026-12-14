package ug;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h0 implements X {

    /* renamed from: b, reason: collision with root package name */
    public final Context f55667b;

    /* renamed from: c, reason: collision with root package name */
    public final BluetoothManager f55668c;

    /* renamed from: d, reason: collision with root package name */
    public Activity f55669d;

    /* renamed from: e, reason: collision with root package name */
    public final U f55670e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f55671f;

    /* renamed from: g, reason: collision with root package name */
    public BluetoothLeAdvertiser f55672g;

    /* renamed from: h, reason: collision with root package name */
    public BluetoothGattServer f55673h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f55674i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f55675j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f55676k;

    /* renamed from: l, reason: collision with root package name */
    public EnumC4949v f55677l;
    public String m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f55678o;

    /* renamed from: p, reason: collision with root package name */
    public final C4927a0 f55679p;

    /* renamed from: q, reason: collision with root package name */
    public final g0 f55680q;

    public h0(Context applicationContext, BluetoothManager bluetoothManager, Sh.f messenger) {
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(bluetoothManager, "bluetoothManager");
        Intrinsics.d(messenger, "messenger");
        this.f55667b = applicationContext;
        this.f55668c = bluetoothManager;
        this.f55670e = new U(messenger);
        this.f55671f = new Handler(applicationContext.getMainLooper());
        this.f55674i = new HashMap();
        this.f55675j = new HashMap();
        this.f55676k = new byte[0];
        this.f55677l = EnumC4949v.f55775c;
        this.f55679p = new C4927a0(this);
        this.f55680q = new g0(this);
    }

    public static final void a(h0 h0Var, BluetoothDevice bluetoothDevice, int i10, int i11) {
        List emptyList;
        Log.e("UniversalBlePeripheral", "onConnectionStateChange: " + i10 + " -> " + i11);
        h0Var.f55671f.post(new e.l(h0Var, bluetoothDevice, i11, 5));
        if (i11 == 0) {
            String address = bluetoothDevice.getAddress();
            synchronized (Y.d()) {
                try {
                    Set set = (Set) Y.d().get(address);
                    if (set != null) {
                        emptyList = CollectionsKt.G0(set);
                        if (emptyList == null) {
                        }
                        Y.d().remove(address);
                    }
                    emptyList = CollectionsKt.emptyList();
                    Y.d().remove(address);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator it = emptyList.iterator();
            while (it.hasNext()) {
                h0Var.f55671f.post(new La.e((Object) h0Var, (Object) address, it.next(), (Object) bluetoothDevice, 18));
            }
        }
    }

    public final void b() {
        BluetoothManager bluetoothManager = this.f55668c;
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        if (adapter == null) {
            throw new UnsupportedOperationException("Bluetooth is not available.");
        }
        if (this.f55672g == null || this.f55673h == null) {
            BluetoothLeAdvertiser bluetoothLeAdvertiser = adapter.getBluetoothLeAdvertiser();
            if (bluetoothLeAdvertiser == null) {
                throw new UnsupportedOperationException("Bluetooth LE Advertising not supported on this device.");
            }
            this.f55672g = bluetoothLeAdvertiser;
            BluetoothGattServer openGattServer = bluetoothManager.openGattServer(this.f55667b, this.f55680q);
            if (openGattServer == null) {
                throw new UnsupportedOperationException("gattServer is null, check Bluetooth is ON.");
            }
            this.f55673h = openGattServer;
        }
    }

    public final List c() {
        Object m66constructorimpl;
        int collectionSizeOrDefault;
        try {
            Result.Companion companion = Result.INSTANCE;
            List<BluetoothGattService> services = f().getServices();
            Intrinsics.c(services, "getServices(...)");
            List<BluetoothGattService> list = services;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BluetoothGattService) it.next()).getUuid().toString());
            }
            m66constructorimpl = Result.m66constructorimpl(arrayList);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        List emptyList = CollectionsKt.emptyList();
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = emptyList;
        }
        return (List) m66constructorimpl;
    }

    public final ArrayList d(String str) {
        ArrayList arrayList;
        int collectionSizeOrDefault;
        synchronized (Y.d()) {
            try {
                Set entrySet = Y.d().entrySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : entrySet) {
                    Set set = (Set) ((Map.Entry) obj).getValue();
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (kotlin.text.p.e1((String) it.next(), str, true)) {
                                arrayList2.add(obj);
                                break;
                            }
                        }
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
                arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it2.next()).getKey());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public final boolean e() {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        Context context = this.f55667b;
        return (F1.b.c(context, "android.permission.BLUETOOTH_ADVERTISE") == 0) && (F1.b.c(context, "android.permission.BLUETOOTH_CONNECT") == 0);
    }

    public final BluetoothGattServer f() {
        b();
        BluetoothGattServer bluetoothGattServer = this.f55673h;
        if (bluetoothGattServer != null) {
            return bluetoothGattServer;
        }
        throw new IllegalStateException("GATT server not available.");
    }

    public final void g() {
        BluetoothAdapter adapter;
        if (this.n && (adapter = this.f55668c.getAdapter()) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                adapter.setName(this.m);
                Result.m66constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            this.n = false;
            this.m = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.util.List r8, java.lang.String r9, java.lang.Long r10, ug.y0 r11, ug.C4925A r12) {
        /*
            r7 = this;
            boolean r0 = r7.e()
            java.lang.String r2 = "Bluetooth permission not granted"
            ug.U r3 = r7.f55670e
            if (r0 == 0) goto L94
            android.bluetooth.BluetoothManager r0 = r7.f55668c     // Catch: java.lang.SecurityException -> L84
            java.util.concurrent.ConcurrentHashMap r4 = ug.S.f55594a     // Catch: java.lang.SecurityException -> L84
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r0, r4)     // Catch: java.lang.SecurityException -> L84
            android.bluetooth.BluetoothAdapter r0 = r0.getAdapter()     // Catch: java.lang.SecurityException -> L84
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L23
            boolean r0 = r0.isEnabled()     // Catch: java.lang.SecurityException -> L84
            if (r0 != r4) goto L23
            r0 = r4
            goto L24
        L23:
            r0 = r5
        L24:
            if (r0 != 0) goto L5f
            ug.v r0 = ug.EnumC4949v.f55779g
            r7.f55677l = r0
            mi.K0 r2 = new mi.K0
            r6 = 20
            r2.<init>(r6)
            java.lang.String r6 = "Bluetooth is not enabled"
            r3.a(r0, r6, r2)
            android.app.Activity r0 = r7.f55669d
            if (r0 == 0) goto L59
            boolean r2 = r7.f55678o
            if (r2 == 0) goto L3f
            goto L59
        L3f:
            r7.f55678o = r4
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L4f
            java.lang.String r3 = "android.bluetooth.adapter.action.REQUEST_ENABLE"
            r2.<init>(r3)     // Catch: java.lang.Exception -> L4f
            r3 = 2342717(0x23bf3d, float:3.282846E-39)
            r0.startActivityForResult(r2, r3)     // Catch: java.lang.Exception -> L4f
            goto L59
        L4f:
            r0 = move-exception
            r7.f55678o = r5
            java.lang.String r2 = "UniversalBlePeripheral"
            java.lang.String r3 = "Failed to start Bluetooth enable activity"
            android.util.Log.e(r2, r3, r0)
        L59:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r6)
            throw r0
        L5f:
            r7.f55678o = r5
            r7.b()
            ug.v r0 = ug.EnumC4949v.f55776d
            r7.f55677l = r0
            mi.K0 r2 = new mi.K0
            r4 = 21
            r2.<init>(r4)
            r4 = 0
            r3.a(r0, r4, r2)
            P.t r0 = new P.t
            r1 = r7
            r6 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            android.os.Handler r2 = r7.f55671f
            r2.post(r0)
            return
        L84:
            r0 = move-exception
            ug.v r4 = ug.EnumC4949v.f55779g
            r7.f55677l = r4
            mi.K0 r5 = new mi.K0
            r6 = 19
            r5.<init>(r6)
            r3.a(r4, r2, r5)
            throw r0
        L94:
            ug.v r0 = ug.EnumC4949v.f55779g
            r7.f55677l = r0
            mi.K0 r4 = new mi.K0
            r5 = 18
            r4.<init>(r5)
            r3.a(r0, r2, r4)
            java.lang.SecurityException r0 = new java.lang.SecurityException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ug.h0.h(java.util.List, java.lang.String, java.lang.Long, ug.y0, ug.A):void");
    }

    public final void i(byte[] bArr, String str, String str2) {
        List G02;
        f();
        BluetoothGattCharacteristic b7 = Y.b(str);
        if (b7 == null) {
            throw new Exception("Characteristic not found");
        }
        b7.setValue(bArr);
        synchronized (this.f55674i) {
            try {
                if (str2 != null) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f55674i.get(str2);
                    if (bluetoothDevice == null) {
                        HashMap hashMap = this.f55674i;
                        Locale locale = Locale.ROOT;
                        String upperCase = str2.toUpperCase(locale);
                        Intrinsics.c(upperCase, "toUpperCase(...)");
                        bluetoothDevice = (BluetoothDevice) hashMap.get(upperCase);
                        if (bluetoothDevice == null) {
                            HashMap hashMap2 = this.f55674i;
                            String lowerCase = str2.toLowerCase(locale);
                            Intrinsics.c(lowerCase, "toLowerCase(...)");
                            bluetoothDevice = (BluetoothDevice) hashMap2.get(lowerCase);
                            if (bluetoothDevice == null) {
                                throw new Exception("Device not found");
                            }
                        }
                    }
                    G02 = kotlin.collections.o.h(bluetoothDevice);
                } else {
                    G02 = CollectionsKt.G0(this.f55674i.values());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        boolean z5 = (b7.getProperties() & 32) != 0;
        Iterator it = G02.iterator();
        while (it.hasNext()) {
            this.f55671f.post(new Od.x(3, this, (BluetoothDevice) it.next(), b7, z5));
        }
    }
}
