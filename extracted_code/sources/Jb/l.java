package jb;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final gb.c f50006a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f50007b;

    public l(gb.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f50006a = cVar;
        this.f50007b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f50006a.equals(lVar.f50006a)) {
            return Arrays.equals(this.f50007b, lVar.f50007b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f50006a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f50007b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f50006a + ", bytes=[...]}";
    }
}
