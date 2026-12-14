package D;

import A0.C0059c;
import A0.C0064h;
import A0.C0067k;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: D.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0244q {

    /* renamed from: a, reason: collision with root package name */
    public C0064h f2979a = null;

    /* renamed from: b, reason: collision with root package name */
    public C0059c f2980b = null;

    /* renamed from: c, reason: collision with root package name */
    public C0.b f2981c = null;

    /* renamed from: d, reason: collision with root package name */
    public C0067k f2982d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0244q)) {
            return false;
        }
        C0244q c0244q = (C0244q) obj;
        return Intrinsics.areEqual(this.f2979a, c0244q.f2979a) && Intrinsics.areEqual(this.f2980b, c0244q.f2980b) && Intrinsics.areEqual(this.f2981c, c0244q.f2981c) && Intrinsics.areEqual(this.f2982d, c0244q.f2982d);
    }

    public final int hashCode() {
        C0064h c0064h = this.f2979a;
        int hashCode = (c0064h == null ? 0 : c0064h.hashCode()) * 31;
        C0059c c0059c = this.f2980b;
        int hashCode2 = (hashCode + (c0059c == null ? 0 : c0059c.hashCode())) * 31;
        C0.b bVar = this.f2981c;
        int hashCode3 = (hashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        C0067k c0067k = this.f2982d;
        return hashCode3 + (c0067k != null ? c0067k.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f2979a + ", canvas=" + this.f2980b + ", canvasDrawScope=" + this.f2981c + ", borderPath=" + this.f2982d + ')';
    }
}
