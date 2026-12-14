package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class CardRequirements extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardRequirements> CREATOR = new x1(20);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f30933a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f30934b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f30935c;

    /* renamed from: d, reason: collision with root package name */
    public int f30936d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.L0(parcel, 1, this.f30933a);
        boolean z5 = this.f30934b;
        f.U0(parcel, 2, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f30935c;
        f.U0(parcel, 3, 4);
        parcel.writeInt(z6 ? 1 : 0);
        int i11 = this.f30936d;
        f.U0(parcel, 4, 4);
        parcel.writeInt(i11);
        f.W0(V0, parcel);
    }
}
