package Vl;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class N extends p {

    /* renamed from: e, reason: collision with root package name */
    public static final A f17132e;

    /* renamed from: b, reason: collision with root package name */
    public final A f17133b;

    /* renamed from: c, reason: collision with root package name */
    public final p f17134c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f17135d;

    static {
        String str = A.f17101b;
        f17132e = V2.f.k("/");
    }

    public N(A a2, p pVar, LinkedHashMap linkedHashMap) {
        this.f17133b = a2;
        this.f17134c = pVar;
        this.f17135d = linkedHashMap;
    }

    @Override // Vl.p
    public final I a(A file) {
        Intrinsics.d(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Vl.p
    public final void b(A source, A target) {
        Intrinsics.d(source, "source");
        Intrinsics.d(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Vl.p
    public final void c(A dir) {
        Intrinsics.d(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Vl.p
    public final void d(A path) {
        Intrinsics.d(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Vl.p
    public final List g(A a2) {
        A a10 = f17132e;
        a10.getClass();
        Wl.f fVar = (Wl.f) this.f17135d.get(Wl.c.b(a10, a2, true));
        if (fVar != null) {
            List G02 = CollectionsKt.G0(fVar.f18127q);
            Intrinsics.checkNotNull(G02);
            return G02;
        }
        throw new IOException("not a directory: " + a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    @Override // Vl.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Vl.o i(Vl.A r26) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.N.i(Vl.A):Vl.o");
    }

    @Override // Vl.p
    public final v j(A a2) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // Vl.p
    public final I k(A file) {
        Intrinsics.d(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Vl.p
    public final K l(A file) {
        Throwable th2;
        E e10;
        Intrinsics.d(file, "file");
        A a2 = f17132e;
        a2.getClass();
        Wl.f fVar = (Wl.f) this.f17135d.get(Wl.c.b(a2, file, true));
        if (fVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        long j10 = fVar.f18118f;
        v j11 = this.f17134c.j(this.f17133b);
        try {
            e10 = AbstractC1011b.c(j11.a(fVar.f18120h));
            try {
                j11.close();
                th2 = null;
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            if (j11 != null) {
                try {
                    j11.close();
                } catch (Throwable th5) {
                    kotlin.jvm.internal.k.i(th4, th5);
                }
            }
            th2 = th4;
            e10 = null;
        }
        if (th2 != null) {
            throw th2;
        }
        Intrinsics.d(e10, "<this>");
        Wl.i.e(e10, null);
        if (fVar.f18119g == 0) {
            return new Wl.d(e10, j10, true);
        }
        return new Wl.d(new u(AbstractC1011b.c(new Wl.d(e10, fVar.f18117e, true)), new Inflater(true)), j10, false);
    }
}
