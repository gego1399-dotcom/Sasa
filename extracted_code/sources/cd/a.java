package Cd;

import androidx.room.I;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f2686a;

    public a(int i10, byte[] bArr) {
        byte[] bArr2 = new byte[i10];
        this.f2686a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
    }

    public static a a(byte[] bArr) {
        if (bArr != null) {
            return new a(bArr.length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f2686a, this.f2686a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2686a);
    }

    public final String toString() {
        return "Bytes(" + I.T0(this.f2686a) + ")";
    }
}
