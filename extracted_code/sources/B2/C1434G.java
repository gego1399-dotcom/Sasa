package b2;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1434G implements InterfaceC1438a {

    /* renamed from: a, reason: collision with root package name */
    public final File f22658a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f22659b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f22660c;

    public C1434G(File file, d0 serializer) {
        Intrinsics.d(serializer, "serializer");
        this.f22658a = file;
        this.f22659b = serializer;
        this.f22660c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|47|48|(1:50)|51)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(1:36)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0072, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [b2.G] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(b2.C1434G r7, Cj.c r8) {
        /*
            Method dump skipped, instructions count: 187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1434G.a(b2.G, Cj.c):java.lang.Object");
    }

    @Override // b2.InterfaceC1438a
    public final void close() {
        this.f22660c.set(true);
    }
}
