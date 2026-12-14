package od;

import androidx.room.I;
import java.util.Arrays;

/* renamed from: od.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4506k implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f53470a;

    public C4506k(byte[] bArr) {
        this.f53470a = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4506k c4506k = (C4506k) obj;
        byte[] bArr = this.f53470a;
        int length = bArr.length;
        byte[] bArr2 = c4506k.f53470a;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b7 = bArr[i10];
            byte b8 = c4506k.f53470a[i10];
            if (b7 != b8) {
                return b7 - b8;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4506k) {
            return Arrays.equals(this.f53470a, ((C4506k) obj).f53470a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f53470a);
    }

    public final String toString() {
        return I.T0(this.f53470a);
    }
}
