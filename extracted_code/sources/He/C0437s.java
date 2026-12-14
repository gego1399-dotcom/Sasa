package He;

import b2.C1428A;
import b2.C1432E;
import b2.C1435H;
import b2.C1436I;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: He.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0437s implements Je.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6492a;

    public /* synthetic */ C0437s(int i10) {
        this.f6492a = i10;
    }

    public static C1432E b(b2.d0 d0Var, Zg.a aVar, il.d dVar, Function0 function0) {
        List migrations = CollectionsKt.emptyList();
        Continuation continuation = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            Intrinsics.d(migrations, "migrations");
            return new C1432E(new C1436I(d0Var, new C1428A(1, dVar), function0), kotlin.collections.o.h(new G4.b(migrations, continuation, 6)), aVar, dVar);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            Intrinsics.d(migrations, "migrations");
            return new C1432E(new C1436I(d0Var, C1435H.f22661c, function0), kotlin.collections.o.h(new G4.b(migrations, continuation, 6)), aVar, dVar);
        }
    }

    public static void c(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && Intrinsics.areEqual(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            throw new IOException("Failed to delete conflicting file: " + parentFile);
        }
        if (parentFile.isDirectory()) {
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e10) {
            throw new IOException("Failed to create directory: " + parentFile, e10);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|43|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r10 != r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0047, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0034, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        android.util.Log.w("FirebaseSessions", "Error getting Firebase installation id .", r10);
        r9 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(ze.d r9, Cj.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof He.C0442x
            if (r0 == 0) goto L13
            r0 = r10
            He.x r0 = (He.C0442x) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            He.x r0 = new He.x
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f6499k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            java.lang.String r3 = "FirebaseSessions"
            r4 = 2
            r5 = 1
            java.lang.String r6 = ""
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            java.lang.Object r9 = r0.f6498j
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Exception -> L34
            goto L8f
        L34:
            r10 = move-exception
            goto L96
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            java.lang.Object r9 = r0.f6498j
            ze.d r9 = (ze.d) r9
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Exception -> L47
            goto L66
        L47:
            r10 = move-exception
            goto L72
        L49:
            kotlin.ResultKt.a(r10)
            r10 = r9
            ze.c r10 = (ze.c) r10     // Catch: java.lang.Exception -> L47
            tc.q r9 = r10.d()     // Catch: java.lang.Exception -> L47
            java.lang.String r2 = "getToken(...)"
            kotlin.jvm.internal.Intrinsics.c(r9, r2)     // Catch: java.lang.Exception -> L6e
            r0.f6498j = r10     // Catch: java.lang.Exception -> L6e
            r0.m = r5     // Catch: java.lang.Exception -> L6e
            java.lang.Object r9 = A2.k.d(r9, r0)     // Catch: java.lang.Exception -> L6e
            if (r9 != r1) goto L63
            goto L8e
        L63:
            r7 = r10
            r10 = r9
            r9 = r7
        L66:
            ze.a r10 = (ze.C5419a) r10     // Catch: java.lang.Exception -> L47
            java.lang.String r10 = r10.f59155a     // Catch: java.lang.Exception -> L47
            r7 = r10
            r10 = r9
            r9 = r7
            goto L79
        L6e:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L72:
            java.lang.String r2 = "Error getting authentication token."
            android.util.Log.w(r3, r2, r10)
            r10 = r9
            r9 = r6
        L79:
            ze.c r10 = (ze.c) r10     // Catch: java.lang.Exception -> L34
            tc.q r10 = r10.c()     // Catch: java.lang.Exception -> L34
            java.lang.String r2 = "getId(...)"
            kotlin.jvm.internal.Intrinsics.c(r10, r2)     // Catch: java.lang.Exception -> L34
            r0.f6498j = r9     // Catch: java.lang.Exception -> L34
            r0.m = r4     // Catch: java.lang.Exception -> L34
            java.lang.Object r10 = A2.k.d(r10, r0)     // Catch: java.lang.Exception -> L34
            if (r10 != r1) goto L8f
        L8e:
            return r1
        L8f:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L34
            if (r10 != 0) goto L94
            goto L9b
        L94:
            r6 = r10
            goto L9b
        L96:
            java.lang.String r0 = "Error getting Firebase installation id ."
            android.util.Log.w(r3, r0, r10)
        L9b:
            He.y r10 = new He.y
            r10.<init>(r6, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: He.C0437s.a(ze.d, Cj.c):java.lang.Object");
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f6492a) {
            case 1:
                return j0.f6475a;
            default:
                return k0.f6479a;
        }
    }
}
