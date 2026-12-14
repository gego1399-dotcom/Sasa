package Ib;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f7781a = new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority("com.google.android.gms.chimera").build();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a(android.content.Context r5, Ib.v r6) {
        /*
            java.lang.String r0 = "ServiceBindIntentUtils"
            java.lang.String r1 = r6.f7785a
            if (r1 != 0) goto L12
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            android.content.ComponentName r6 = r6.f7787c
            android.content.Intent r5 = r5.setComponent(r6)
            return r5
        L12:
            boolean r2 = r6.f7788d
            r3 = 0
            if (r2 == 0) goto La7
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r4 = "serviceActionBundleKey"
            r2.putString(r4, r1)
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            android.net.Uri r4 = Ib.s.f7781a     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            android.content.ContentProviderClient r5 = r5.acquireUnstableContentProviderClient(r4)     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            if (r5 == 0) goto L40
            java.lang.String r4 = "serviceIntentCall"
            android.os.Bundle r2 = r5.call(r4, r3, r2)     // Catch: java.lang.Throwable -> L3b
            r5.release()     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            goto L56
        L37:
            r5 = move-exception
            goto L48
        L39:
            r5 = move-exception
            goto L48
        L3b:
            r2 = move-exception
            r5.release()     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            throw r2     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
        L40:
            android.os.RemoteException r5 = new android.os.RemoteException     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            java.lang.String r2 = "Failed to acquire ContentProviderClient"
            r5.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
            throw r5     // Catch: java.lang.IllegalArgumentException -> L37 android.os.RemoteException -> L39
        L48:
            java.lang.String r2 = "Dynamic intent resolution failed: "
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r2.concat(r5)
            android.util.Log.w(r0, r5)
            r2 = r3
        L56:
            if (r2 != 0) goto L59
            goto L6f
        L59:
            java.lang.String r5 = "serviceResponseIntentKey"
            android.os.Parcelable r5 = r2.getParcelable(r5)
            android.content.Intent r5 = (android.content.Intent) r5
            if (r5 == 0) goto L65
            r3 = r5
            goto L6f
        L65:
            java.lang.String r5 = "serviceMissingResolutionIntentKey"
            android.os.Parcelable r5 = r2.getParcelable(r5)
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            if (r5 != 0) goto L7b
        L6f:
            if (r3 != 0) goto La7
            java.lang.String r5 = "Dynamic lookup for intent failed for action: "
            java.lang.String r5 = r5.concat(r1)
            android.util.Log.w(r0, r5)
            goto La7
        L7b:
            int r6 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r6 = r6 + 72
            r2.<init>(r6)
            java.lang.String r6 = "Dynamic lookup for intent failed for action "
            r2.append(r6)
            r2.append(r1)
            java.lang.String r6 = " but has possible resolution"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            android.util.Log.w(r0, r6)
            Ib.r r6 = new Ib.r
            com.google.android.gms.common.ConnectionResult r0 = new com.google.android.gms.common.ConnectionResult
            r1 = 25
            r0.<init>(r1, r5, r3)
            r6.<init>(r0)
            throw r6
        La7:
            if (r3 != 0) goto Lb5
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r1)
            java.lang.String r6 = r6.f7786b
            android.content.Intent r5 = r5.setPackage(r6)
            return r5
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Ib.s.a(android.content.Context, Ib.v):android.content.Intent");
    }
}
