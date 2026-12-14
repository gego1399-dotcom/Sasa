package I2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final long f7108a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7109b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7110c;

    public W(V v10) {
        this.f7108a = v10.f7105a;
        this.f7109b = v10.f7106b;
        this.f7110c = v10.f7107c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w6 = (W) obj;
        return this.f7108a == w6.f7108a && this.f7109b == w6.f7109b && this.f7110c == w6.f7110c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f7108a), Float.valueOf(this.f7109b), Long.valueOf(this.f7110c));
    }
}
