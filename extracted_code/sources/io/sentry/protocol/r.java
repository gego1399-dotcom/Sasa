package io.sentry.protocol;

import Rh.C;
import io.sentry.C3856f1;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryBaseEvent;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class r implements P {

    /* renamed from: a, reason: collision with root package name */
    public List f49418a;

    /* renamed from: b, reason: collision with root package name */
    public List f49419b;

    /* renamed from: c, reason: collision with root package name */
    public Map f49420c;

    /* renamed from: d, reason: collision with root package name */
    public String f49421d;

    /* renamed from: e, reason: collision with root package name */
    public String f49422e;

    /* renamed from: f, reason: collision with root package name */
    public String f49423f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f49424g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f49425h;

    /* renamed from: i, reason: collision with root package name */
    public String f49426i;

    /* renamed from: j, reason: collision with root package name */
    public String f49427j;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f49428k;

    /* renamed from: l, reason: collision with root package name */
    public String f49429l;
    public Boolean m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public String f49430o;

    /* renamed from: p, reason: collision with root package name */
    public String f49431p;

    /* renamed from: q, reason: collision with root package name */
    public String f49432q;

    /* renamed from: r, reason: collision with root package name */
    public String f49433r;

    /* renamed from: s, reason: collision with root package name */
    public String f49434s;

    /* renamed from: t, reason: collision with root package name */
    public ConcurrentHashMap f49435t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    public C3856f1 f49436v;

    public final boolean equals(Object obj) {
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return Objects.equals(this.f49418a, rVar.f49418a) && Objects.equals(this.f49419b, rVar.f49419b) && Objects.equals(this.f49420c, rVar.f49420c) && Objects.equals(this.f49421d, rVar.f49421d) && Objects.equals(this.f49422e, rVar.f49422e) && Objects.equals(this.f49423f, rVar.f49423f) && Objects.equals(this.f49424g, rVar.f49424g) && Objects.equals(this.f49425h, rVar.f49425h) && Objects.equals(this.f49426i, rVar.f49426i) && Objects.equals(this.f49427j, rVar.f49427j) && Objects.equals(this.f49428k, rVar.f49428k) && Objects.equals(this.f49429l, rVar.f49429l) && Objects.equals(this.m, rVar.m) && Objects.equals(this.n, rVar.n) && Objects.equals(this.f49430o, rVar.f49430o) && Objects.equals(this.f49431p, rVar.f49431p) && Objects.equals(this.f49432q, rVar.f49432q) && Objects.equals(this.f49433r, rVar.f49433r) && Objects.equals(this.f49434s, rVar.f49434s) && Objects.equals(this.f49435t, rVar.f49435t) && Objects.equals(this.u, rVar.u) && Objects.equals(this.f49436v, rVar.f49436v);
    }

    public final int hashCode() {
        return Objects.hash(this.f49418a, this.f49419b, this.f49420c, null, this.f49421d, this.f49422e, this.f49423f, this.f49424g, this.f49425h, this.f49426i, this.f49427j, this.f49428k, this.f49429l, this.m, this.n, this.f49430o, this.f49431p, this.f49432q, this.f49433r, this.f49434s, this.f49435t, this.u, this.f49436v);
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49421d != null) {
            objectWriter.q("filename").u(this.f49421d);
        }
        if (this.f49422e != null) {
            objectWriter.q("function").u(this.f49422e);
        }
        if (this.f49423f != null) {
            objectWriter.q("module").u(this.f49423f);
        }
        if (this.f49424g != null) {
            objectWriter.q("lineno").C(this.f49424g);
        }
        if (this.f49425h != null) {
            objectWriter.q("colno").C(this.f49425h);
        }
        if (this.f49426i != null) {
            objectWriter.q("abs_path").u(this.f49426i);
        }
        if (this.f49427j != null) {
            objectWriter.q("context_line").u(this.f49427j);
        }
        if (this.f49428k != null) {
            objectWriter.q("in_app").L(this.f49428k);
        }
        if (this.f49429l != null) {
            objectWriter.q("package").u(this.f49429l);
        }
        if (this.m != null) {
            objectWriter.q("native").L(this.m);
        }
        if (this.n != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.PLATFORM).u(this.n);
        }
        if (this.f49430o != null) {
            objectWriter.q("image_addr").u(this.f49430o);
        }
        if (this.f49431p != null) {
            objectWriter.q("symbol_addr").u(this.f49431p);
        }
        if (this.f49432q != null) {
            objectWriter.q("instruction_addr").u(this.f49432q);
        }
        if (this.f49433r != null) {
            objectWriter.q("addr_mode").u(this.f49433r);
        }
        if (this.u != null) {
            objectWriter.q("raw_function").u(this.u);
        }
        if (this.f49434s != null) {
            objectWriter.q("symbol").u(this.f49434s);
        }
        if (this.f49436v != null) {
            objectWriter.q("lock").I(iLogger, this.f49436v);
        }
        List list = this.f49418a;
        if (list != null && !list.isEmpty()) {
            objectWriter.q("pre_context").I(iLogger, this.f49418a);
        }
        List list2 = this.f49419b;
        if (list2 != null && !list2.isEmpty()) {
            objectWriter.q("post_context").I(iLogger, this.f49419b);
        }
        Map map = this.f49420c;
        if (map != null && !map.isEmpty()) {
            objectWriter.q("vars").I(iLogger, this.f49420c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49435t;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49435t, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
