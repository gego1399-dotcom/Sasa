package y3;

import java.util.Arrays;
import java.util.Objects;
import z2.C5372A;

/* renamed from: y3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5291a extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58196b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58197c;

    /* renamed from: d, reason: collision with root package name */
    public final int f58198d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f58199e;

    public C5291a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f58196b = str;
        this.f58197c = str2;
        this.f58198d = i10;
        this.f58199e = bArr;
    }

    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        c5372a.a(this.f58198d, this.f58199e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5291a.class == obj.getClass()) {
            C5291a c5291a = (C5291a) obj;
            if (this.f58198d == c5291a.f58198d && Objects.equals(this.f58196b, c5291a.f58196b) && Objects.equals(this.f58197c, c5291a.f58197c) && Arrays.equals(this.f58199e, c5291a.f58199e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f58198d) * 31;
        String str = this.f58196b;
        int hashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58197c;
        return Arrays.hashCode(this.f58199e) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": mimeType=" + this.f58196b + ", description=" + this.f58197c;
    }
}
