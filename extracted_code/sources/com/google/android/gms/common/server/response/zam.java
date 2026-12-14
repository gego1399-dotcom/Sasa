package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes3.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    public final int f29212a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29213b;

    /* renamed from: c, reason: collision with root package name */
    public final FastJsonResponse.Field f29214c;

    public zam(FastJsonResponse.Field field, String str, int i10) {
        this.f29212a = i10;
        this.f29213b = str;
        this.f29214c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29212a);
        za.f.P0(parcel, 2, this.f29213b, false);
        za.f.O0(parcel, 3, this.f29214c, i10);
        za.f.W0(V0, parcel);
    }

    public zam(String str, FastJsonResponse.Field field) {
        this.f29212a = 1;
        this.f29213b = str;
        this.f29214c = field;
    }
}
