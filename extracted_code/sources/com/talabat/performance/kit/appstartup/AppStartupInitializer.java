package com.talabat.performance.kit.appstartup;

import Vb.c;
import Zg.a;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import ch.C1604a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import v4.InterfaceC5020b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/talabat/performance/kit/appstartup/AppStartupInitializer;", "Lv4/b;", "", "<init>", "()V", "performance_flutter_kit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AppStartupInitializer implements InterfaceC5020b {
    @Override // v4.InterfaceC5020b
    public final Object create(Context context) {
        String readText$default;
        Intrinsics.d(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            a aVar = new a(4, (Application) applicationContext);
            c.f16992d = 0L;
            c.f16994f = "";
            c.f16993e = 0L;
            c.f16995g = "";
            c.f16992d = System.currentTimeMillis();
            try {
                readText$default = FilesKt__FileReadWriteKt.readText$default(new File("/proc/self/stat"), null, 1, null);
                c.f16993e = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + ((Long.parseLong((String) StringsKt.Q1(readText$default, new String[]{" "}, 0, 6).get(21)) * 1000) / 100);
            } catch (Throwable th2) {
                c.f16993e = 0L;
                String message = th2.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                c.f16995g = message;
            }
            ((Application) aVar.f19319b).registerActivityLifecycleCallbacks(new C1604a(0, aVar));
        }
        return Unit.INSTANCE;
    }

    @Override // v4.InterfaceC5020b
    public final List dependencies() {
        return new ArrayList();
    }
}
