package com.google.android.gms.location;

import android.os.Parcel;
import com.google.android.gms.internal.identity.AbstractC2105k;
import com.google.android.gms.internal.identity.B;
import com.google.android.gms.internal.identity.y;
import com.google.android.gms.internal.identity.z;

/* loaded from: classes3.dex */
public abstract class s extends Yb.h implements t {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f30652b = 0;

    @Override // Yb.h
    public final boolean G0(int i10, Parcel parcel) {
        if (i10 == 1) {
            LocationResult locationResult = (LocationResult) AbstractC2105k.a(parcel, LocationResult.CREATOR);
            AbstractC2105k.d(parcel);
            ((B) this).f29488q.b().notifyListener(new y(locationResult));
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return false;
            }
            ((B) this).J0();
            return true;
        }
        LocationAvailability locationAvailability = (LocationAvailability) AbstractC2105k.a(parcel, LocationAvailability.CREATOR);
        AbstractC2105k.d(parcel);
        ((B) this).f29488q.b().notifyListener(new z(locationAvailability));
        return true;
    }
}
