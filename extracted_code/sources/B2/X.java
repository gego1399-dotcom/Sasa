package b2;

import fl.EnumC3320a;
import gl.C3443e;
import gl.InterfaceC3447i;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes.dex */
public final class X implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f22704a;

    /* renamed from: b, reason: collision with root package name */
    public final File f22705b;

    /* renamed from: c, reason: collision with root package name */
    public final C3443e f22706c;

    /* renamed from: d, reason: collision with root package name */
    public final String f22707d;

    /* renamed from: e, reason: collision with root package name */
    public final String f22708e;

    /* renamed from: f, reason: collision with root package name */
    public final String f22709f;

    /* renamed from: g, reason: collision with root package name */
    public final C4452c f22710g;

    /* renamed from: h, reason: collision with root package name */
    public final Lazy f22711h;

    /* renamed from: i, reason: collision with root package name */
    public final Lazy f22712i;

    public X(Aj.k context, File file) {
        Intrinsics.d(context, "context");
        Intrinsics.d(file, "file");
        this.f22704a = context;
        this.f22705b = file;
        Object obj = a0.f22717b;
        this.f22706c = new C3443e(new I4.j(file, (Continuation) null, 8), Aj.l.f841a, -2, EnumC3320a.f44789a);
        this.f22707d = ".lock";
        this.f22708e = ".version";
        this.f22709f = "fcntl failed: EAGAIN";
        this.f22710g = AbstractC4453d.a();
        this.f22711h = LazyKt.lazy(new U(this, 2));
        this.f22712i = LazyKt.lazy(new U(this, 1));
    }

    public static final void f(X x10, File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file);
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bd A[Catch: all -> 0x00c1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:16:0x00bd, B:30:0x00db, B:31:0x00de), top: B:7:0x0024, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00db A[Catch: all -> 0x00c1, TRY_ENTER, TryCatch #1 {all -> 0x00c1, blocks: (B:16:0x00bd, B:30:0x00db, B:31:0x00de), top: B:7:0x0024, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable, java.lang.Object] */
    @Override // b2.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.jvm.functions.Function1 r9, Cj.c r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.X.a(kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    @Override // b2.Q
    public final Object b(Cj.c cVar) {
        Lazy lazy = this.f22712i;
        if (lazy.isInitialized()) {
            return new Integer(e0.f22729b.nativeGetCounterValue(((e0) lazy.getValue()).f22730a));
        }
        return dl.J.C(this.f22704a, new Ke.p(this, null, 1), cVar);
    }

    @Override // b2.Q
    public final Object c(C1431D c1431d) {
        Lazy lazy = this.f22712i;
        if (lazy.isInitialized()) {
            return new Integer(e0.f22729b.nativeIncrementAndGetCounterValue(((e0) lazy.getValue()).f22730a));
        }
        return dl.J.C(this.f22704a, new S7.f(this, null, 3), c1431d);
    }

    @Override // b2.Q
    public final InterfaceC3447i d() {
        return this.f22706c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e0 A[Catch: all -> 0x00e4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e4, blocks: (B:15:0x00e0, B:24:0x00fb, B:25:0x00fe), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb A[Catch: all -> 0x00e4, TRY_ENTER, TryCatch #2 {all -> 0x00e4, blocks: (B:15:0x00e0, B:24:0x00fb, B:25:0x00fe), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [b2.W, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // b2.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.jvm.functions.Function2 r19, Cj.c r20) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.X.e(kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }
}
