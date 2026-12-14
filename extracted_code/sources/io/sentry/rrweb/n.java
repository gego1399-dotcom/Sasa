package io.sentry.rrweb;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class n extends RRWebEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49496a;

    /* renamed from: b, reason: collision with root package name */
    public String f49497b;

    /* renamed from: c, reason: collision with root package name */
    public String f49498c;

    /* renamed from: d, reason: collision with root package name */
    public double f49499d;

    /* renamed from: e, reason: collision with root package name */
    public double f49500e;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f49501f;

    /* renamed from: g, reason: collision with root package name */
    public HashMap f49502g;

    /* renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap f49503h;

    /* renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f49504i;

    public n() {
        super(RRWebEventType.Custom);
        this.f49496a = "performanceSpan";
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        objectWriter.q("tag").u(this.f49496a);
        objectWriter.q(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.D();
        if (this.f49497b != null) {
            objectWriter.q("op").u(this.f49497b);
        }
        if (this.f49498c != null) {
            objectWriter.q("description").u(this.f49498c);
        }
        objectWriter.q("startTimestamp").I(iLogger, BigDecimal.valueOf(this.f49499d));
        objectWriter.q("endTimestamp").I(iLogger, BigDecimal.valueOf(this.f49500e));
        if (this.f49501f != null) {
            objectWriter.q("data").I(iLogger, this.f49501f);
        }
        ConcurrentHashMap concurrentHashMap = this.f49503h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49503h, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
        ConcurrentHashMap concurrentHashMap2 = this.f49504i;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                C.z(this.f49504i, str2, objectWriter, str2, iLogger);
            }
        }
        objectWriter.F();
        HashMap hashMap = this.f49502g;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.f49502g.get(str3);
                objectWriter.q(str3);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }
}
