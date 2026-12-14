package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new m(19);

    /* renamed from: a, reason: collision with root package name */
    public final int f29135a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29136b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f29137c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f29138d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29139e;

    public ModuleInstallStatusUpdate(int i10, int i11, Long l10, Long l11, int i12) {
        this.f29135a = i10;
        this.f29136b = i11;
        this.f29137c = l10;
        this.f29138d = l11;
        this.f29139e = i12;
        if (l10 == null || l11 == null || l11.longValue() == 0) {
            return;
        }
        Preconditions.checkNotZero(l11.longValue());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29135a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29136b);
        f.N0(parcel, 3, this.f29137c);
        f.N0(parcel, 4, this.f29138d);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f29139e);
        f.W0(V0, parcel);
    }
}
