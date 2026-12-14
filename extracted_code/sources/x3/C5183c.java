package x3;

import Rh.C;
import j0.f;
import java.util.Arrays;
import z2.C5372A;
import z2.InterfaceC5374C;

/* renamed from: x3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5183c implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f57390a;

    /* renamed from: b, reason: collision with root package name */
    public final String f57391b;

    /* renamed from: c, reason: collision with root package name */
    public final String f57392c;

    public C5183c(byte[] bArr, String str, String str2) {
        this.f57390a = bArr;
        this.f57391b = str;
        this.f57392c = str2;
    }

    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        String str = this.f57391b;
        if (str != null) {
            c5372a.f58712a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5183c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f57390a, ((C5183c) obj).f57390a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f57390a);
    }

    public final String toString() {
        return C.k(this.f57390a.length, "\"", f.p("ICY: title=\"", this.f57391b, "\", url=\"", this.f57392c, "\", rawMetadata.length=\""));
    }
}
