package wd;

import Rh.C;
import java.util.Objects;
import od.AbstractC4497b;

/* renamed from: wd.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5102c extends AbstractC4497b {

    /* renamed from: b, reason: collision with root package name */
    public final int f57020b;

    /* renamed from: c, reason: collision with root package name */
    public final C5101b f57021c;

    public C5102c(int i10, C5101b c5101b) {
        this.f57020b = i10;
        this.f57021c = c5101b;
    }

    public final int c() {
        C5101b c5101b = C5101b.f57018e;
        int i10 = this.f57020b;
        C5101b c5101b2 = this.f57021c;
        if (c5101b2 == c5101b) {
            return i10;
        }
        if (c5101b2 != C5101b.f57015b && c5101b2 != C5101b.f57016c && c5101b2 != C5101b.f57017d) {
            throw new IllegalStateException("Unknown variant");
        }
        return i10 + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5102c)) {
            return false;
        }
        C5102c c5102c = (C5102c) obj;
        return c5102c.c() == c() && c5102c.f57021c == this.f57021c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f57020b), this.f57021c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb2.append(this.f57021c);
        sb2.append(", ");
        return C.k(this.f57020b, "-byte tags)", sb2);
    }
}
