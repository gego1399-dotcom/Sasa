package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class zzjf extends AbstractSafeParcelable implements Comparable<zzjf> {
    public static final Parcelable.Creator<zzjf> CREATOR = new C2140c5(0);

    /* renamed from: a, reason: collision with root package name */
    public final int f30543a;

    /* renamed from: b, reason: collision with root package name */
    public final zzjo[] f30544b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f30545c;

    /* renamed from: d, reason: collision with root package name */
    public final TreeMap f30546d = new TreeMap();

    public zzjf(int i10, zzjo[] zzjoVarArr, String[] strArr) {
        this.f30543a = i10;
        this.f30544b = zzjoVarArr;
        for (zzjo zzjoVar : zzjoVarArr) {
            this.f30546d.put(zzjoVar.f30565a, zzjoVar);
        }
        this.f30545c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzjf zzjfVar) {
        return this.f30543a - zzjfVar.f30543a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjf)) {
            return false;
        }
        zzjf zzjfVar = (zzjf) obj;
        return this.f30543a == zzjfVar.f30543a && Ol.d.Q(this.f30546d, zzjfVar.f30546d) && Arrays.equals(this.f30545c, zzjfVar.f30545c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configuration(");
        sb2.append(this.f30543a);
        sb2.append(", (");
        Iterator it = this.f30546d.values().iterator();
        while (it.hasNext()) {
            sb2.append((zzjo) it.next());
            sb2.append(", ");
        }
        sb2.append("), (");
        String[] strArr = this.f30545c;
        if (strArr != null) {
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(", ");
            }
        } else {
            sb2.append("null");
        }
        sb2.append("))");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30543a);
        za.f.S0(parcel, 3, this.f30544b, i10);
        za.f.Q0(parcel, 4, this.f30545c, false);
        za.f.W0(V0, parcel);
    }
}
