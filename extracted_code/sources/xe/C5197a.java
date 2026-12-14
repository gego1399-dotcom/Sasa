package xe;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xe.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5197a {

    /* renamed from: a, reason: collision with root package name */
    public final String f57508a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f57509b;

    public C5197a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f57508a = str;
        this.f57509b = arrayList;
    }

    public static C5197a a(String str, ArrayList arrayList) {
        return new C5197a(str, arrayList);
    }

    public final List b() {
        return this.f57509b;
    }

    public final String c() {
        return this.f57508a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5197a)) {
            return false;
        }
        C5197a c5197a = (C5197a) obj;
        return this.f57508a.equals(c5197a.f57508a) && this.f57509b.equals(c5197a.f57509b);
    }

    public final int hashCode() {
        return ((this.f57508a.hashCode() ^ 1000003) * 1000003) ^ this.f57509b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f57508a + ", usedDates=" + this.f57509b + "}";
    }
}
