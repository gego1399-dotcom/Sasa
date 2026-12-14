package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new m(21);

    /* renamed from: a, reason: collision with root package name */
    public final int f29162a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29163b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29164c;

    public FavaDiagnosticsEntity(int i10, int i11, String str) {
        this.f29162a = i10;
        this.f29163b = str;
        this.f29164c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29162a);
        f.P0(parcel, 2, this.f29163b, false);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29164c);
        f.W0(V0, parcel);
    }

    public FavaDiagnosticsEntity(String str, int i10) {
        this.f29162a = 1;
        this.f29163b = str;
        this.f29164c = i10;
    }
}
