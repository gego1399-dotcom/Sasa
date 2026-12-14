package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new m(0);

    /* renamed from: a, reason: collision with root package name */
    public final List f30753a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f30754b;

    /* renamed from: c, reason: collision with root package name */
    public float f30755c;

    /* renamed from: d, reason: collision with root package name */
    public int f30756d;

    /* renamed from: e, reason: collision with root package name */
    public int f30757e;

    /* renamed from: f, reason: collision with root package name */
    public float f30758f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30759g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30760h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f30761i;

    /* renamed from: j, reason: collision with root package name */
    public final int f30762j;

    /* renamed from: k, reason: collision with root package name */
    public final List f30763k;

    public PolygonOptions() {
        this.f30755c = 10.0f;
        this.f30756d = -16777216;
        this.f30757e = 0;
        this.f30758f = BitmapDescriptorFactory.HUE_RED;
        this.f30759g = true;
        this.f30760h = false;
        this.f30761i = false;
        this.f30762j = 0;
        this.f30763k = null;
        this.f30753a = new ArrayList();
        this.f30754b = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.T0(parcel, 2, this.f30753a);
        ArrayList arrayList = this.f30754b;
        if (arrayList != null) {
            int V02 = f.V0(3, parcel);
            parcel.writeList(arrayList);
            f.W0(V02, parcel);
        }
        float f6 = this.f30755c;
        f.U0(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i11 = this.f30756d;
        f.U0(parcel, 5, 4);
        parcel.writeInt(i11);
        int i12 = this.f30757e;
        f.U0(parcel, 6, 4);
        parcel.writeInt(i12);
        float f10 = this.f30758f;
        f.U0(parcel, 7, 4);
        parcel.writeFloat(f10);
        boolean z5 = this.f30759g;
        f.U0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f30760h;
        f.U0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z10 = this.f30761i;
        f.U0(parcel, 10, 4);
        parcel.writeInt(z10 ? 1 : 0);
        f.U0(parcel, 11, 4);
        parcel.writeInt(this.f30762j);
        f.T0(parcel, 12, this.f30763k);
        f.W0(V0, parcel);
    }

    public PolygonOptions(ArrayList arrayList, ArrayList arrayList2, float f6, int i10, int i11, float f10, boolean z5, boolean z6, boolean z10, int i12, ArrayList arrayList3) {
        this.f30753a = arrayList;
        this.f30754b = arrayList2;
        this.f30755c = f6;
        this.f30756d = i10;
        this.f30757e = i11;
        this.f30758f = f10;
        this.f30759g = z5;
        this.f30760h = z6;
        this.f30761i = z10;
        this.f30762j = i12;
        this.f30763k = arrayList3;
    }
}
