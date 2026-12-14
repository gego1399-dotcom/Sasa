package yd;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: yd.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5340a {

    /* renamed from: b, reason: collision with root package name */
    public static final C5340a f58517b = new C5340a(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a, reason: collision with root package name */
    public final Map f58518a;

    public C5340a(Map map) {
        this.f58518a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5340a) {
            return this.f58518a.equals(((C5340a) obj).f58518a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58518a.hashCode();
    }

    public final String toString() {
        return this.f58518a.toString();
    }
}
