package Rd;

import java.util.List;

/* renamed from: Rd.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794c0 extends H0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14115a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14116b;

    /* renamed from: c, reason: collision with root package name */
    public final List f14117c;

    public C0794c0(String str, int i10, List list) {
        this.f14115a = str;
        this.f14116b = i10;
        this.f14117c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H0) {
            C0794c0 c0794c0 = (C0794c0) ((H0) obj);
            if (this.f14115a.equals(c0794c0.f14115a) && this.f14116b == c0794c0.f14116b && this.f14117c.equals(c0794c0.f14117c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f14115a.hashCode() ^ 1000003) * 1000003) ^ this.f14116b) * 1000003) ^ this.f14117c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f14115a + ", importance=" + this.f14116b + ", frames=" + this.f14117c + "}";
    }
}
