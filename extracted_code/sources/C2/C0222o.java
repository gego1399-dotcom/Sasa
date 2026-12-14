package C2;

import ci.C1636m;

/* renamed from: C2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0222o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2355a;

    /* renamed from: b, reason: collision with root package name */
    public C1636m f2356b = new C1636m();

    /* renamed from: c, reason: collision with root package name */
    public boolean f2357c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2358d;

    public C0222o(Object obj) {
        this.f2355a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0222o.class != obj.getClass()) {
            return false;
        }
        return this.f2355a.equals(((C0222o) obj).f2355a);
    }

    public final int hashCode() {
        return this.f2355a.hashCode();
    }
}
