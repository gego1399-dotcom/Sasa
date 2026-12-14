package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzjo extends AbstractSafeParcelable implements Comparable<zzjo> {
    public static final Parcelable.Creator<zzjo> CREATOR = new C2140c5(4);

    /* renamed from: a, reason: collision with root package name */
    public final String f30565a;

    /* renamed from: b, reason: collision with root package name */
    public final long f30566b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30567c;

    /* renamed from: d, reason: collision with root package name */
    public final double f30568d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30569e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f30570f;

    /* renamed from: g, reason: collision with root package name */
    public final int f30571g;

    /* renamed from: h, reason: collision with root package name */
    public final int f30572h;

    /* renamed from: i, reason: collision with root package name */
    public final int f30573i;

    public zzjo(String str, long j10, boolean z5, double d7, String str2, byte[] bArr, int i10, int i11, int i12) {
        this.f30565a = str;
        this.f30566b = j10;
        this.f30567c = z5;
        this.f30568d = d7;
        this.f30569e = str2;
        this.f30570f = bArr;
        this.f30571g = i10;
        this.f30572h = i11;
        this.f30573i = i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(com.google.android.gms.internal.measurement.zzjo r9) {
        /*
            r8 = this;
            com.google.android.gms.internal.measurement.zzjo r9 = (com.google.android.gms.internal.measurement.zzjo) r9
            java.lang.String r0 = r9.f30565a
            java.lang.String r1 = r8.f30565a
            int r0 = r1.compareTo(r0)
            if (r0 == 0) goto Ld
            return r0
        Ld:
            int r0 = r9.f30571g
            r1 = -1
            r2 = 0
            r3 = 1
            int r4 = r8.f30571g
            if (r4 >= r0) goto L18
            r0 = r1
            goto L1d
        L18:
            if (r4 == r0) goto L1c
            r0 = r3
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L20
            return r0
        L20:
            if (r4 == r3) goto L99
            r0 = 2
            if (r4 == r0) goto L8f
            r0 = 3
            if (r4 == r0) goto L86
            r0 = 4
            if (r4 == r0) goto L74
            r0 = 5
            if (r4 != r0) goto L59
            byte[] r9 = r9.f30570f
            byte[] r0 = r8.f30570f
            if (r0 != r9) goto L36
            goto La4
        L36:
            if (r0 != 0) goto L3a
            goto La1
        L3a:
            if (r9 != 0) goto L3e
            goto La5
        L3e:
            r4 = r2
        L3f:
            int r5 = r9.length
            int r6 = r0.length
            int r7 = java.lang.Math.min(r6, r5)
            if (r4 >= r7) goto L52
            r5 = r0[r4]
            r6 = r9[r4]
            int r5 = r5 - r6
            if (r5 == 0) goto L4f
            return r5
        L4f:
            int r4 = r4 + 1
            goto L3f
        L52:
            if (r6 >= r5) goto L55
            return r1
        L55:
            if (r6 == r5) goto L58
            return r3
        L58:
            return r2
        L59:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 20
            r1.<init>(r0)
            java.lang.String r0 = "Invalid enum value: "
            java.lang.String r0 = A.B.j(r4, r0, r1)
            r9.<init>(r0)
            throw r9
        L74:
            java.lang.String r9 = r9.f30569e
            java.lang.String r0 = r8.f30569e
            if (r0 != r9) goto L7b
            goto La4
        L7b:
            if (r0 != 0) goto L7e
            goto La1
        L7e:
            if (r9 != 0) goto L81
            goto La5
        L81:
            int r9 = r0.compareTo(r9)
            return r9
        L86:
            double r0 = r8.f30568d
            double r2 = r9.f30568d
            int r9 = java.lang.Double.compare(r0, r2)
            return r9
        L8f:
            boolean r9 = r9.f30567c
            boolean r0 = r8.f30567c
            if (r0 != r9) goto L96
            goto La4
        L96:
            if (r0 == 0) goto La1
            goto La5
        L99:
            long r4 = r8.f30566b
            long r6 = r9.f30566b
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto La2
        La1:
            return r1
        La2:
            if (r9 != 0) goto La5
        La4:
            return r2
        La5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjo.compareTo(java.lang.Object):int");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzjo) {
            zzjo zzjoVar = (zzjo) obj;
            if (Ol.d.Q(this.f30565a, zzjoVar.f30565a)) {
                int i10 = zzjoVar.f30571g;
                int i11 = this.f30571g;
                if (i11 == i10 && this.f30572h == zzjoVar.f30572h && this.f30573i == zzjoVar.f30573i) {
                    if (i11 == 1) {
                        return this.f30566b == zzjoVar.f30566b;
                    }
                    if (i11 == 2) {
                        return this.f30567c == zzjoVar.f30567c;
                    }
                    if (i11 == 3) {
                        return this.f30568d == zzjoVar.f30568d;
                    }
                    if (i11 == 4) {
                        return Ol.d.Q(this.f30569e, zzjoVar.f30569e);
                    }
                    if (i11 == 5) {
                        return Arrays.equals(this.f30570f, zzjoVar.f30570f);
                    }
                    throw new AssertionError(A.B.j(i11, "Invalid enum value: ", new StringBuilder(String.valueOf(i11).length() + 20)));
                }
            }
        }
        return false;
    }

    public final void f(StringBuilder sb2) {
        sb2.append("Flag(");
        String str = this.f30565a;
        sb2.append(str);
        sb2.append(", ");
        int i10 = this.f30571g;
        if (i10 == 1) {
            sb2.append(this.f30566b);
        } else if (i10 == 2) {
            sb2.append(this.f30567c);
        } else if (i10 == 3) {
            sb2.append(this.f30568d);
        } else if (i10 == 4) {
            sb2.append("'");
            sb2.append((String) Preconditions.checkNotNull(this.f30569e));
            sb2.append("'");
        } else {
            if (i10 != 5) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i10).length());
                sb3.append("Invalid type: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(i10);
                throw new AssertionError(sb3.toString());
            }
            sb2.append("'");
            sb2.append(Base64.encodeToString((byte[]) Preconditions.checkNotNull(this.f30570f), 3));
            sb2.append("'");
        }
        sb2.append(", ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(this.f30572h);
        sb2.append(", ");
        sb2.append(this.f30573i);
        sb2.append(")");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        f(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f30565a;
        boolean z5 = str == null;
        int V0 = za.f.V0(20293, parcel);
        if (!z5) {
            za.f.P0(parcel, 2, str, false);
        }
        long j10 = this.f30566b;
        if (j10 != 0) {
            za.f.U0(parcel, 3, 8);
            parcel.writeLong(j10);
        }
        if (this.f30567c) {
            za.f.U0(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d7 = this.f30568d;
        if (d7 != 0.0d) {
            za.f.U0(parcel, 5, 8);
            parcel.writeDouble(d7);
        }
        String str2 = this.f30569e;
        if (str2 != null) {
            za.f.P0(parcel, 6, str2, false);
        }
        byte[] bArr = this.f30570f;
        if (bArr != null) {
            za.f.G0(parcel, 7, bArr, false);
        }
        int i11 = this.f30571g;
        if (i11 != 0) {
            za.f.U0(parcel, 8, 4);
            parcel.writeInt(i11);
        }
        int i12 = this.f30572h;
        if (i12 != 0) {
            za.f.U0(parcel, 9, 4);
            parcel.writeInt(i12);
        }
        int i13 = this.f30573i;
        if (i13 != 0) {
            za.f.U0(parcel, 10, 4);
            parcel.writeInt(i13);
        }
        za.f.W0(V0, parcel);
    }
}
