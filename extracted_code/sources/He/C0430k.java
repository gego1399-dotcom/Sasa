package He;

/* renamed from: He.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0430k {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0429j f6476a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0429j f6477b;

    /* renamed from: c, reason: collision with root package name */
    public final double f6478c;

    public C0430k(EnumC0429j enumC0429j, EnumC0429j enumC0429j2, double d7) {
        this.f6476a = enumC0429j;
        this.f6477b = enumC0429j2;
        this.f6478c = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0430k)) {
            return false;
        }
        C0430k c0430k = (C0430k) obj;
        return this.f6476a == c0430k.f6476a && this.f6477b == c0430k.f6477b && Double.compare(this.f6478c, c0430k.f6478c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f6478c) + ((this.f6477b.hashCode() + (this.f6476a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f6476a + ", crashlytics=" + this.f6477b + ", sessionSamplingRate=" + this.f6478c + ')';
    }
}
