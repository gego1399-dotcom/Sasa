package ug;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f55606a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f55607b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f55608c = new HashMap();

    public static final void a() {
        HashMap hashMap = f55606a;
        synchronized (hashMap) {
            hashMap.clear();
            Unit unit = Unit.INSTANCE;
        }
        HashMap hashMap2 = f55607b;
        synchronized (hashMap2) {
            hashMap2.clear();
        }
        HashMap hashMap3 = f55608c;
        synchronized (hashMap3) {
            hashMap3.clear();
        }
    }

    public static final BluetoothGattCharacteristic b(String str) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        HashMap hashMap = f55606a;
        synchronized (hashMap) {
            bluetoothGattCharacteristic = (BluetoothGattCharacteristic) hashMap.get(str);
        }
        return bluetoothGattCharacteristic;
    }

    public static final BluetoothGattService c(String str) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        BluetoothGattService service;
        HashMap hashMap = f55606a;
        synchronized (hashMap) {
            try {
                Iterator it = hashMap.values().iterator();
                do {
                    if (!it.hasNext()) {
                        Unit unit = Unit.INSTANCE;
                        return null;
                    }
                    bluetoothGattCharacteristic = (BluetoothGattCharacteristic) it.next();
                    service = bluetoothGattCharacteristic.getService();
                } while (!Intrinsics.areEqual(String.valueOf(service != null ? service.getUuid() : null), str));
                return bluetoothGattCharacteristic.getService();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final HashMap d() {
        return f55608c;
    }

    public static final BluetoothGattService e(D d7) {
        BluetoothGattService bluetoothGattService = new BluetoothGattService(UUID.fromString(d7.f55524a), !d7.f55525b ? 1 : 0);
        for (C4952y c4952y : d7.f55526c) {
            Intrinsics.d(c4952y, "<this>");
            UUID fromString = UUID.fromString(c4952y.f55827a);
            Iterator it = c4952y.f55828b.iterator();
            int i10 = 0;
            while (true) {
                int i11 = 16;
                if (it.hasNext()) {
                    switch (((EnumC4944p) it.next()).ordinal()) {
                        case 0:
                            i11 = 1;
                            break;
                        case 1:
                            i11 = 2;
                            break;
                        case 2:
                            i11 = 4;
                            break;
                        case 3:
                            i11 = 8;
                            break;
                        case 4:
                            break;
                        case 5:
                            i11 = 32;
                            break;
                        case 6:
                            i11 = 64;
                            break;
                        case 7:
                            i11 = 128;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    i10 |= i11;
                } else {
                    BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(fromString, i10, f(c4952y.f55829c));
                    byte[] bArr = c4952y.f55831e;
                    if (bArr != null) {
                        bluetoothGattCharacteristic.setValue(bArr);
                    }
                    List<C4953z> list = c4952y.f55830d;
                    if (list != null) {
                        for (C4953z c4953z : list) {
                            Intrinsics.d(c4953z, "<this>");
                            List list2 = c4953z.f55836c;
                            BluetoothGattDescriptor bluetoothGattDescriptor = new BluetoothGattDescriptor(UUID.fromString(c4953z.f55834a), list2 != null ? f(list2) : 17);
                            byte[] bArr2 = c4953z.f55835b;
                            if (bArr2 != null) {
                                bluetoothGattDescriptor.setValue(bArr2);
                                HashMap hashMap = f55607b;
                                synchronized (hashMap) {
                                    String lowerCase = c4953z.f55834a.toLowerCase(Locale.ROOT);
                                    Intrinsics.c(lowerCase, "toLowerCase(...)");
                                    hashMap.put(lowerCase, bArr2);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor);
                        }
                    }
                    if ((bluetoothGattCharacteristic.getProperties() & 16) != 0 || (bluetoothGattCharacteristic.getProperties() & 32) != 0) {
                        List list3 = c4952y.f55830d;
                        if (list3 == null) {
                            list3 = Collections.EMPTY_LIST;
                        }
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                BluetoothGattDescriptor bluetoothGattDescriptor2 = new BluetoothGattDescriptor(UUID.fromString("00002902-0000-1000-8000-00805f9b34fb"), 17);
                                bluetoothGattDescriptor2.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                                bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor2);
                                Objects.toString(bluetoothGattCharacteristic.getUuid());
                            } else if (((C4953z) it2.next()).f55834a.equalsIgnoreCase("00002902-0000-1000-8000-00805f9b34fb")) {
                            }
                        }
                    }
                    HashMap hashMap2 = f55606a;
                    synchronized (hashMap2) {
                        try {
                            if (hashMap2.get(c4952y.f55827a) == null) {
                                hashMap2.put(c4952y.f55827a, bluetoothGattCharacteristic);
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic);
                }
            }
        }
        return bluetoothGattService;
    }

    public static final int f(List list) {
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int ordinal = ((EnumC4951x) it.next()).ordinal();
            int i11 = 1;
            if (ordinal != 0) {
                if (ordinal != 1) {
                    i11 = 2;
                    if (ordinal == 2) {
                        continue;
                    } else {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i11 = 32;
                    }
                } else {
                    i11 = 16;
                }
            }
            i10 |= i11;
        }
        return i10;
    }
}
