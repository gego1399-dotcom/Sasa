package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import java.util.ArrayList;
import java.util.List;
import za.f;

/* loaded from: classes3.dex */
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new C3546a(23);

    /* renamed from: a, reason: collision with root package name */
    public final List f30764a;

    /* renamed from: b, reason: collision with root package name */
    public float f30765b;

    /* renamed from: c, reason: collision with root package name */
    public int f30766c;

    /* renamed from: d, reason: collision with root package name */
    public float f30767d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30768e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f30769f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30770g;

    /* renamed from: h, reason: collision with root package name */
    public Cap f30771h;

    /* renamed from: i, reason: collision with root package name */
    public Cap f30772i;

    /* renamed from: j, reason: collision with root package name */
    public int f30773j;

    /* renamed from: k, reason: collision with root package name */
    public List f30774k;

    /* renamed from: l, reason: collision with root package name */
    public final List f30775l;

    public PolylineOptions() {
        this.f30765b = 10.0f;
        this.f30766c = -16777216;
        this.f30767d = BitmapDescriptorFactory.HUE_RED;
        this.f30768e = true;
        this.f30769f = false;
        this.f30770g = false;
        this.f30771h = new ButtCap();
        this.f30772i = new ButtCap();
        this.f30773j = 0;
        this.f30774k = null;
        this.f30775l = new ArrayList();
        this.f30764a = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.T0(parcel, 2, this.f30764a);
        float f6 = this.f30765b;
        f.U0(parcel, 3, 4);
        parcel.writeFloat(f6);
        int i11 = this.f30766c;
        f.U0(parcel, 4, 4);
        parcel.writeInt(i11);
        float f10 = this.f30767d;
        f.U0(parcel, 5, 4);
        parcel.writeFloat(f10);
        boolean z5 = this.f30768e;
        f.U0(parcel, 6, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f30769f;
        f.U0(parcel, 7, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z10 = this.f30770g;
        f.U0(parcel, 8, 4);
        parcel.writeInt(z10 ? 1 : 0);
        f.O0(parcel, 9, this.f30771h.f(), i10);
        f.O0(parcel, 10, this.f30772i.f(), i10);
        int i12 = this.f30773j;
        f.U0(parcel, 11, 4);
        parcel.writeInt(i12);
        f.T0(parcel, 12, this.f30774k);
        List<StyleSpan> list = this.f30775l;
        ArrayList arrayList = new ArrayList(list.size());
        for (StyleSpan styleSpan : list) {
            StrokeStyle strokeStyle = styleSpan.f30782a;
            float f11 = strokeStyle.f30777a;
            Pair pair = new Pair(Integer.valueOf(strokeStyle.f30778b), Integer.valueOf(strokeStyle.f30779c));
            arrayList.add(new StyleSpan(new StrokeStyle(this.f30765b, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f30768e, strokeStyle.f30781e), styleSpan.f30783b));
        }
        f.T0(parcel, 13, arrayList);
        f.W0(V0, parcel);
    }

    public PolylineOptions(ArrayList arrayList, float f6, int i10, float f10, boolean z5, boolean z6, boolean z10, Cap cap, Cap cap2, int i11, ArrayList arrayList2, ArrayList arrayList3) {
        this.f30765b = 10.0f;
        this.f30766c = -16777216;
        this.f30767d = BitmapDescriptorFactory.HUE_RED;
        this.f30768e = true;
        this.f30769f = false;
        this.f30770g = false;
        this.f30771h = new ButtCap();
        this.f30772i = new ButtCap();
        this.f30773j = 0;
        this.f30774k = null;
        this.f30775l = new ArrayList();
        this.f30764a = arrayList;
        this.f30765b = f6;
        this.f30766c = i10;
        this.f30767d = f10;
        this.f30768e = z5;
        this.f30769f = z6;
        this.f30770g = z10;
        if (cap != null) {
            this.f30771h = cap;
        }
        if (cap2 != null) {
            this.f30772i = cap2;
        }
        this.f30773j = i11;
        this.f30774k = arrayList2;
        if (arrayList3 != null) {
            this.f30775l = arrayList3;
        }
    }
}
