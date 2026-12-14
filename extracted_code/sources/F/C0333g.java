package F;

import dl.C3029F;
import dl.C3056n;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: F.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0333g {

    /* renamed from: a, reason: collision with root package name */
    public final M.d f4661a;

    /* renamed from: b, reason: collision with root package name */
    public final C3056n f4662b;

    public C0333g(M.d dVar, C3056n c3056n) {
        this.f4661a = dVar;
        this.f4662b = c3056n;
    }

    public final String toString() {
        String str;
        C3056n c3056n = this.f4662b;
        C3029F c3029f = (C3029F) c3056n.f43017e.get(C3029F.f42930b);
        String str2 = c3029f != null ? c3029f.f42931a : null;
        StringBuilder sb2 = new StringBuilder("Request@");
        int hashCode = hashCode();
        androidx.room.I.P(16);
        String num = Integer.toString(hashCode, 16);
        Intrinsics.c(num, "toString(...)");
        sb2.append(num);
        if (str2 == null || (str = A.B.m("[", str2, "](")) == null) {
            str = "(";
        }
        sb2.append(str);
        sb2.append("currentBounds()=");
        sb2.append(this.f4661a.invoke());
        sb2.append(", continuation=");
        sb2.append(c3056n);
        sb2.append(')');
        return sb2.toString();
    }
}
