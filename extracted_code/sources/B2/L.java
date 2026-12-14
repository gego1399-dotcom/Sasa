package b2;

import Gl.C0418o;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes.dex */
public final class L implements InterfaceC1438a {

    /* renamed from: a, reason: collision with root package name */
    public final File f22676a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f22677b;

    /* renamed from: c, reason: collision with root package name */
    public final Q f22678c;

    /* renamed from: d, reason: collision with root package name */
    public final C0418o f22679d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f22680e;

    /* renamed from: f, reason: collision with root package name */
    public final C4452c f22681f;

    public L(File file, d0 serializer, Q coordinator, C0418o c0418o) {
        Intrinsics.d(serializer, "serializer");
        Intrinsics.d(coordinator, "coordinator");
        this.f22676a = file;
        this.f22677b = serializer;
        this.f22678c = coordinator;
        this.f22679d = c0418o;
        this.f22680e = new AtomicBoolean(false);
        this.f22681f = AbstractC4453d.a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|40|41|(1:43)(1:44))(2:53|54))|14|15|16|(2:(1:19)|20)(1:22)))|7|(0)(0)|14|15|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007d, blocks: (B:22:0x007c, B:28:0x008d, B:31:0x008a, B:27:0x0085), top: B:7:0x0022, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [b2.L] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [b2.J, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [b2.L] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [b2.o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(b2.C1452o r8, Cj.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof b2.C1437J
            if (r0 == 0) goto L13
            r0 = r9
            b2.J r0 = (b2.C1437J) r0
            int r1 = r0.f22670o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22670o = r1
            goto L18
        L13:
            b2.J r0 = new b2.J
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f22670o
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r8 = r0.f22669l
            b2.G r1 = r0.f22668k
            b2.L r0 = r0.f22667j
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Throwable -> L30
            goto L6c
        L30:
            r9 = move-exception
            goto L85
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.a(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.f22680e
            boolean r9 = r9.get()
            if (r9 != 0) goto L9b
            nl.c r9 = r7.f22681f
            boolean r9 = r9.tryLock()
            b2.G r2 = new b2.G     // Catch: java.lang.Throwable -> L8e
            java.io.File r5 = r7.f22676a     // Catch: java.lang.Throwable -> L8e
            b2.d0 r6 = r7.f22677b     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L7f
            r0.f22667j = r7     // Catch: java.lang.Throwable -> L7f
            r0.f22668k = r2     // Catch: java.lang.Throwable -> L7f
            r0.f22669l = r9     // Catch: java.lang.Throwable -> L7f
            r0.f22670o = r3     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r8 = r8.invoke(r2, r5, r0)     // Catch: java.lang.Throwable -> L7f
            if (r8 != r1) goto L67
            return r1
        L67:
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L6c:
            r1.close()     // Catch: java.lang.Throwable -> L71
            r1 = r4
            goto L72
        L71:
            r1 = move-exception
        L72:
            if (r1 != 0) goto L7c
            if (r8 == 0) goto L7b
            nl.c r8 = r0.f22681f
            r8.c(r4)
        L7b:
            return r9
        L7c:
            throw r1     // Catch: java.lang.Throwable -> L7d
        L7d:
            r9 = move-exception
            goto L93
        L7f:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L85:
            r1.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r1 = move-exception
            kotlin.jvm.internal.k.i(r9, r1)     // Catch: java.lang.Throwable -> L7d
        L8d:
            throw r9     // Catch: java.lang.Throwable -> L7d
        L8e:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
        L93:
            if (r8 == 0) goto L9a
            nl.c r8 = r0.f22681f
            r8.c(r4)
        L9a:
            throw r9
        L9b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "StorageConnection has already been disposed."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.L.a(b2.o, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(7:(2:3|(11:5|6|7|(1:(1:(8:11|12|13|14|15|16|17|(5:19|(5:21|22|23|24|(2:26|27))|31|32|33)(1:34))(2:45|46))(1:47))(2:65|(5:67|(2:69|(2:71|72))|73|(1:75)|54)(2:76|77))|48|49|50|51|52|(6:55|14|15|16|17|(0)(0))|54))|49|50|51|52|(0)|54)|7|(0)(0)|48) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0128, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0129, code lost:
    
        r14 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e6 A[Catch: all -> 0x0126, IOException -> 0x0128, TRY_ENTER, TryCatch #0 {IOException -> 0x0128, blocks: (B:19:0x00e6, B:21:0x00ec, B:26:0x0105, B:27:0x0125, B:34:0x0133, B:41:0x0140, B:44:0x013d), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0133 A[Catch: all -> 0x0126, IOException -> 0x0128, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0128, blocks: (B:19:0x00e6, B:21:0x00ec, B:26:0x0105, B:27:0x0125, B:34:0x0133, B:41:0x0140, B:44:0x013d), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, nl.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(b2.C1431D r13, Cj.c r14) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.L.b(b2.D, Cj.c):java.lang.Object");
    }

    @Override // b2.InterfaceC1438a
    public final void close() {
        this.f22680e.set(true);
        this.f22679d.invoke();
    }
}
