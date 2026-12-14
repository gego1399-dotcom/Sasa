package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3879a implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49286a;

    /* renamed from: b, reason: collision with root package name */
    public Date f49287b;

    /* renamed from: c, reason: collision with root package name */
    public String f49288c;

    /* renamed from: d, reason: collision with root package name */
    public String f49289d;

    /* renamed from: e, reason: collision with root package name */
    public String f49290e;

    /* renamed from: f, reason: collision with root package name */
    public String f49291f;

    /* renamed from: g, reason: collision with root package name */
    public String f49292g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractMap f49293h;

    /* renamed from: i, reason: collision with root package name */
    public List f49294i;

    /* renamed from: j, reason: collision with root package name */
    public String f49295j;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f49296k;

    /* renamed from: l, reason: collision with root package name */
    public Boolean f49297l;
    public List m;
    public ConcurrentHashMap n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3879a.class != obj.getClass()) {
            return false;
        }
        C3879a c3879a = (C3879a) obj;
        return io.sentry.util.a.g(this.f49286a, c3879a.f49286a) && io.sentry.util.a.g(this.f49287b, c3879a.f49287b) && io.sentry.util.a.g(this.f49288c, c3879a.f49288c) && io.sentry.util.a.g(this.f49289d, c3879a.f49289d) && io.sentry.util.a.g(this.f49290e, c3879a.f49290e) && io.sentry.util.a.g(this.f49291f, c3879a.f49291f) && io.sentry.util.a.g(this.f49292g, c3879a.f49292g) && io.sentry.util.a.g(this.f49293h, c3879a.f49293h) && io.sentry.util.a.g(this.f49296k, c3879a.f49296k) && io.sentry.util.a.g(this.f49294i, c3879a.f49294i) && io.sentry.util.a.g(this.f49295j, c3879a.f49295j) && io.sentry.util.a.g(this.f49297l, c3879a.f49297l) && io.sentry.util.a.g(this.m, c3879a.m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49286a, this.f49287b, this.f49288c, this.f49289d, this.f49290e, this.f49291f, this.f49292g, this.f49293h, this.f49296k, this.f49294i, this.f49295j, this.f49297l, this.m});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49286a != null) {
            objectWriter.q("app_identifier").u(this.f49286a);
        }
        if (this.f49287b != null) {
            objectWriter.q("app_start_time").I(iLogger, this.f49287b);
        }
        if (this.f49288c != null) {
            objectWriter.q("device_app_hash").u(this.f49288c);
        }
        if (this.f49289d != null) {
            objectWriter.q("build_type").u(this.f49289d);
        }
        if (this.f49290e != null) {
            objectWriter.q("app_name").u(this.f49290e);
        }
        if (this.f49291f != null) {
            objectWriter.q("app_version").u(this.f49291f);
        }
        if (this.f49292g != null) {
            objectWriter.q("app_build").u(this.f49292g);
        }
        AbstractMap abstractMap = this.f49293h;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            objectWriter.q("permissions").I(iLogger, this.f49293h);
        }
        if (this.f49296k != null) {
            objectWriter.q("in_foreground").L(this.f49296k);
        }
        if (this.f49294i != null) {
            objectWriter.q("view_names").I(iLogger, this.f49294i);
        }
        if (this.f49295j != null) {
            objectWriter.q("start_type").u(this.f49295j);
        }
        if (this.f49297l != null) {
            objectWriter.q("is_split_apks").L(this.f49297l);
        }
        List list = this.m;
        if (list != null && !list.isEmpty()) {
            objectWriter.q("split_names").I(iLogger, this.m);
        }
        ConcurrentHashMap concurrentHashMap = this.n;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.n.get(str));
            }
        }
        objectWriter.F();
    }
}
