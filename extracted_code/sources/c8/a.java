package C8;

import A8.b;
import A8.c;
import K8.d;
import Tc.e;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import kotlin.jvm.internal.Intrinsics;
import rh.C4722a;
import rh.C4724c;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class a {
    public static C4910c a(String publicKey, String mobileSessionId, Context context, d dVar, Environment environment, boolean z5) {
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(context, "context");
        Intrinsics.d(environment, "environment");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        e eVar = new e(4);
        e eVar2 = new e(5);
        Boolean valueOf = Boolean.valueOf(z5);
        int i10 = 0;
        return (C4910c) C4722a.a(new A8.a(eVar, C4724c.a(publicKey), C4724c.a(mobileSessionId), C4724c.a(dVar), C4724c.a(applicationContext), C4722a.a(new A8.d(eVar2, C4722a.a(new A8.d(eVar2, C4722a.a(new c(eVar2, C4722a.a(new e(7, eVar2)), C4722a.a(new A8.d(eVar2, C4722a.a(new e(6, eVar2)), 1)), C4722a.a(new b(eVar2, C4724c.a(environment), i10)), 0)), i10)), 2)), C4724c.a(valueOf))).get();
    }
}
