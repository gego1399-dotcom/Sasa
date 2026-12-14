package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.models.IBrazeLocation;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o f24741d = new o();

    /* renamed from: a, reason: collision with root package name */
    public final r f24742a;

    /* renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24743b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.location.b f24744c;

    public p(Context context, r brazeManager, BrazeConfigurationProvider appConfigurationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(appConfigurationProvider, "appConfigurationProvider");
        this.f24742a = brazeManager;
        this.f24743b = appConfigurationProvider;
        this.f24744c = new com.braze.location.b(context, f24741d.a(appConfigurationProvider), appConfigurationProvider);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.s(3), 6, (Object) null);
    }

    public static final String a() {
        return "Location collection enabled via sdk configuration.";
    }

    public static final String b() {
        return "Location collection disabled via sdk configuration.";
    }

    public static final String c() {
        return "***Location API not found. Please include android-sdk-location module***";
    }

    public static final String e() {
        return "Location collection is disabled. Not logging location recorded event.";
    }

    public static final String f() {
        return "Failed to log location recorded event.";
    }

    public static final String h() {
        return "Location collection is disabled. Not logging location recorded event.";
    }

    public final boolean d() {
        if (this.f24743b.isLocationCollectionEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.v(0), 6, (Object) null);
            return false;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.v(1), 6, (Object) null);
        return true;
    }

    public final boolean g() {
        if (d()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.h(27), 6, (Object) null);
            return false;
        }
        this.f24744c.getClass();
        return false;
    }

    public static final String b(IBrazeLocation iBrazeLocation) {
        return "Invoked manualSetUserLocation for " + iBrazeLocation;
    }

    public final boolean a(IBrazeLocation location) {
        p pVar;
        Intrinsics.d(location, "location");
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            pVar = this;
            try {
                BrazeLogger.brazelog$default(brazeLogger, (Object) pVar, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.u(location, 0), 6, (Object) null);
                if (d()) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.h(28), 6, (Object) null);
                    return false;
                }
                com.braze.models.k a2 = com.braze.models.outgoing.event.b.f24849g.a(location);
                if (a2 == null) {
                    return true;
                }
                pVar = this;
                pVar.f24742a.a(a2);
                return true;
            } catch (Exception e10) {
                e = e10;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.f25326E, (Throwable) e, false, (Function0) new M5.h(29), 4, (Object) null);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            pVar = this;
        }
    }
}
