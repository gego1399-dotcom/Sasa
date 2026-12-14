package com.google.android.gms.identity.intents.model;

import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new C0984n(1);

    /* renamed from: a, reason: collision with root package name */
    public String f29320a;

    /* renamed from: b, reason: collision with root package name */
    public String f29321b;

    /* renamed from: c, reason: collision with root package name */
    public String f29322c;

    /* renamed from: d, reason: collision with root package name */
    public String f29323d;

    /* renamed from: e, reason: collision with root package name */
    public String f29324e;

    /* renamed from: f, reason: collision with root package name */
    public String f29325f;

    /* renamed from: g, reason: collision with root package name */
    public String f29326g;

    /* renamed from: h, reason: collision with root package name */
    public String f29327h;

    /* renamed from: i, reason: collision with root package name */
    public String f29328i;

    /* renamed from: j, reason: collision with root package name */
    public String f29329j;

    /* renamed from: k, reason: collision with root package name */
    public String f29330k;

    /* renamed from: l, reason: collision with root package name */
    public String f29331l;
    public boolean m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public String f29332o;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f29320a, false);
        f.P0(parcel, 3, this.f29321b, false);
        f.P0(parcel, 4, this.f29322c, false);
        f.P0(parcel, 5, this.f29323d, false);
        f.P0(parcel, 6, this.f29324e, false);
        f.P0(parcel, 7, this.f29325f, false);
        f.P0(parcel, 8, this.f29326g, false);
        f.P0(parcel, 9, this.f29327h, false);
        f.P0(parcel, 10, this.f29328i, false);
        f.P0(parcel, 11, this.f29329j, false);
        f.P0(parcel, 12, this.f29330k, false);
        f.P0(parcel, 13, this.f29331l, false);
        boolean z5 = this.m;
        f.U0(parcel, 14, 4);
        parcel.writeInt(z5 ? 1 : 0);
        f.P0(parcel, 15, this.n, false);
        f.P0(parcel, 16, this.f29332o, false);
        f.W0(V0, parcel);
    }
}
