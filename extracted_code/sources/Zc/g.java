package Zc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import ed.AbstractC3201d;
import ed.C3199b;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ed.x f19249a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19250b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f19251c;

    /* renamed from: d, reason: collision with root package name */
    public final V2.f f19252d;

    /* renamed from: e, reason: collision with root package name */
    public final C3199b f19253e;

    public g(Context context, ed.x xVar, V2.f fVar) {
        ed.x xVar2;
        this.f19250b = context.getPackageName();
        this.f19249a = xVar;
        this.f19252d = fVar;
        this.f19251c = context;
        ed.x xVar3 = AbstractC3201d.f44036a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (AbstractC3201d.b(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        this.f19253e = new C3199b(context, xVar, "IntegrityService", h.f19254a, new V2.f(21));
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    xVar2 = xVar;
                    xVar3.c("Play Store package is not found.", new Object[0]);
                }
            } else {
                xVar3.c("Play Store package is disabled.", new Object[0]);
            }
            xVar2 = xVar;
        } catch (PackageManager.NameNotFoundException unused2) {
            xVar2 = xVar;
            xVar3.c("Play Store package is not found.", new Object[0]);
        }
        Object[] objArr = new Object[0];
        xVar2.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", ed.x.d(xVar2.f44061a, "Phonesky is not installed.", objArr));
        }
        this.f19253e = null;
    }

    public static Bundle a(g gVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", gVar.f19250b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ed.p(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(Ol.d.d(arrayList)));
        return bundle;
    }
}
