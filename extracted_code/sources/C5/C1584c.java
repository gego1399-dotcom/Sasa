package c5;

import Vl.A;
import Vl.I;
import Vl.K;
import Vl.o;
import Vl.p;
import Vl.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* renamed from: c5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1584c extends p {

    /* renamed from: b, reason: collision with root package name */
    public final p f23550b;

    public C1584c(p delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f23550b = delegate;
    }

    @Override // Vl.p
    public final I a(A file) {
        Intrinsics.d(file, "file");
        return this.f23550b.a(file);
    }

    @Override // Vl.p
    public final void b(A source, A target) {
        Intrinsics.d(source, "source");
        Intrinsics.d(target, "target");
        this.f23550b.b(source, target);
    }

    @Override // Vl.p
    public final void c(A dir) {
        Intrinsics.d(dir, "dir");
        this.f23550b.c(dir);
    }

    @Override // Vl.p, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23550b.close();
    }

    @Override // Vl.p
    public final void d(A path) {
        Intrinsics.d(path, "path");
        this.f23550b.d(path);
    }

    @Override // Vl.p
    public final List g(A a2) {
        List<A> g8 = this.f23550b.g(a2);
        ArrayList arrayList = new ArrayList();
        for (A path : g8) {
            Intrinsics.d(path, "path");
            arrayList.add(path);
        }
        kotlin.collections.p.m(arrayList);
        return arrayList;
    }

    @Override // Vl.p
    public final o i(A path) {
        Intrinsics.d(path, "path");
        o i10 = this.f23550b.i(path);
        if (i10 == null) {
            return null;
        }
        A a2 = (A) i10.f17173d;
        if (a2 == null) {
            return i10;
        }
        boolean z5 = i10.f17171b;
        boolean z6 = i10.f17172c;
        Long l10 = (Long) i10.f17174e;
        Long l11 = (Long) i10.f17175f;
        Long l12 = (Long) i10.f17176g;
        Long l13 = (Long) i10.f17177h;
        Map extras = (Map) i10.f17178i;
        Intrinsics.d(extras, "extras");
        return new o(z5, z6, a2, l10, l11, l12, l13, extras);
    }

    @Override // Vl.p
    public final v j(A a2) {
        return this.f23550b.j(a2);
    }

    @Override // Vl.p
    public final I k(A a2) {
        A b7 = a2.b();
        if (b7 != null) {
            m mVar = new m();
            while (b7 != null && !f(b7)) {
                mVar.addFirst(b7);
                b7 = b7.b();
            }
            Iterator<E> it = mVar.iterator();
            while (it.hasNext()) {
                c((A) it.next());
            }
        }
        return this.f23550b.k(a2);
    }

    @Override // Vl.p
    public final K l(A file) {
        Intrinsics.d(file, "file");
        return this.f23550b.l(file);
    }

    public final String toString() {
        return w.f50902a.b(C1584c.class).v() + '(' + this.f23550b + ')';
    }
}
