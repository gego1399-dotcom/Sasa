package ug;

import android.bluetooth.BluetoothDevice;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4943o {

    /* renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f55724a;

    /* renamed from: b, reason: collision with root package name */
    public final int f55725b;

    public C4943o(BluetoothDevice bluetoothDevice, int i10) {
        this.f55724a = bluetoothDevice;
        this.f55725b = i10;
    }

    public final BluetoothDevice a() {
        return this.f55724a;
    }

    public final int b() {
        return this.f55725b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4943o)) {
            return false;
        }
        C4943o c4943o = (C4943o) obj;
        return Intrinsics.areEqual(this.f55724a, c4943o.f55724a) && this.f55725b == c4943o.f55725b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55725b) + (this.f55724a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BondStateChange(device=");
        sb2.append(this.f55724a);
        sb2.append(", state=");
        return j0.f.j(sb2, this.f55725b, ')');
    }
}
