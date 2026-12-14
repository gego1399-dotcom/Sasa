package Vl;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class p implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public static final w f17179a;

    static {
        w wVar;
        try {
            Class.forName("java.nio.file.Files");
            wVar = new x();
        } catch (ClassNotFoundException unused) {
            wVar = new w();
        }
        f17179a = wVar;
        String str = A.f17101b;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.c(property, "getProperty(...)");
        V2.f.k(property);
        ClassLoader classLoader = Wl.e.class.getClassLoader();
        Intrinsics.c(classLoader, "getClassLoader(...)");
        new Wl.e(classLoader);
    }

    public abstract I a(A a2);

    public abstract void b(A a2, A a10);

    public abstract void c(A a2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public abstract void d(A a2);

    public final void e(A path) {
        Intrinsics.d(path, "path");
        d(path);
    }

    public final boolean f(A path) {
        Intrinsics.d(path, "path");
        return i(path) != null;
    }

    public abstract List g(A a2);

    public final o h(A path) {
        Intrinsics.d(path, "path");
        o i10 = i(path);
        if (i10 != null) {
            return i10;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public abstract o i(A a2);

    public abstract v j(A a2);

    public abstract I k(A a2);

    public abstract K l(A a2);
}
