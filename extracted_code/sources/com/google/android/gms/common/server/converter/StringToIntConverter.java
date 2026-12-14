package com.google.android.gms.common.server.converter;

import Pb.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements a {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new m(23);

    /* renamed from: a, reason: collision with root package name */
    public final int f29165a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f29166b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f29167c;

    public StringToIntConverter() {
        this.f29165a = 1;
        this.f29166b = new HashMap();
        this.f29167c = new SparseArray();
    }

    public StringToIntConverter add(String str, int i10) {
        this.f29166b.put(str, Integer.valueOf(i10));
        this.f29167c.put(i10, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29165a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f29166b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new zac(str, ((Integer) hashMap.get(str)).intValue()));
        }
        f.T0(parcel, 2, arrayList);
        f.W0(V0, parcel);
    }

    public StringToIntConverter(int i10, ArrayList arrayList) {
        this.f29165a = i10;
        this.f29166b = new HashMap();
        this.f29167c = new SparseArray();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            zac zacVar = (zac) arrayList.get(i11);
            add(zacVar.f29171b, zacVar.f29172c);
        }
    }
}
