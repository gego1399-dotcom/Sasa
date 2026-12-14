package y3;

import Rh.C;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class p extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58238b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58239c;

    public p(String str, String str2, String str3) {
        super(str);
        this.f58238b = str2;
        this.f58239c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f58224a.equals(pVar.f58224a) && Objects.equals(this.f58238b, pVar.f58238b) && Objects.equals(this.f58239c, pVar.f58239c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int e10 = C.e(527, 31, this.f58224a);
        String str = this.f58238b;
        int hashCode = (e10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58239c;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": url=" + this.f58239c;
    }
}
