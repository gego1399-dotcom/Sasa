package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import v4.C5019a;
import v4.InterfaceC5020b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lv4/b;", "Landroidx/lifecycle/x;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC5020b {
    @Override // v4.InterfaceC5020b
    public final Object create(Context context) {
        Intrinsics.d(context, "context");
        C5019a c2 = C5019a.c(context);
        Intrinsics.c(c2, "getInstance(...)");
        if (!c2.f56625b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC1346u.f21749a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.b(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C1345t());
        }
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21678i;
        processLifecycleOwner.getClass();
        processLifecycleOwner.f21683e = new Handler();
        processLifecycleOwner.f21684f.f(EnumC1342p.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.b(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new N(processLifecycleOwner));
        return processLifecycleOwner;
    }

    @Override // v4.InterfaceC5020b
    public final List dependencies() {
        return CollectionsKt.emptyList();
    }
}
