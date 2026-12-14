package com.deliveryhero.adtechsdk.data.data_source;

import Kf.b;
import Kf.c;
import Kf.d;
import Kf.f;
import Kf.h;
import Kf.i;
import Kf.j;
import Kf.k;
import Wf.a;
import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020*¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020*¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105¨\u00066"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/OmSdkDataSource;", "", "Landroid/content/Context;", "context", "LWf/a;", "omidLogger", "<init>", "(Landroid/content/Context;LWf/a;)V", "LQf/a;", "provider", "", "ensureOmidIsActivated", "(LQf/a;)V", "", "name", "stringVersion", "LKf/j;", "createPartner", "(Ljava/lang/String;Ljava/lang/String;)LKf/j;", "LKf/f;", "creativeType", "LKf/h;", "impressionType", "LKf/i;", "impressionOwner", "mediaEventsOwner", "", "isolateVerificationScripts", "LKf/c;", "createAdSessionConfiguration", "(LKf/f;LKf/h;LKf/i;LKf/i;Z)LKf/c;", "partner", "script", "", "LKf/k;", "resources", "mediaURL", "customReferenceIdentifier", "LKf/d;", "createAdSessionContext", "(LKf/j;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)LKf/d;", "configuration", "LKf/b;", "createAdDisplaySession", "(LKf/c;LKf/d;)LKf/b;", "adSession", "LKf/a;", "createAdEvents", "(LKf/b;)LKf/a;", "LLf/b;", "createMediaEvents", "(LKf/b;)LLf/b;", "Landroid/content/Context;", "LWf/a;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class OmSdkDataSource {
    private final Context context;
    private final a omidLogger;

    public OmSdkDataSource(Context context, a omidLogger) {
        Intrinsics.d(context, "context");
        Intrinsics.d(omidLogger, "omidLogger");
        this.context = context;
        this.omidLogger = omidLogger;
    }

    public final b createAdDisplaySession(c configuration, d context) {
        Intrinsics.d(configuration, "configuration");
        Intrinsics.d(context, "context");
        return b.a(configuration, context);
    }

    public final Kf.a createAdEvents(b adSession) {
        Intrinsics.d(adSession, "adSession");
        return Kf.a.a(adSession);
    }

    public final c createAdSessionConfiguration(f creativeType, h impressionType, i impressionOwner, i mediaEventsOwner, boolean isolateVerificationScripts) {
        Intrinsics.d(creativeType, "creativeType");
        Intrinsics.d(impressionType, "impressionType");
        Intrinsics.d(impressionOwner, "impressionOwner");
        Intrinsics.d(mediaEventsOwner, "mediaEventsOwner");
        return c.a(creativeType, impressionType, impressionOwner, mediaEventsOwner, isolateVerificationScripts);
    }

    public final d createAdSessionContext(j partner, String script, List<k> resources, String mediaURL, String customReferenceIdentifier) {
        Intrinsics.d(partner, "partner");
        Intrinsics.d(script, "script");
        Intrinsics.d(resources, "resources");
        return d.a(partner, script, resources, mediaURL, customReferenceIdentifier);
    }

    public final Lf.b createMediaEvents(b adSession) {
        Intrinsics.d(adSession, "adSession");
        return Lf.b.a(adSession);
    }

    public final j createPartner(String name, String stringVersion) {
        Intrinsics.d(name, "name");
        Intrinsics.d(stringVersion, "stringVersion");
        return j.a(name, stringVersion);
    }

    public final void ensureOmidIsActivated(Qf.a provider) {
        Intrinsics.d(provider, "provider");
        if (Jf.a.c()) {
            return;
        }
        Jf.a.d(this.omidLogger);
        Jf.a.b(this.context, provider);
    }
}
