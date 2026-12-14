package androidx.compose.ui.graphics.painter;

import A.B;
import A0.C0064h;
import A0.C0070n;
import C0.d;
import F0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import q1.n;
import q1.r;
import q1.s;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "LF0/a;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BitmapPainter extends a {

    /* renamed from: e, reason: collision with root package name */
    public final C0064h f20899e;

    /* renamed from: f, reason: collision with root package name */
    public final long f20900f;

    /* renamed from: g, reason: collision with root package name */
    public final int f20901g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final long f20902h;

    /* renamed from: i, reason: collision with root package name */
    public float f20903i;

    /* renamed from: j, reason: collision with root package name */
    public C0070n f20904j;

    public BitmapPainter(C0064h c0064h) {
        int i10;
        int i11;
        long width = (c0064h.f300a.getWidth() << 32) | (c0064h.f300a.getHeight() & 4294967295L);
        this.f20899e = c0064h;
        this.f20900f = width;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i10 = (int) (width >> 32)) < 0 || (i11 = (int) (width & 4294967295L)) < 0 || i10 > c0064h.f300a.getWidth() || i11 > c0064h.f300a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f20902h = width;
        this.f20903i = 1.0f;
    }

    @Override // F0.a
    public final void a(float f6) {
        this.f20903i = f6;
    }

    @Override // F0.a
    public final void b(C0070n c0070n) {
        this.f20904j = c0070n;
    }

    @Override // F0.a
    public final long d() {
        return s.k(this.f20902h);
    }

    @Override // F0.a
    public final void e(d dVar) {
        int round = Math.round(Float.intBitsToFloat((int) (dVar.d() >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (dVar.d() & 4294967295L)));
        d.w(dVar, this.f20899e, this.f20900f, (round << 32) | (round2 & 4294967295L), this.f20903i, this.f20904j, this.f20901g, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        return Intrinsics.areEqual(this.f20899e, bitmapPainter.f20899e) && n.a(0L, 0L) && r.a(this.f20900f, bitmapPainter.f20900f) && this.f20901g == bitmapPainter.f20901g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20901g) + B.f(B.f(this.f20899e.hashCode() * 31, 31, 0L), 31, this.f20900f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f20899e);
        sb2.append(", srcOffset=");
        sb2.append((Object) n.d(0L));
        sb2.append(", srcSize=");
        sb2.append((Object) r.b(this.f20900f));
        sb2.append(", filterQuality=");
        int i10 = this.f20901g;
        sb2.append((Object) (i10 == 0 ? "None" : i10 == 1 ? "Low" : i10 == 2 ? "Medium" : i10 == 3 ? "High" : "Unknown"));
        sb2.append(')');
        return sb2.toString();
    }
}
