package O1;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public String f11010a;

    /* renamed from: b, reason: collision with root package name */
    public String f11011b;

    /* renamed from: c, reason: collision with root package name */
    public List f11012c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equals(this.f11010a, cVar.f11010a) && Objects.equals(this.f11011b, cVar.f11011b) && Objects.equals(this.f11012c, cVar.f11012c);
    }

    public final int hashCode() {
        return Objects.hash(this.f11010a, this.f11011b, this.f11012c);
    }
}
