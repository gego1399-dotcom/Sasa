package fk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Class f44780a;

    /* renamed from: b, reason: collision with root package name */
    public final Ml.g f44781b;

    public c(Class cls, Ml.g gVar) {
        this.f44780a = cls;
        this.f44781b = gVar;
    }

    public final Ml.g a() {
        return this.f44781b;
    }

    public final String b() {
        return p.j1(this.f44780a.getName(), '.', '/').concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return Intrinsics.areEqual(this.f44780a, ((c) obj).f44780a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44780a.hashCode();
    }

    public final String toString() {
        return c.class.getName() + ": " + this.f44780a;
    }
}
