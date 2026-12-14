package h2;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* renamed from: h2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3536b extends io.sentry.hints.j {
    @Override // io.sentry.hints.j
    public final Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
