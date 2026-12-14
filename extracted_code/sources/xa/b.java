package xa;

import al.e;
import al.m;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import nk.C4449i;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f57504a = ArraysKt.o0(new String[]{"com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.google.android.apps.chrome"});

    public static Set a(Context context) {
        List<ResolveInfo> queryIntentActivities;
        Intrinsics.d(context, "context");
        Intent addCategory = new Intent("android.intent.action.VIEW", Uri.parse("http://")).addCategory("android.intent.category.BROWSABLE");
        Intrinsics.c(addCategory, "Intent(ACTION_VIEW, Uri.…ntent.CATEGORY_BROWSABLE)");
        PackageManager pm2 = context.getPackageManager();
        Intrinsics.c(pm2, "pm");
        if (Build.VERSION.SDK_INT >= 33) {
            queryIntentActivities = pm2.queryIntentActivities(addCategory, PackageManager.ResolveInfoFlags.of(131072));
            Intrinsics.c(queryIntentActivities, "{\n            pm.queryIn…)\n            )\n        }");
        } else {
            queryIntentActivities = pm2.queryIntentActivities(addCategory, 131072);
            Intrinsics.c(queryIntentActivities, "{\n            pm.queryIn…s(intent, flag)\n        }");
        }
        e eVar = new e(m.e2(m.e2(m.n2(CollectionsKt.A(queryIntentActivities), a.f57501d), a.f57502e), new C4449i(10, pm2)));
        if (!eVar.hasNext()) {
            return u.f50854a;
        }
        Object next = eVar.next();
        if (!eVar.hasNext()) {
            return o.i(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (eVar.hasNext()) {
            linkedHashSet.add(eVar.next());
        }
        return linkedHashSet;
    }
}
