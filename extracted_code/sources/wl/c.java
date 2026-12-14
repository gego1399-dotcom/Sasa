package Wl;

import Rh.C;
import Vl.A;
import Vl.C1019j;
import Vl.C1022m;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final C1022m f18101a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1022m f18102b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1022m f18103c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1022m f18104d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1022m f18105e;

    static {
        C1022m c1022m = C1022m.f17163d;
        f18101a = C5200d.f("/");
        f18102b = C5200d.f("\\");
        f18103c = C5200d.f("/\\");
        f18104d = C5200d.f(".");
        f18105e = C5200d.f("..");
    }

    public static final int a(A a2) {
        C1022m c1022m = a2.f17102a;
        if (c1022m.c() != 0) {
            if (c1022m.h(0) != 47) {
                if (c1022m.h(0) == 92) {
                    if (c1022m.c() > 2 && c1022m.h(1) == 92) {
                        C1022m other = f18102b;
                        Intrinsics.d(other, "other");
                        int e10 = c1022m.e(2, other.g());
                        return e10 == -1 ? c1022m.c() : e10;
                    }
                } else if (c1022m.c() > 2 && c1022m.h(1) == 58 && c1022m.h(2) == 92) {
                    char h6 = (char) c1022m.h(0);
                    if ('a' <= h6 && h6 < '{') {
                        return 3;
                    }
                    if ('A' <= h6 && h6 < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final A b(A a2, A child, boolean z5) {
        Intrinsics.d(child, "child");
        if (a(child) != -1 || child.f() != null) {
            return child;
        }
        C1022m c2 = c(a2);
        if (c2 == null && (c2 = c(child)) == null) {
            c2 = f(A.f17101b);
        }
        C1019j c1019j = new C1019j();
        c1019j.u(a2.f17102a);
        if (c1019j.f17162b > 0) {
            c1019j.u(c2);
        }
        c1019j.u(child.f17102a);
        return d(c1019j, z5);
    }

    public static final C1022m c(A a2) {
        C1022m c1022m = a2.f17102a;
        C1022m c1022m2 = f18101a;
        if (C1022m.f(c1022m, c1022m2) != -1) {
            return c1022m2;
        }
        C1022m c1022m3 = a2.f17102a;
        C1022m c1022m4 = f18102b;
        if (C1022m.f(c1022m3, c1022m4) != -1) {
            return c1022m4;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113 A[EDGE_INSN: B:68:0x0113->B:69:0x0113 BREAK  A[LOOP:1: B:20:0x00ae->B:36:0x00ae], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final Vl.A d(Vl.C1019j r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Wl.c.d(Vl.j, boolean):Vl.A");
    }

    public static final C1022m e(byte b7) {
        if (b7 == 47) {
            return f18101a;
        }
        if (b7 == 92) {
            return f18102b;
        }
        throw new IllegalArgumentException(j0.f.f(b7, "not a directory separator: "));
    }

    public static final C1022m f(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return f18101a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return f18102b;
        }
        throw new IllegalArgumentException(C.p("not a directory separator: ", str));
    }
}
