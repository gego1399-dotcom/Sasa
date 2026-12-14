package U4;

import O4.y;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final String f16091a;

    static {
        String d7 = y.d("NetworkStateTracker");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f16091a = d7;
    }

    public static final h a(Context context, Y4.b bVar) {
        return new h(context, bVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:2|3|4|(3:36|37|(13:39|7|8|(9:10|11|(2:13|(6:15|16|17|18|19|20))|31|16|17|18|19|20)|33|11|(0)|31|16|17|18|19|20))|6|7|8|(0)|33|11|(0)|31|16|17|18|19|20) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x002e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0032, code lost:
    
        O4.y.c().b(r1, "Unable to validate active network", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: SecurityException -> 0x002e, TRY_LEAVE, TryCatch #3 {SecurityException -> 0x002e, blocks: (B:8:0x001d, B:10:0x0027), top: B:7:0x001d, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[Catch: SecurityException -> 0x0017, TRY_ENTER, TRY_LEAVE, TryCatch #1 {SecurityException -> 0x0017, blocks: (B:37:0x000f, B:13:0x0042), top: B:36:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final S4.e b(android.net.ConnectivityManager r9, boolean r10) {
        /*
            java.lang.String r1 = U4.g.f16091a
            java.lang.String r0 = "connectivityManager"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            android.net.NetworkInfo r2 = r9.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L57
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1b
            boolean r0 = r2.isConnected()     // Catch: java.lang.SecurityException -> L17
            if (r0 == 0) goto L1b
            r5 = r3
            goto L1d
        L17:
            r0 = move-exception
            r9 = r0
            r7 = r10
            goto L5a
        L1b:
            r5 = r3
            r3 = r4
        L1d:
            android.net.Network r0 = r9.getActiveNetwork()     // Catch: java.lang.SecurityException -> L2e
            android.net.NetworkCapabilities r0 = r9.getNetworkCapabilities(r0)     // Catch: java.lang.SecurityException -> L2e
            if (r0 == 0) goto L30
            r6 = 16
            boolean r0 = r0.hasCapability(r6)     // Catch: java.lang.SecurityException -> L2e
            goto L3c
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = r4
            goto L3c
        L32:
            O4.y r6 = O4.y.c()     // Catch: java.lang.SecurityException -> L57
            java.lang.String r7 = "Unable to validate active network"
            r6.b(r1, r7, r0)     // Catch: java.lang.SecurityException -> L57
            goto L30
        L3c:
            boolean r9 = r9.isActiveNetworkMetered()     // Catch: java.lang.SecurityException -> L57
            if (r2 == 0) goto L4a
            boolean r2 = r2.isRoaming()     // Catch: java.lang.SecurityException -> L17
            if (r2 != 0) goto L4a
            r6 = r5
            goto L4b
        L4a:
            r6 = r4
        L4b:
            S4.e r2 = new S4.e     // Catch: java.lang.SecurityException -> L57
            r5 = r9
            r7 = r10
            r4 = r0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.SecurityException -> L54
            return r2
        L54:
            r0 = move-exception
        L55:
            r9 = r0
            goto L5a
        L57:
            r0 = move-exception
            r7 = r10
            goto L55
        L5a:
            O4.y r10 = O4.y.c()
            java.lang.String r0 = "Unable to get active network state"
            r10.b(r1, r0, r9)
            S4.e r3 = new S4.e
            r6 = 0
            r8 = r7
            r7 = 1
            r4 = 0
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.g.b(android.net.ConnectivityManager, boolean):S4.e");
    }
}
