package y3;

import java.util.Objects;

/* renamed from: y3.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5295e extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58212b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58213c;

    /* renamed from: d, reason: collision with root package name */
    public final String f58214d;

    public C5295e(String str, String str2, String str3) {
        super("COMM");
        this.f58212b = str;
        this.f58213c = str2;
        this.f58214d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5295e.class == obj.getClass()) {
            C5295e c5295e = (C5295e) obj;
            if (Objects.equals(this.f58213c, c5295e.f58213c) && Objects.equals(this.f58212b, c5295e.f58212b) && Objects.equals(this.f58214d, c5295e.f58214d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f58212b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58213c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f58214d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": language=" + this.f58212b + ", description=" + this.f58213c + ", text=" + this.f58214d;
    }
}
