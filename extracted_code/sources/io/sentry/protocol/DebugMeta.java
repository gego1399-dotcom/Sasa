package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class DebugMeta implements P {

    /* renamed from: a, reason: collision with root package name */
    public n f49239a;

    /* renamed from: b, reason: collision with root package name */
    public List f49240b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f49241c;

    public static DebugMeta a(DebugMeta debugMeta, SentryOptions sentryOptions) {
        boolean z5;
        ArrayList arrayList = new ArrayList();
        if (sentryOptions.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(sentryOptions.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : sentryOptions.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (debugMeta == null && arrayList.isEmpty()) {
            return null;
        }
        if (debugMeta == null) {
            debugMeta = new DebugMeta();
        }
        if (!arrayList.isEmpty()) {
            if (debugMeta.f49240b == null) {
                debugMeta.b(new ArrayList());
            }
            List list = debugMeta.f49240b;
            if (list != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DebugImage debugImage3 = (DebugImage) it.next();
                    Iterator it2 = list.iterator();
                    while (true) {
                        z5 = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        DebugImage debugImage4 = (DebugImage) it2.next();
                        if (DebugImage.PROGUARD.equals(debugImage3.getType())) {
                            z5 = DebugImage.PROGUARD.equals(debugImage4.getType());
                        } else if (!DebugImage.JVM.equals(debugImage3.getType()) || !DebugImage.JVM.equals(debugImage4.getType()) || debugImage3.getDebugId() == null || !debugImage3.getDebugId().equals(debugImage4.getDebugId())) {
                            z5 = false;
                        }
                        if (z5) {
                            z5 = false;
                            break;
                        }
                    }
                    if (z5) {
                        list.add(debugImage3);
                    }
                }
            }
        }
        return debugMeta;
    }

    public final void b(List list) {
        this.f49240b = list != null ? new ArrayList(list) : null;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49239a != null) {
            objectWriter.q("sdk_info").I(iLogger, this.f49239a);
        }
        if (this.f49240b != null) {
            objectWriter.q("images").I(iLogger, this.f49240b);
        }
        HashMap hashMap = this.f49241c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49241c.get(str));
            }
        }
        objectWriter.F();
    }
}
