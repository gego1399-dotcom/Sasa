package Jh;

import A.B;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f8494a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8495b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8496c;

    public a(String str, String str2) {
        this.f8494a = str;
        this.f8495b = null;
        this.f8496c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f8494a.equals(aVar.f8494a)) {
            return this.f8496c.equals(aVar.f8496c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8496c.hashCode() + (this.f8494a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DartEntrypoint( bundle path: ");
        sb2.append(this.f8494a);
        sb2.append(", function: ");
        return B.q(sb2, this.f8496c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f8494a = str;
        this.f8495b = str2;
        this.f8496c = str3;
    }
}
