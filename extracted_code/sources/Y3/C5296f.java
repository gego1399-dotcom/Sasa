package y3;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: y3.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5296f extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58215b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58216c;

    /* renamed from: d, reason: collision with root package name */
    public final String f58217d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f58218e;

    public C5296f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f58215b = str;
        this.f58216c = str2;
        this.f58217d = str3;
        this.f58218e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5296f.class == obj.getClass()) {
            C5296f c5296f = (C5296f) obj;
            if (Objects.equals(this.f58215b, c5296f.f58215b) && Objects.equals(this.f58216c, c5296f.f58216c) && Objects.equals(this.f58217d, c5296f.f58217d) && Arrays.equals(this.f58218e, c5296f.f58218e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f58215b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58216c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f58217d;
        return Arrays.hashCode(this.f58218e) + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": mimeType=" + this.f58215b + ", filename=" + this.f58216c + ", description=" + this.f58217d;
    }
}
