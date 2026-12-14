package dc;

import java.util.concurrent.Callable;

/* renamed from: dc.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC2927p implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2925o f42202b;

    public /* synthetic */ CallableC2927p(C2925o c2925o, int i10) {
        this.f42201a = i10;
        this.f42202b = c2925o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0089 -> B:17:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x008b -> B:17:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0090 -> B:17:0x00aa). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            r10 = this;
            int r0 = r10.f42201a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            dc.o r0 = r10.f42202b
            java.lang.String r0 = r0.g3()
            return r0
        Lc:
            dc.o r0 = r10.f42202b
            wb.i r1 = r0.T2()
            java.lang.Object r1 = r1.f56995a
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r2 = "gaClientId"
            java.lang.String r3 = "Failed to close client id reading stream"
            java.lang.String r4 = "ClientId should be loaded from worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r4)
            r4 = 0
            java.io.FileInputStream r5 = r1.openFileInput(r2)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f java.io.FileNotFoundException -> L9f
            r6 = 36
            byte[] r7 = new byte[r6]     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r8 = 0
            int r6 = r5.read(r7, r8, r6)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            int r9 = r5.available()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            if (r9 <= 0) goto L4e
            java.lang.String r6 = "clientId file seems corrupted, deleting it."
            r0.Z2(r6)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r5.close()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r1.deleteFile(r2)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r5.close()     // Catch: java.io.IOException -> L43
            goto Laa
        L43:
            r1 = move-exception
            r0.X2(r1, r3)
            goto Laa
        L49:
            r1 = move-exception
            r4 = r5
            goto L94
        L4c:
            r6 = move-exception
            goto L81
        L4e:
            r9 = 14
            if (r6 >= r9) goto L66
            java.lang.String r6 = "clientId file is empty, deleting it."
            r0.Z2(r6)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r5.close()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r1.deleteFile(r2)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r5.close()     // Catch: java.io.IOException -> L61
            goto Laa
        L61:
            r1 = move-exception
            r0.X2(r1, r3)
            goto Laa
        L66:
            r5.close()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            java.lang.String r9 = new java.lang.String     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r9.<init>(r7, r8, r6)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            java.lang.String r6 = "Read client id from disk"
            r0.N2(r9, r6)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c java.io.FileNotFoundException -> La0
            r5.close()     // Catch: java.io.IOException -> L78
        L76:
            r4 = r9
            goto Laa
        L78:
            r1 = move-exception
            r0.X2(r1, r3)
            goto L76
        L7d:
            r1 = move-exception
            goto L94
        L7f:
            r6 = move-exception
            r5 = r4
        L81:
            java.lang.String r7 = "Error reading client id file, deleting it"
            r0.X2(r6, r7)     // Catch: java.lang.Throwable -> L49
            r1.deleteFile(r2)     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto Laa
            r5.close()     // Catch: java.io.IOException -> L8f
            goto Laa
        L8f:
            r1 = move-exception
            r0.X2(r1, r3)
            goto Laa
        L94:
            if (r4 == 0) goto L9e
            r4.close()     // Catch: java.io.IOException -> L9a
            goto L9e
        L9a:
            r2 = move-exception
            r0.X2(r2, r3)
        L9e:
            throw r1
        L9f:
            r5 = r4
        La0:
            if (r5 == 0) goto Laa
            r5.close()     // Catch: java.io.IOException -> La6
            goto Laa
        La6:
            r1 = move-exception
            r0.X2(r1, r3)
        Laa:
            if (r4 != 0) goto Lb0
            java.lang.String r4 = r0.g3()
        Lb0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.CallableC2927p.call():java.lang.Object");
    }
}
