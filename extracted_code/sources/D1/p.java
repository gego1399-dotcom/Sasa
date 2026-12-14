package d1;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final C2830a f41699a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41700b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41701c;

    /* renamed from: d, reason: collision with root package name */
    public final int f41702d;

    /* renamed from: e, reason: collision with root package name */
    public final int f41703e;

    /* renamed from: f, reason: collision with root package name */
    public final float f41704f;

    /* renamed from: g, reason: collision with root package name */
    public final float f41705g;

    public p(C2830a c2830a, int i10, int i11, int i12, int i13, float f6, float f10) {
        this.f41699a = c2830a;
        this.f41700b = i10;
        this.f41701c = i11;
        this.f41702d = i12;
        this.f41703e = i13;
        this.f41704f = f6;
        this.f41705g = f10;
    }

    public final C5365c a(C5365c c5365c) {
        return c5365c.h((Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32) | (Float.floatToRawIntBits(this.f41704f) & 4294967295L));
    }

    public final long b(long j10, boolean z5) {
        if (z5) {
            long j11 = L.f41645b;
            if (L.b(j10, j11)) {
                return j11;
            }
        }
        int i10 = L.f41646c;
        int i11 = (int) (j10 >> 32);
        int i12 = this.f41700b;
        return D.b(i11 + i12, ((int) (j10 & 4294967295L)) + i12);
    }

    public final C5365c c(C5365c c5365c) {
        float f6 = -this.f41704f;
        return c5365c.h((Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L));
    }

    public final int d(int i10) {
        int i11 = this.f41701c;
        int i12 = this.f41700b;
        return androidx.room.I.U(i10, i12, i11) - i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f41699a, pVar.f41699a) && this.f41700b == pVar.f41700b && this.f41701c == pVar.f41701c && this.f41702d == pVar.f41702d && this.f41703e == pVar.f41703e && Float.compare(this.f41704f, pVar.f41704f) == 0 && Float.compare(this.f41705g, pVar.f41705g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f41705g) + AbstractC0032a.c(this.f41704f, A.B.e(this.f41703e, A.B.e(this.f41702d, A.B.e(this.f41701c, A.B.e(this.f41700b, this.f41699a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f41699a);
        sb2.append(", startIndex=");
        sb2.append(this.f41700b);
        sb2.append(", endIndex=");
        sb2.append(this.f41701c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f41702d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f41703e);
        sb2.append(", top=");
        sb2.append(this.f41704f);
        sb2.append(", bottom=");
        return AbstractC0032a.g(sb2, this.f41705g, ')');
    }
}
