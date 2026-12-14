package com.google.android.gms.auth.api.signin.internal;

import V3.C0984n;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new C0984n(12);

    /* renamed from: a, reason: collision with root package name */
    public final int f28640a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28641b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f28642c;

    public GoogleSignInOptionsExtensionParcelable(int i10, int i11, Bundle bundle) {
        this.f28640a = i10;
        this.f28641b = i11;
        this.f28642c = bundle;
    }

    public int getType() {
        return this.f28641b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28640a);
        int type = getType();
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(type);
        za.f.F0(parcel, 3, this.f28642c, false);
        za.f.W0(V0, parcel);
    }
}
