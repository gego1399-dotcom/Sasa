package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.protocol.User;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class i implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49348a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f49349b;

    /* renamed from: c, reason: collision with root package name */
    public String f49350c;

    /* renamed from: d, reason: collision with root package name */
    public String f49351d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f49352e;

    /* renamed from: f, reason: collision with root package name */
    public String f49353f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f49354g;

    /* renamed from: h, reason: collision with root package name */
    public String f49355h;

    /* renamed from: i, reason: collision with root package name */
    public String f49356i;

    /* renamed from: j, reason: collision with root package name */
    public ConcurrentHashMap f49357j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (io.sentry.util.a.g(this.f49348a, iVar.f49348a) && io.sentry.util.a.g(this.f49349b, iVar.f49349b) && io.sentry.util.a.g(this.f49350c, iVar.f49350c) && io.sentry.util.a.g(this.f49351d, iVar.f49351d) && io.sentry.util.a.g(this.f49352e, iVar.f49352e) && io.sentry.util.a.g(this.f49353f, iVar.f49353f) && io.sentry.util.a.g(this.f49354g, iVar.f49354g) && io.sentry.util.a.g(this.f49355h, iVar.f49355h) && io.sentry.util.a.g(this.f49356i, iVar.f49356i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49348a, this.f49349b, this.f49350c, this.f49351d, this.f49352e, this.f49353f, this.f49354g, this.f49355h, this.f49356i});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49348a != null) {
            objectWriter.q("name").u(this.f49348a);
        }
        if (this.f49349b != null) {
            objectWriter.q(User.JsonKeys.ID).C(this.f49349b);
        }
        if (this.f49350c != null) {
            objectWriter.q("vendor_id").u(this.f49350c);
        }
        if (this.f49351d != null) {
            objectWriter.q("vendor_name").u(this.f49351d);
        }
        if (this.f49352e != null) {
            objectWriter.q("memory_size").C(this.f49352e);
        }
        if (this.f49353f != null) {
            objectWriter.q("api_type").u(this.f49353f);
        }
        if (this.f49354g != null) {
            objectWriter.q("multi_threaded_rendering").L(this.f49354g);
        }
        if (this.f49355h != null) {
            objectWriter.q("version").u(this.f49355h);
        }
        if (this.f49356i != null) {
            objectWriter.q("npot_support").u(this.f49356i);
        }
        ConcurrentHashMap concurrentHashMap = this.f49357j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49357j, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
