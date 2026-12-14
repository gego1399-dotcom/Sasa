package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class k implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49361a;

    /* renamed from: b, reason: collision with root package name */
    public String f49362b;

    /* renamed from: c, reason: collision with root package name */
    public String f49363c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f49364d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractMap f49365e;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f49366f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f49367g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f49368h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f49369i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f49370j;

    /* renamed from: k, reason: collision with root package name */
    public HashMap f49371k;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49361a != null) {
            objectWriter.q("type").u(this.f49361a);
        }
        if (this.f49362b != null) {
            objectWriter.q("description").u(this.f49362b);
        }
        if (this.f49363c != null) {
            objectWriter.q("help_link").u(this.f49363c);
        }
        if (this.f49364d != null) {
            objectWriter.q("handled").L(this.f49364d);
        }
        if (this.f49365e != null) {
            objectWriter.q("meta").I(iLogger, this.f49365e);
        }
        if (this.f49366f != null) {
            objectWriter.q("data").I(iLogger, this.f49366f);
        }
        if (this.f49367g != null) {
            objectWriter.q("synthetic").L(this.f49367g);
        }
        if (this.f49368h != null) {
            objectWriter.q("exception_id").I(iLogger, this.f49368h);
        }
        if (this.f49369i != null) {
            objectWriter.q("parent_id").I(iLogger, this.f49369i);
        }
        if (this.f49370j != null) {
            objectWriter.q("is_exception_group").L(this.f49370j);
        }
        HashMap hashMap = this.f49371k;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49371k.get(str));
            }
        }
        objectWriter.F();
    }
}
