package D2;

import A.B;
import C2.P;
import P4.y;
import Rh.C;
import androidx.room.I;
import java.util.ArrayList;
import java.util.Arrays;
import jd.C3937e;
import mi.AbstractC4307q;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class b implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final String f3159a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3160b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3161c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3162d;

    public b(String str, byte[] bArr, int i10, int i11) {
        boolean z5;
        byte b7;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i11 == 23 && bArr.length == 4) {
                    z5 = true;
                }
                y.k(z5);
                break;
            case "auxiliary.tracks.interleaved":
                if (i11 == 75 && bArr.length == 1 && ((b7 = bArr[0]) == 0 || b7 == 1)) {
                    z5 = true;
                }
                y.k(z5);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i11 == 78 && bArr.length == 8) {
                    z5 = true;
                }
                y.k(z5);
                break;
            case "auxiliary.tracks.map":
                y.k(i11 == 0);
                break;
        }
        this.f3159a = str;
        this.f3160b = bArr;
        this.f3161c = i10;
        this.f3162d = i11;
    }

    public final ArrayList d() {
        y.w("Metadata is not an auxiliary tracks map", this.f3159a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f3160b;
        byte b7 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b7; i10++) {
            arrayList.add(Integer.valueOf(bArr[i10 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f3159a.equals(bVar.f3159a) && Arrays.equals(this.f3160b, bVar.f3160b) && this.f3161c == bVar.f3161c && this.f3162d == bVar.f3162d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC4307q.d(C.e(527, 31, this.f3159a), 31, this.f3160b) + this.f3161c) * 31) + this.f3162d;
    }

    public final String toString() {
        String sb2;
        String str = this.f3159a;
        byte[] bArr = this.f3160b;
        int i10 = this.f3162d;
        if (i10 == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d7 = d();
                StringBuilder m = j0.f.m("track types = ");
                a.q().f(m, d7);
                sb2 = m.toString();
            }
            String str2 = P.f2293a;
            sb2 = C3937e.a().h().d(bArr);
        } else if (i10 == 1) {
            sb2 = P.s(bArr);
        } else if (i10 == 23) {
            y.g("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
            sb2 = String.valueOf(Float.intBitsToFloat(I.b1(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i10 == 67) {
            y.g("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
            sb2 = String.valueOf(I.b1(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i10 != 75) {
            if (i10 == 78) {
                sb2 = String.valueOf(new C2.y(bArr).F());
            }
            String str22 = P.f2293a;
            sb2 = C3937e.a().h().d(bArr);
        } else {
            sb2 = String.valueOf(Byte.toUnsignedInt(bArr[0]));
        }
        return B.B("mdta: key=", str, ", value=", sb2);
    }
}
