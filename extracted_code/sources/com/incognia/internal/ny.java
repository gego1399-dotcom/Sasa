package com.incognia.internal;

import android.location.Address;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ny {
    public static NnB b(Address address) {
        return new NnB(Double.valueOf(address.getLatitude()), Double.valueOf(address.getLongitude()), address.getThoroughfare(), address.getSubThoroughfare(), address.getSubLocality(), address.getLocality(), address.getSubAdminArea(), address.getAdminArea(), address.getPostalCode(), address.getCountryName(), address.getCountryCode(), address.getAddressLine(0), address.getLocale() != null ? address.getLocale() : Locale.getDefault());
    }
}
