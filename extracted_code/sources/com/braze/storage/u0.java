package com.braze.storage;

import B5.C0191q;
import B5.Y;
import Rh.C;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f25282a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f25283b;

    public u0(Context context) {
        Intrinsics.d(context, "context");
        this.f25282a = new t0(context);
        this.f25283b = new CopyOnWriteArrayList();
    }

    public static final String a(boolean z5) {
        return "Setting delayed initialization enabled to: " + z5;
    }

    public final void b(boolean z5) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0191q(z5, 6), 6, (Object) null);
        this.f25282a.writeData(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.valueOf(z5));
    }

    public final boolean c() {
        return Intrinsics.areEqual(this.f25282a.readBoolean(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.FALSE), Boolean.TRUE);
    }

    public static final String a(DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        return C.p("Setting delayed initialization analytics behavior to: ", delayedInitializationAnalyticsBehavior.getValue());
    }

    public final void c(DelayedInitializationAnalyticsBehavior analyticsBehavior) {
        Intrinsics.d(analyticsBehavior, "analyticsBehavior");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new Y(17, analyticsBehavior), 6, (Object) null);
        this.f25282a.writeData(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, analyticsBehavior.getValue());
    }

    public static final String b() {
        return "Enqueuing push analytics event";
    }

    public final void a(com.braze.models.k pushEvent) {
        Intrinsics.d(pushEvent, "pushEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.n(7), 6, (Object) null);
        if (DelayedInitializationAnalyticsBehavior.INSTANCE.fromString(this.f25282a.readString(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, "")) == DelayedInitializationAnalyticsBehavior.QUEUE) {
            this.f25283b.add(pushEvent);
        }
    }
}
