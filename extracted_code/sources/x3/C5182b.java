package x3;

import P4.y;
import java.util.Objects;
import z2.C5372A;
import z2.InterfaceC5374C;

/* renamed from: x3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5182b implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final int f57384a;

    /* renamed from: b, reason: collision with root package name */
    public final String f57385b;

    /* renamed from: c, reason: collision with root package name */
    public final String f57386c;

    /* renamed from: d, reason: collision with root package name */
    public final String f57387d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f57388e;

    /* renamed from: f, reason: collision with root package name */
    public final int f57389f;

    public C5182b(int i10, int i11, String str, String str2, String str3, boolean z5) {
        y.k(i11 == -1 || i11 > 0);
        this.f57384a = i10;
        this.f57385b = str;
        this.f57386c = str2;
        this.f57387d = str3;
        this.f57388e = z5;
        this.f57389f = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static x3.C5182b d(java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.C5182b.d(java.util.Map):x3.b");
    }

    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        String str = this.f57386c;
        if (str != null) {
            c5372a.f58732x = str;
        }
        String str2 = this.f57385b;
        if (str2 != null) {
            c5372a.f58731w = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5182b.class == obj.getClass()) {
            C5182b c5182b = (C5182b) obj;
            if (this.f57384a == c5182b.f57384a && Objects.equals(this.f57385b, c5182b.f57385b) && Objects.equals(this.f57386c, c5182b.f57386c) && Objects.equals(this.f57387d, c5182b.f57387d) && this.f57388e == c5182b.f57388e && this.f57389f == c5182b.f57389f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f57384a) * 31;
        String str = this.f57385b;
        int hashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f57386c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f57387d;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f57388e ? 1 : 0)) * 31) + this.f57389f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f57386c + "\", genre=\"" + this.f57385b + "\", bitrate=" + this.f57384a + ", metadataInterval=" + this.f57389f;
    }
}
