package Rd;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class I extends y0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13982a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f13983b;

    public I(String str, byte[] bArr) {
        this.f13982a = str;
        this.f13983b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y0) {
            y0 y0Var = (y0) obj;
            I i10 = (I) y0Var;
            if (this.f13982a.equals(i10.f13982a)) {
                if (Arrays.equals(this.f13983b, y0Var instanceof I ? ((I) y0Var).f13983b : i10.f13983b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f13982a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13983b);
    }

    public final String toString() {
        return "File{filename=" + this.f13982a + ", contents=" + Arrays.toString(this.f13983b) + "}";
    }
}
