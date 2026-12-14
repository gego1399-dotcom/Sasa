package yd;

import dc.C2914i0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: yd.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5342c {

    /* renamed from: a, reason: collision with root package name */
    public final C5340a f58522a;

    /* renamed from: b, reason: collision with root package name */
    public final List f58523b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f58524c;

    public C5342c(C5340a c5340a, List list, Integer num) {
        this.f58522a = c5340a;
        this.f58523b = list;
        this.f58524c = num;
    }

    public static C2914i0 a() {
        C2914i0 c2914i0 = new C2914i0(21);
        c2914i0.f42131c = new ArrayList();
        c2914i0.f42130b = C5340a.f58517b;
        c2914i0.f42132d = null;
        return c2914i0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5342c)) {
            return false;
        }
        C5342c c5342c = (C5342c) obj;
        return this.f58522a.equals(c5342c.f58522a) && this.f58523b.equals(c5342c.f58523b) && Objects.equals(this.f58524c, c5342c.f58524c);
    }

    public final int hashCode() {
        return Objects.hash(this.f58522a, this.f58523b);
    }

    public final String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f58522a, this.f58523b, this.f58524c);
    }
}
