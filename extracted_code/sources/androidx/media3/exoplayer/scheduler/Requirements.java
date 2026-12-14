package androidx.media3.exoplayer.scheduler;

import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new C0984n(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f21858a;

    public Requirements(int i10) {
        this.f21858a = (i10 & 2) != 0 ? i10 | 1 : i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r5.hasCapability(16) != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(android.content.Context r9) {
        /*
            r8 = this;
            int r0 = r8.f21858a
            r1 = r0 & 1
            r2 = 16
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L42
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r9.getSystemService(r1)
            r1.getClass()
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            android.net.NetworkInfo r5 = r1.getActiveNetworkInfo()
            if (r5 == 0) goto L40
            boolean r5 = r5.isConnected()
            if (r5 == 0) goto L40
            android.net.Network r5 = r1.getActiveNetwork()
            if (r5 != 0) goto L28
            goto L40
        L28:
            android.net.NetworkCapabilities r5 = r1.getNetworkCapabilities(r5)     // Catch: java.lang.SecurityException -> L34
            if (r5 == 0) goto L40
            boolean r5 = r5.hasCapability(r2)     // Catch: java.lang.SecurityException -> L34
            if (r5 == 0) goto L40
        L34:
            r5 = r0 & 2
            if (r5 == 0) goto L42
            boolean r1 = r1.isActiveNetworkMetered()
            if (r1 == 0) goto L42
            r4 = r3
            goto L42
        L40:
            r4 = r0 & 3
        L42:
            r1 = r0 & 8
            r5 = 0
            if (r1 == 0) goto L64
            android.content.IntentFilter r1 = new android.content.IntentFilter
            java.lang.String r6 = "android.intent.action.BATTERY_CHANGED"
            r1.<init>(r6)
            android.content.Intent r1 = r9.registerReceiver(r5, r1)
            if (r1 != 0) goto L55
            goto L62
        L55:
            java.lang.String r6 = "status"
            r7 = -1
            int r1 = r1.getIntExtra(r6, r7)
            if (r1 == r3) goto L64
            r3 = 5
            if (r1 != r3) goto L62
            goto L64
        L62:
            r4 = r4 | 8
        L64:
            r1 = r0 & 4
            if (r1 == 0) goto L7b
            java.lang.String r1 = "power"
            java.lang.Object r1 = r9.getSystemService(r1)
            r1.getClass()
            android.os.PowerManager r1 = (android.os.PowerManager) r1
            boolean r1 = r1.isDeviceIdleMode()
            if (r1 != 0) goto L7b
            r4 = r4 | 4
        L7b:
            r0 = r0 & r2
            if (r0 == 0) goto L8e
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            r0.<init>(r1)
            android.content.Intent r9 = r9.registerReceiver(r5, r0)
            if (r9 != 0) goto L8c
            goto L8e
        L8c:
            r4 = r4 | 16
        L8e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.scheduler.Requirements.a(android.content.Context):int");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Requirements.class == obj.getClass()) {
            if (this.f21858a == ((Requirements) obj).f21858a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21858a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f21858a);
    }
}
