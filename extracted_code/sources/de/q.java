package de;

import io.sentry.android.core.C3806b0;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public String f42441a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f42442b;

    /* renamed from: c, reason: collision with root package name */
    public String f42443c;

    public final void a(C3806b0 c3806b0) {
        if (c3806b0 == null) {
            return;
        }
        this.f42441a = c3806b0.f48327a + ":" + c3806b0.f48328b;
        this.f42442b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f42442b == qVar.f42442b && this.f42441a.equals(qVar.f42441a)) {
            return this.f42443c.equals(qVar.f42443c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f42443c.hashCode() + (((this.f42441a.hashCode() * 31) + (this.f42442b ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("http");
        sb2.append(this.f42442b ? "s" : "");
        sb2.append("://");
        sb2.append(this.f42441a);
        return sb2.toString();
    }
}
