package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import lc.m;

/* loaded from: classes3.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new m(25);

    /* renamed from: a, reason: collision with root package name */
    public final int f29215a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f29216b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29217c;

    public zan(int i10, String str, ArrayList arrayList) {
        this.f29215a = i10;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            zal zalVar = (zal) arrayList.get(i11);
            String str2 = zalVar.f29210b;
            ArrayList arrayList2 = zalVar.f29211c;
            HashMap hashMap2 = new HashMap();
            int size2 = ((ArrayList) Preconditions.checkNotNull(arrayList2)).size();
            for (int i12 = 0; i12 < size2; i12++) {
                zam zamVar = (zam) arrayList2.get(i12);
                hashMap2.put(zamVar.f29213b, zamVar.f29214c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f29216b = hashMap;
        this.f29217c = (String) Preconditions.checkNotNull(str);
        f();
    }

    public final void f() {
        HashMap hashMap = this.f29216b;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) hashMap.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).f29182j = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        HashMap hashMap = this.f29216b;
        for (String str : hashMap.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map = (Map) hashMap.get(str);
            for (String str2 : map.keySet()) {
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(map.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29215a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f29216b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new zal(str, (Map) hashMap.get(str)));
        }
        za.f.T0(parcel, 2, arrayList);
        za.f.P0(parcel, 3, this.f29217c, false);
        za.f.W0(V0, parcel);
    }

    public zan(Class cls) {
        this.f29215a = 1;
        this.f29216b = new HashMap();
        this.f29217c = (String) Preconditions.checkNotNull(cls.getCanonicalName());
    }
}
