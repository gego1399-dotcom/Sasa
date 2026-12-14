package io.sentry.clientreport;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class f implements P {

    /* renamed from: a, reason: collision with root package name */
    public final String f49060a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49061b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f49062c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f49063d;

    public f(String str, String str2, Long l10) {
        this.f49060a = str;
        this.f49061b = str2;
        this.f49062c = l10;
    }

    public final String a() {
        return this.f49061b;
    }

    public final Long b() {
        return this.f49062c;
    }

    public final String c() {
        return this.f49060a;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(Param.REASON).u(this.f49060a);
        objectWriter.q(Breadcrumb.JsonKeys.CATEGORY).u(this.f49061b);
        objectWriter.q("quantity").C(this.f49062c);
        HashMap hashMap = this.f49063d;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49063d.get(str));
            }
        }
        objectWriter.F();
    }

    public final String toString() {
        return "DiscardedEvent{reason='" + this.f49060a + "', category='" + this.f49061b + "', quantity=" + this.f49062c + '}';
    }
}
