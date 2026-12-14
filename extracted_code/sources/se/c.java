package se;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f54873a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f54874b;

    public c(String str, Map map) {
        this.f54873a = str;
        this.f54874b = map;
    }

    public static c a(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f54873a.equals(cVar.f54873a) && this.f54874b.equals(cVar.f54874b);
    }

    public final int hashCode() {
        return this.f54874b.hashCode() + (this.f54873a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f54873a + ", properties=" + this.f54874b.values() + "}";
    }
}
