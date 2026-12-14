package Wl;

import U.m;
import Vl.A;
import Vl.AbstractC1011b;
import Vl.I;
import Vl.K;
import Vl.o;
import Vl.p;
import Vl.v;
import Vl.w;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class e extends p {

    /* renamed from: e, reason: collision with root package name */
    public static final A f18109e;

    /* renamed from: b, reason: collision with root package name */
    public final ClassLoader f18110b;

    /* renamed from: c, reason: collision with root package name */
    public final p f18111c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f18112d;

    static {
        String str = A.f17101b;
        f18109e = V2.f.k("/");
    }

    public e(ClassLoader classLoader) {
        w systemFileSystem = p.f17179a;
        Intrinsics.d(systemFileSystem, "systemFileSystem");
        this.f18110b = classLoader;
        this.f18111c = systemFileSystem;
        this.f18112d = LazyKt.lazy(new m(13, this));
    }

    @Override // Vl.p
    public final I a(A file) {
        Intrinsics.d(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // Vl.p
    public final void b(A source, A target) {
        Intrinsics.d(source, "source");
        Intrinsics.d(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // Vl.p
    public final void c(A dir) {
        Intrinsics.d(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // Vl.p
    public final void d(A path) {
        Intrinsics.d(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // Vl.p
    public final List g(A a2) {
        int collectionSizeOrDefault;
        A a10 = f18109e;
        a10.getClass();
        String s6 = c.b(a10, a2, true).c(a10).f17102a.s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z5 = false;
        for (Pair pair : (List) this.f18112d.getValue()) {
            p pVar = (p) pair.f50799a;
            A a11 = (A) pair.f50800b;
            try {
                List g8 = pVar.g(a11.d(s6));
                ArrayList arrayList = new ArrayList();
                for (Object obj : g8) {
                    if (V2.f.i((A) obj)) {
                        arrayList.add(obj);
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    A a12 = (A) it.next();
                    Intrinsics.d(a12, "<this>");
                    arrayList2.add(a10.d(kotlin.text.p.j1(StringsKt.N1(a12.f17102a.s(), a11.f17102a.s()), '\\', '/')));
                }
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, arrayList2);
                z5 = true;
            } catch (IOException unused) {
            }
        }
        if (z5) {
            return CollectionsKt.G0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + a2);
    }

    @Override // Vl.p
    public final o i(A path) {
        Intrinsics.d(path, "path");
        if (!V2.f.i(path)) {
            return null;
        }
        A a2 = f18109e;
        a2.getClass();
        String s6 = c.b(a2, path, true).c(a2).f17102a.s();
        for (Pair pair : (List) this.f18112d.getValue()) {
            o i10 = ((p) pair.f50799a).i(((A) pair.f50800b).d(s6));
            if (i10 != null) {
                return i10;
            }
        }
        return null;
    }

    @Override // Vl.p
    public final v j(A a2) {
        if (!V2.f.i(a2)) {
            throw new FileNotFoundException("file not found: " + a2);
        }
        A a10 = f18109e;
        a10.getClass();
        String s6 = c.b(a10, a2, true).c(a10).f17102a.s();
        for (Pair pair : (List) this.f18112d.getValue()) {
            try {
                return ((p) pair.f50799a).j(((A) pair.f50800b).d(s6));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + a2);
    }

    @Override // Vl.p
    public final I k(A file) {
        Intrinsics.d(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // Vl.p
    public final K l(A file) {
        Intrinsics.d(file, "file");
        if (!V2.f.i(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        A a2 = f18109e;
        a2.getClass();
        URL resource = this.f18110b.getResource(c.b(a2, file, false).c(a2).f17102a.s());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection openConnection = resource.openConnection();
        if (openConnection instanceof JarURLConnection) {
            ((JarURLConnection) openConnection).setUseCaches(false);
        }
        InputStream inputStream = openConnection.getInputStream();
        Intrinsics.c(inputStream, "getInputStream(...)");
        return AbstractC1011b.i(inputStream);
    }
}
