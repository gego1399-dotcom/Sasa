package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b implements P {

    /* renamed from: a, reason: collision with root package name */
    public final Date f49052a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f49053b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f49054c;

    public b(Date date, ArrayList arrayList) {
        this.f49052a = date;
        this.f49053b = arrayList;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("timestamp").u(Vb.c.F(this.f49052a.getTime()));
        objectWriter.q("discarded_events").I(iLogger, this.f49053b);
        HashMap hashMap = this.f49054c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49054c.get(str));
            }
        }
        objectWriter.F();
    }
}
