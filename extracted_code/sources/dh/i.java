package dh;

import B5.Y;
import Rh.J;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Zg.a f42638a;

    /* renamed from: b, reason: collision with root package name */
    public final J f42639b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f42640c;

    public i(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        Zg.a aVar = new Zg.a(8, new f(applicationContext));
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.c(applicationContext2, "getApplicationContext(...)");
        J j10 = new J(13, aVar, new J(12, applicationContext2, aVar, false), false);
        Intrinsics.d(context, "context");
        this.f42638a = aVar;
        this.f42639b = j10;
        this.f42640c = LazyKt.lazy(new Y(22, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[Catch: Exception -> 0x00c3, TryCatch #0 {Exception -> 0x00c3, blocks: (B:13:0x0031, B:19:0x0041, B:20:0x0075, B:22:0x007f, B:25:0x0088, B:38:0x00ac, B:39:0x00b7, B:43:0x00af, B:44:0x00b2, B:45:0x00b5, B:46:0x0045, B:47:0x005a, B:49:0x005e, B:54:0x004c), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2 A[PHI: r10
      0x00c2: PHI (r10v11 dh.g) = (r10v8 dh.g), (r10v15 dh.g) binds: [B:48:0x005c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005e A[Catch: Exception -> 0x00c3, TryCatch #0 {Exception -> 0x00c3, blocks: (B:13:0x0031, B:19:0x0041, B:20:0x0075, B:22:0x007f, B:25:0x0088, B:38:0x00ac, B:39:0x00b7, B:43:0x00af, B:44:0x00b2, B:45:0x00b5, B:46:0x0045, B:47:0x005a, B:49:0x005e, B:54:0x004c), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r10) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.i.a(Cj.c):java.lang.Object");
    }
}
