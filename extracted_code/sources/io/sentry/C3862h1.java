package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: io.sentry.h1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3862h1 implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49120a;

    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        switch (this.f49120a) {
            case 0:
                objectReader.D();
                String str = null;
                Object obj = null;
                HashMap hashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l02 = objectReader.l0();
                    l02.getClass();
                    if (l02.equals("type")) {
                        str = objectReader.q1();
                    } else if (l02.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                        obj = objectReader.W1();
                    } else {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap, l02);
                    }
                }
                objectReader.F();
                if (str == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
                    iLogger.j(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException);
                    throw illegalStateException;
                }
                i1 i1Var = new i1();
                i1Var.f49143a = str;
                if (obj == null || !str.equals("string")) {
                    i1Var.f49144b = obj;
                } else {
                    i1Var.f49144b = obj.toString();
                }
                i1Var.f49145c = hashMap;
                return i1Var;
            default:
                return k1.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
        }
    }
}
