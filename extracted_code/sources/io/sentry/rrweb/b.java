package io.sentry.rrweb;

import Rh.C;
import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryLevel;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class b extends RRWebEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49464a;

    /* renamed from: b, reason: collision with root package name */
    public double f49465b;

    /* renamed from: c, reason: collision with root package name */
    public String f49466c;

    /* renamed from: d, reason: collision with root package name */
    public String f49467d;

    /* renamed from: e, reason: collision with root package name */
    public String f49468e;

    /* renamed from: f, reason: collision with root package name */
    public SentryLevel f49469f;

    /* renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap f49470g;

    /* renamed from: h, reason: collision with root package name */
    public HashMap f49471h;

    /* renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f49472i;

    /* renamed from: j, reason: collision with root package name */
    public ConcurrentHashMap f49473j;

    public b() {
        super(RRWebEventType.Custom);
        this.f49464a = "breadcrumb";
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        objectWriter.q("tag").u(this.f49464a);
        objectWriter.q(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.D();
        if (this.f49466c != null) {
            objectWriter.q("type").u(this.f49466c);
        }
        objectWriter.q("timestamp").I(iLogger, BigDecimal.valueOf(this.f49465b));
        if (this.f49467d != null) {
            objectWriter.q(Breadcrumb.JsonKeys.CATEGORY).u(this.f49467d);
        }
        if (this.f49468e != null) {
            objectWriter.q("message").u(this.f49468e);
        }
        if (this.f49469f != null) {
            objectWriter.q("level").I(iLogger, this.f49469f);
        }
        if (this.f49470g != null) {
            objectWriter.q("data").I(iLogger, this.f49470g);
        }
        ConcurrentHashMap concurrentHashMap = this.f49472i;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49472i, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
        ConcurrentHashMap concurrentHashMap2 = this.f49473j;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                C.z(this.f49473j, str2, objectWriter, str2, iLogger);
            }
        }
        objectWriter.F();
        HashMap hashMap = this.f49471h;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.f49471h.get(str3);
                objectWriter.q(str3);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }
}
