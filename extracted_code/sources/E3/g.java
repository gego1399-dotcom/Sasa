package E3;

import C2.AbstractC0209b;
import C2.P;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.List;

/* loaded from: classes.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public int f3799a;

    /* renamed from: b, reason: collision with root package name */
    public int f3800b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3801c;

    public g(Context context) {
        this.f3800b = 0;
        this.f3801c = context;
    }

    @Override // E3.e
    public int a() {
        int i10 = this.f3799a;
        return i10 == -1 ? ((C2.y) this.f3801c).D() : i10;
    }

    @Override // E3.e
    public int b() {
        return this.f3799a;
    }

    @Override // E3.e
    public int c() {
        return this.f3800b;
    }

    public synchronized int d() {
        PackageInfo packageInfo;
        if (this.f3799a == 0) {
            try {
                packageInfo = Wrappers.packageManager((Context) this.f3801c).getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("Metadata", "Failed to find package ".concat(e10.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f3799a = packageInfo.versionCode;
            }
        }
        return this.f3799a;
    }

    public synchronized int e() {
        int i10 = this.f3800b;
        if (i10 != 0) {
            return i10;
        }
        Context context = (Context) this.f3801c;
        PackageManager packageManager = context.getPackageManager();
        if (Wrappers.packageManager(context).checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i11 = 1;
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f3800b = i11;
                return i11;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i11 = 2;
            this.f3800b = i11;
            return i11;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (true == PlatformVersion.isAtLeastO()) {
            i11 = 2;
        }
        this.f3800b = i11;
        return i11;
    }

    public g(int i10, int i11, String str) {
        this.f3799a = i10;
        this.f3800b = i11;
        this.f3801c = str;
    }

    public g() {
        this.f3801c = new g[256];
        this.f3799a = 0;
        this.f3800b = 0;
    }

    public g(int i10, int i11) {
        this.f3801c = null;
        this.f3799a = i10;
        int i12 = i11 & 7;
        this.f3800b = i12 == 0 ? 8 : i12;
    }

    public g(D2.e eVar, androidx.media3.common.b bVar) {
        C2.y yVar = eVar.f3167b;
        this.f3801c = yVar;
        yVar.M(12);
        int D10 = yVar.D();
        if ("audio/raw".equals(bVar.n)) {
            int v10 = P.v(bVar.f21788H) * bVar.f21786F;
            if (D10 % v10 != 0) {
                AbstractC0209b.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + v10 + ", stsz sample size: " + D10);
                D10 = v10;
            }
        }
        this.f3799a = D10 == 0 ? -1 : D10;
        this.f3800b = yVar.D();
    }
}
