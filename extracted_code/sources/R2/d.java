package R2;

import P4.y;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f13259a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13260b;

    /* renamed from: c, reason: collision with root package name */
    public final double f13261c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13262d;

    public d(double d7, String str) {
        this.f13259a = str;
        this.f13260b = 2;
        this.f13261c = d7;
        this.f13262d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f13260b == dVar.f13260b && Double.compare(this.f13261c, dVar.f13261c) == 0 && Objects.equals(this.f13259a, dVar.f13259a) && Objects.equals(this.f13262d, dVar.f13262d);
    }

    public final int hashCode() {
        return Objects.hash(this.f13259a, Integer.valueOf(this.f13260b), Double.valueOf(this.f13261c), this.f13262d);
    }

    public d(String str, String str2, int i10) {
        boolean z5 = true;
        if (i10 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z5 = false;
        }
        y.x(z5);
        this.f13259a = str;
        this.f13260b = i10;
        this.f13262d = str2;
        this.f13261c = 0.0d;
    }
}
