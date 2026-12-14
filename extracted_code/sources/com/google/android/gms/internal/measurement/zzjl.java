package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.framework.common.ContainerUtils;
import hd.AbstractC3588u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzjl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjl> CREATOR = new C2140c5(3);

    /* renamed from: a, reason: collision with root package name */
    public final String f30555a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f30556b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[][] f30557c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[][] f30558d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[][] f30559e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[][] f30560f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f30561g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[][] f30562h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f30563i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[][] f30564j;

    static {
        byte[][] bArr = new byte[0][];
        new zzjl("", null, bArr, bArr, bArr, bArr, null, null, null, null);
    }

    public zzjl(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f30555a = str;
        this.f30556b = bArr;
        this.f30557c = bArr2;
        this.f30558d = bArr3;
        this.f30559e = bArr4;
        this.f30560f = bArr5;
        this.f30561g = iArr;
        this.f30562h = bArr6;
        this.f30563i = iArr2;
        this.f30564j = bArr7;
    }

    public static Set c0(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(AbstractC3588u.b(length));
        for (byte[] bArr2 : bArr) {
            Preconditions.checkNotNull(bArr2);
            hashSet.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSet;
    }

    public static void f(StringBuilder sb2, String str, byte[][] bArr) {
        sb2.append(str);
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (bArr == null) {
            sb2.append("null");
            return;
        }
        sb2.append("(");
        boolean z5 = true;
        int i10 = 0;
        while (i10 < bArr.length) {
            byte[] bArr2 = bArr[i10];
            if (!z5) {
                sb2.append(", ");
            }
            sb2.append("'");
            Preconditions.checkNotNull(bArr2);
            sb2.append(Base64.encodeToString(bArr2, 3));
            sb2.append("'");
            i10++;
            z5 = false;
        }
        sb2.append(")");
    }

    public static List x0(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i10 = 0; i10 < iArr.length; i10 += 2) {
            arrayList.add(new zzju(iArr[i10], iArr[i10 + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final Set R() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.f30562h;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f30556b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return c0((byte[][]) arrayList.toArray(new byte[0][]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        int length;
        int length2;
        if (obj instanceof zzjl) {
            zzjl zzjlVar = (zzjl) obj;
            if (Ol.d.Q(this.f30555a, zzjlVar.f30555a) && Ol.d.Q(R(), zzjlVar.R()) && Ol.d.Q(c0(this.f30557c), c0(zzjlVar.f30557c)) && Ol.d.Q(c0(this.f30558d), c0(zzjlVar.f30558d)) && Ol.d.Q(c0(this.f30559e), c0(zzjlVar.f30559e)) && Ol.d.Q(c0(this.f30560f), c0(zzjlVar.f30560f))) {
                int[] iArr = this.f30561g;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    obj2 = Collections.EMPTY_SET;
                } else {
                    obj2 = new HashSet(AbstractC3588u.b(length2));
                    for (int i10 : iArr) {
                        obj2.add(Integer.valueOf(i10));
                    }
                }
                int[] iArr2 = zzjlVar.f30561g;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    obj3 = Collections.EMPTY_SET;
                } else {
                    obj3 = new HashSet(AbstractC3588u.b(length));
                    for (int i11 : iArr2) {
                        obj3.add(Integer.valueOf(i11));
                    }
                }
                if (Ol.d.Q(obj2, obj3) && Ol.d.Q(x0(this.f30563i), x0(zzjlVar.f30563i)) && Ol.d.Q(c0(this.f30564j), c0(zzjlVar.f30564j))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExperimentTokens");
        sb2.append("(");
        String str = this.f30555a;
        sb2.append(str == null ? "null" : Rh.C.u(new StringBuilder(str.length() + 2), "'", str, "'"));
        sb2.append(", direct==");
        byte[] bArr = this.f30556b;
        if (bArr == null) {
            sb2.append("null");
        } else {
            sb2.append("'");
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append("'");
        }
        sb2.append(", ");
        f(sb2, "GAIA=", this.f30557c);
        sb2.append(", ");
        f(sb2, "PSEUDO=", this.f30558d);
        sb2.append(", ");
        f(sb2, "ALWAYS=", this.f30559e);
        sb2.append(", ");
        f(sb2, "OTHER=", this.f30560f);
        sb2.append(", weak=");
        sb2.append(Arrays.toString(this.f30561g));
        sb2.append(", ");
        f(sb2, "directs=", this.f30562h);
        sb2.append(", genDims=");
        sb2.append(Arrays.toString(x0(this.f30563i).toArray()));
        sb2.append(", ");
        f(sb2, "external=", this.f30564j);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 2, this.f30555a, false);
        za.f.G0(parcel, 3, this.f30556b, false);
        za.f.H0(parcel, 4, this.f30557c);
        za.f.H0(parcel, 5, this.f30558d);
        za.f.H0(parcel, 6, this.f30559e);
        za.f.H0(parcel, 7, this.f30560f);
        za.f.K0(parcel, 8, this.f30561g, false);
        za.f.H0(parcel, 9, this.f30562h);
        za.f.K0(parcel, 10, this.f30563i, false);
        za.f.H0(parcel, 11, this.f30564j);
        za.f.W0(V0, parcel);
    }
}
