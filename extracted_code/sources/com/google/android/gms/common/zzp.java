package com.google.android.gms.common;

import V3.C0984n;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes3.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new C0984n(16);

    /* renamed from: a, reason: collision with root package name */
    public final String f29283a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29284b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29285c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f29286d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29287e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f29288f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f29289g;

    public zzp(String str, boolean z5, boolean z6, IBinder iBinder, boolean z10, boolean z11, boolean z12) {
        this.f29283a = str;
        this.f29284b = z5;
        this.f29285c = z6;
        this.f29286d = (Context) ObjectWrapper.unwrap(ObjectWrapper.G0(iBinder));
        this.f29287e = z10;
        this.f29288f = z11;
        this.f29289g = z12;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [Ub.c, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 1, this.f29283a, false);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29284b ? 1 : 0);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29285c ? 1 : 0);
        za.f.J0(parcel, 4, ObjectWrapper.wrap(this.f29286d));
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f29287e ? 1 : 0);
        za.f.U0(parcel, 6, 4);
        parcel.writeInt(this.f29288f ? 1 : 0);
        za.f.U0(parcel, 8, 4);
        parcel.writeInt(this.f29289g ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}
