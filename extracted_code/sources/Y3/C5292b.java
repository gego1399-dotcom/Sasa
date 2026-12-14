package y3;

import Rh.C;
import java.util.Arrays;

/* renamed from: y3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5292b extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f58200b;

    public C5292b(String str, byte[] bArr) {
        super(str);
        this.f58200b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5292b.class == obj.getClass()) {
            C5292b c5292b = (C5292b) obj;
            if (this.f58224a.equals(c5292b.f58224a) && Arrays.equals(this.f58200b, c5292b.f58200b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f58200b) + C.e(527, 31, this.f58224a);
    }
}
