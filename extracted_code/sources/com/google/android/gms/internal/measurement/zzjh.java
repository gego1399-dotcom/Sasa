package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class zzjh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjh> CREATOR = new C2140c5(1);

    /* renamed from: a, reason: collision with root package name */
    public final String f30547a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f30548b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30549c;

    /* renamed from: d, reason: collision with root package name */
    public final zzjf[] f30550d;

    /* renamed from: e, reason: collision with root package name */
    public final TreeMap f30551e = new TreeMap();

    /* renamed from: f, reason: collision with root package name */
    public final boolean f30552f;

    /* renamed from: g, reason: collision with root package name */
    public final long f30553g;

    public zzjh(String str, String str2, zzjf[] zzjfVarArr, boolean z5, byte[] bArr, long j10) {
        this.f30547a = str;
        this.f30549c = str2;
        this.f30550d = zzjfVarArr;
        this.f30552f = z5;
        this.f30548b = bArr;
        this.f30553g = j10;
        for (zzjf zzjfVar : zzjfVarArr) {
            this.f30551e.put(Integer.valueOf(zzjfVar.f30543a), zzjfVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjh)) {
            return false;
        }
        zzjh zzjhVar = (zzjh) obj;
        return Ol.d.Q(this.f30547a, zzjhVar.f30547a) && Ol.d.Q(this.f30549c, zzjhVar.f30549c) && this.f30551e.equals(zzjhVar.f30551e) && this.f30552f == zzjhVar.f30552f && Arrays.equals(this.f30548b, zzjhVar.f30548b) && this.f30553g == zzjhVar.f30553g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30547a, this.f30549c, this.f30551e, Boolean.valueOf(this.f30552f), this.f30548b, Long.valueOf(this.f30553g)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configurations('");
        sb2.append(this.f30547a);
        sb2.append("', '");
        sb2.append(this.f30549c);
        sb2.append("', (");
        Iterator it = this.f30551e.values().iterator();
        while (it.hasNext()) {
            sb2.append((zzjf) it.next());
            sb2.append(", ");
        }
        sb2.append("), ");
        sb2.append(this.f30552f);
        sb2.append(", ");
        byte[] bArr = this.f30548b;
        sb2.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb2.append(", ");
        return Rh.C.r(sb2, this.f30553g, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 2, this.f30547a, false);
        za.f.P0(parcel, 3, this.f30549c, false);
        za.f.S0(parcel, 4, this.f30550d, i10);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30552f ? 1 : 0);
        za.f.G0(parcel, 6, this.f30548b, false);
        za.f.U0(parcel, 7, 8);
        parcel.writeLong(this.f30553g);
        za.f.W0(V0, parcel);
    }
}
