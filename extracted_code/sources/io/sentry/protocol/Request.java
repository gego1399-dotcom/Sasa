package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Request implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49259a;

    /* renamed from: b, reason: collision with root package name */
    public String f49260b;

    /* renamed from: c, reason: collision with root package name */
    public String f49261c;

    /* renamed from: d, reason: collision with root package name */
    public Object f49262d;

    /* renamed from: e, reason: collision with root package name */
    public String f49263e;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f49264f;

    /* renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap f49265g;

    /* renamed from: h, reason: collision with root package name */
    public Long f49266h;

    /* renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f49267i;

    /* renamed from: j, reason: collision with root package name */
    public String f49268j;

    /* renamed from: k, reason: collision with root package name */
    public String f49269k;

    /* renamed from: l, reason: collision with root package name */
    public ConcurrentHashMap f49270l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Request.class != obj.getClass()) {
            return false;
        }
        Request request = (Request) obj;
        return io.sentry.util.a.g(this.f49259a, request.f49259a) && io.sentry.util.a.g(this.f49260b, request.f49260b) && io.sentry.util.a.g(this.f49261c, request.f49261c) && io.sentry.util.a.g(this.f49263e, request.f49263e) && io.sentry.util.a.g(this.f49264f, request.f49264f) && io.sentry.util.a.g(this.f49265g, request.f49265g) && io.sentry.util.a.g(this.f49266h, request.f49266h) && io.sentry.util.a.g(this.f49268j, request.f49268j) && io.sentry.util.a.g(this.f49269k, request.f49269k);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49259a, this.f49260b, this.f49261c, this.f49263e, this.f49264f, this.f49265g, this.f49266h, this.f49268j, this.f49269k});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49259a != null) {
            objectWriter.q("url").u(this.f49259a);
        }
        if (this.f49260b != null) {
            objectWriter.q("method").u(this.f49260b);
        }
        if (this.f49261c != null) {
            objectWriter.q("query_string").u(this.f49261c);
        }
        if (this.f49262d != null) {
            objectWriter.q("data").I(iLogger, this.f49262d);
        }
        if (this.f49263e != null) {
            objectWriter.q("cookies").u(this.f49263e);
        }
        if (this.f49264f != null) {
            objectWriter.q("headers").I(iLogger, this.f49264f);
        }
        if (this.f49265g != null) {
            objectWriter.q("env").I(iLogger, this.f49265g);
        }
        if (this.f49267i != null) {
            objectWriter.q("other").I(iLogger, this.f49267i);
        }
        if (this.f49268j != null) {
            objectWriter.q("fragment").I(iLogger, this.f49268j);
        }
        if (this.f49266h != null) {
            objectWriter.q("body_size").I(iLogger, this.f49266h);
        }
        if (this.f49269k != null) {
            objectWriter.q("api_target").I(iLogger, this.f49269k);
        }
        ConcurrentHashMap concurrentHashMap = this.f49270l;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49270l, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
