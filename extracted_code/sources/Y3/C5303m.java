package y3;

import java.util.Arrays;

/* renamed from: y3.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5303m extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final int f58229b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58230c;

    /* renamed from: d, reason: collision with root package name */
    public final int f58231d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f58232e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f58233f;

    public C5303m(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        super("MLLT");
        this.f58229b = i10;
        this.f58230c = i11;
        this.f58231d = i12;
        this.f58232e = iArr;
        this.f58233f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5303m.class == obj.getClass()) {
            C5303m c5303m = (C5303m) obj;
            if (this.f58229b == c5303m.f58229b && this.f58230c == c5303m.f58230c && this.f58231d == c5303m.f58231d && Arrays.equals(this.f58232e, c5303m.f58232e) && Arrays.equals(this.f58233f, c5303m.f58233f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f58233f) + ((Arrays.hashCode(this.f58232e) + ((((((527 + this.f58229b) * 31) + this.f58230c) * 31) + this.f58231d) * 31)) * 31);
    }
}
