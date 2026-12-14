package M2;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f10059a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10060b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10061c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10062d;

    public b(String str, String str2, int i10, int i11) {
        this.f10059a = str;
        this.f10060b = str2;
        this.f10061c = i10;
        this.f10062d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10061c == bVar.f10061c && this.f10062d == bVar.f10062d && Objects.equals(this.f10059a, bVar.f10059a) && Objects.equals(this.f10060b, bVar.f10060b);
    }

    public final int hashCode() {
        return Objects.hash(this.f10059a, this.f10060b, Integer.valueOf(this.f10061c), Integer.valueOf(this.f10062d));
    }
}
