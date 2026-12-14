package Ib;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final SparseIntArray f7768a = new SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    public final GoogleApiAvailabilityLight f7769b;

    public l(GoogleApiAvailability googleApiAvailability) {
        Preconditions.checkNotNull(googleApiAvailability);
        this.f7769b = googleApiAvailability;
    }

    public final int a(Context context, Api.Client client) {
        int i10;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(client);
        int i11 = 0;
        if (!client.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = client.getMinApkVersion();
        SparseIntArray sparseIntArray = this.f7768a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(minApkVersion, -1);
        }
        if (i10 != -1) {
            return i10;
        }
        SparseIntArray sparseIntArray2 = this.f7768a;
        synchronized (sparseIntArray2) {
            int i12 = 0;
            while (true) {
                try {
                    if (i12 >= sparseIntArray2.size()) {
                        i11 = -1;
                        break;
                    }
                    int keyAt = sparseIntArray2.keyAt(i12);
                    if (keyAt > minApkVersion && sparseIntArray2.get(keyAt) == 0) {
                        break;
                    }
                    i12++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i11 == -1) {
                i11 = this.f7769b.isGooglePlayServicesAvailable(context, minApkVersion);
            }
            sparseIntArray2.put(minApkVersion, i11);
        }
        return i11;
    }
}
