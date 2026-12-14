package Vl;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class A implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final String f17101b;

    /* renamed from: a, reason: collision with root package name */
    public final C1022m f17102a;

    static {
        String separator = File.separator;
        Intrinsics.c(separator, "separator");
        f17101b = separator;
    }

    public A(C1022m bytes) {
        Intrinsics.d(bytes, "bytes");
        this.f17102a = bytes;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int a2 = Wl.c.a(this);
        C1022m c1022m = this.f17102a;
        if (a2 == -1) {
            a2 = 0;
        } else if (a2 < c1022m.c() && c1022m.h(a2) == 92) {
            a2++;
        }
        int c2 = c1022m.c();
        int i10 = a2;
        while (a2 < c2) {
            if (c1022m.h(a2) == 47 || c1022m.h(a2) == 92) {
                arrayList.add(c1022m.m(i10, a2));
                i10 = a2 + 1;
            }
            a2++;
        }
        if (i10 < c1022m.c()) {
            arrayList.add(c1022m.m(i10, c1022m.c()));
        }
        return arrayList;
    }

    public final A b() {
        C1022m c1022m = Wl.c.f18104d;
        C1022m c1022m2 = this.f17102a;
        if (Intrinsics.areEqual(c1022m2, c1022m)) {
            return null;
        }
        C1022m c1022m3 = Wl.c.f18101a;
        if (Intrinsics.areEqual(c1022m2, c1022m3)) {
            return null;
        }
        C1022m prefix = Wl.c.f18102b;
        if (Intrinsics.areEqual(c1022m2, prefix)) {
            return null;
        }
        C1022m suffix = Wl.c.f18105e;
        c1022m2.getClass();
        Intrinsics.d(suffix, "suffix");
        int c2 = c1022m2.c();
        byte[] bArr = suffix.f17164a;
        if (c1022m2.k(c2 - bArr.length, suffix, bArr.length) && (c1022m2.c() == 2 || c1022m2.k(c1022m2.c() - 3, c1022m3, 1) || c1022m2.k(c1022m2.c() - 3, prefix, 1))) {
            return null;
        }
        int j10 = C1022m.j(c1022m2, c1022m3);
        if (j10 == -1) {
            j10 = C1022m.j(c1022m2, prefix);
        }
        if (j10 == 2 && f() != null) {
            if (c1022m2.c() == 3) {
                return null;
            }
            return new A(C1022m.n(c1022m2, 0, 3, 1));
        }
        if (j10 == 1) {
            Intrinsics.d(prefix, "prefix");
            if (c1022m2.k(0, prefix, prefix.c())) {
                return null;
            }
        }
        if (j10 != -1 || f() == null) {
            return j10 == -1 ? new A(c1022m) : j10 == 0 ? new A(C1022m.n(c1022m2, 0, 1, 1)) : new A(C1022m.n(c1022m2, 0, j10, 1));
        }
        if (c1022m2.c() == 2) {
            return null;
        }
        return new A(C1022m.n(c1022m2, 0, 2, 1));
    }

    public final A c(A other) {
        Intrinsics.d(other, "other");
        C1022m c1022m = other.f17102a;
        int a2 = Wl.c.a(this);
        C1022m c1022m2 = this.f17102a;
        A a10 = a2 == -1 ? null : new A(c1022m2.m(0, a2));
        int a11 = Wl.c.a(other);
        if (!Intrinsics.areEqual(a10, a11 != -1 ? new A(c1022m.m(0, a11)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList a12 = a();
        ArrayList a13 = other.a();
        int min = Math.min(a12.size(), a13.size());
        int i10 = 0;
        while (i10 < min && Intrinsics.areEqual(a12.get(i10), a13.get(i10))) {
            i10++;
        }
        if (i10 == min && c1022m2.c() == c1022m.c()) {
            return V2.f.k(".");
        }
        if (a13.subList(i10, a13.size()).indexOf(Wl.c.f18105e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(c1022m, Wl.c.f18104d)) {
            return this;
        }
        C1019j c1019j = new C1019j();
        C1022m c2 = Wl.c.c(other);
        if (c2 == null && (c2 = Wl.c.c(this)) == null) {
            c2 = Wl.c.f(f17101b);
        }
        int size = a13.size();
        for (int i11 = i10; i11 < size; i11++) {
            c1019j.u(Wl.c.f18105e);
            c1019j.u(c2);
        }
        int size2 = a12.size();
        while (i10 < size2) {
            c1019j.u((C1022m) a12.get(i10));
            c1019j.u(c2);
            i10++;
        }
        return Wl.c.d(c1019j, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        A other = (A) obj;
        Intrinsics.d(other, "other");
        return this.f17102a.compareTo(other.f17102a);
    }

    public final A d(String child) {
        Intrinsics.d(child, "child");
        C1019j c1019j = new C1019j();
        c1019j.i0(child);
        return Wl.c.b(this, Wl.c.d(c1019j, false), false);
    }

    public final Path e() {
        Path path = Paths.get(this.f17102a.s(), new String[0]);
        Intrinsics.c(path, "get(...)");
        return path;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof A) && Intrinsics.areEqual(((A) obj).f17102a, this.f17102a);
    }

    public final Character f() {
        C1022m c1022m = Wl.c.f18101a;
        C1022m c1022m2 = this.f17102a;
        if (C1022m.f(c1022m2, c1022m) != -1 || c1022m2.c() < 2 || c1022m2.h(1) != 58) {
            return null;
        }
        char h6 = (char) c1022m2.h(0);
        if (('a' > h6 || h6 >= '{') && ('A' > h6 || h6 >= '[')) {
            return null;
        }
        return Character.valueOf(h6);
    }

    public final int hashCode() {
        return this.f17102a.hashCode();
    }

    public final File toFile() {
        return new File(this.f17102a.s());
    }

    public final String toString() {
        return this.f17102a.s();
    }
}
