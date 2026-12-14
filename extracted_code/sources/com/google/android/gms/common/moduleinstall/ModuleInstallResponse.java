package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new m(18);

    /* renamed from: a, reason: collision with root package name */
    public final int f29133a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29134b;

    public ModuleInstallResponse(int i10) {
        this(i10, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29133a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29134b ? 1 : 0);
        f.W0(V0, parcel);
    }

    public ModuleInstallResponse(int i10, boolean z5) {
        this.f29133a = i10;
        this.f29134b = z5;
    }
}
