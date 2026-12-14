package y3;

import java.util.Objects;

/* renamed from: y3.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5302l extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58226b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58227c;

    /* renamed from: d, reason: collision with root package name */
    public final String f58228d;

    public C5302l(String str, String str2, String str3) {
        super("----");
        this.f58226b = str;
        this.f58227c = str2;
        this.f58228d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5302l.class == obj.getClass()) {
            C5302l c5302l = (C5302l) obj;
            if (Objects.equals(this.f58227c, c5302l.f58227c) && Objects.equals(this.f58226b, c5302l.f58226b) && Objects.equals(this.f58228d, c5302l.f58228d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f58226b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58227c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f58228d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": domain=" + this.f58226b + ", description=" + this.f58227c;
    }
}
