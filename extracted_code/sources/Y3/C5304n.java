package y3;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: y3.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5304n extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58234b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f58235c;

    public C5304n(String str, byte[] bArr) {
        super("PRIV");
        this.f58234b = str;
        this.f58235c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5304n.class == obj.getClass()) {
            C5304n c5304n = (C5304n) obj;
            if (Objects.equals(this.f58234b, c5304n.f58234b) && Arrays.equals(this.f58235c, c5304n.f58235c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f58234b;
        return Arrays.hashCode(this.f58235c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": owner=" + this.f58234b;
    }
}
