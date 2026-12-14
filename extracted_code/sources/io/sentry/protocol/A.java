package io.sentry.protocol;

import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class A implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49225a;

    /* renamed from: b, reason: collision with root package name */
    public String f49226b;

    /* renamed from: c, reason: collision with root package name */
    public String f49227c;

    /* renamed from: d, reason: collision with root package name */
    public String f49228d;

    /* renamed from: e, reason: collision with root package name */
    public Double f49229e;

    /* renamed from: f, reason: collision with root package name */
    public Double f49230f;

    /* renamed from: g, reason: collision with root package name */
    public Double f49231g;

    /* renamed from: h, reason: collision with root package name */
    public Double f49232h;

    /* renamed from: i, reason: collision with root package name */
    public String f49233i;

    /* renamed from: j, reason: collision with root package name */
    public Double f49234j;

    /* renamed from: k, reason: collision with root package name */
    public List f49235k;

    /* renamed from: l, reason: collision with root package name */
    public HashMap f49236l;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49225a != null) {
            objectWriter.q("rendering_system").u(this.f49225a);
        }
        if (this.f49226b != null) {
            objectWriter.q("type").u(this.f49226b);
        }
        if (this.f49227c != null) {
            objectWriter.q("identifier").u(this.f49227c);
        }
        if (this.f49228d != null) {
            objectWriter.q("tag").u(this.f49228d);
        }
        if (this.f49229e != null) {
            objectWriter.q(Param.WIDTH).C(this.f49229e);
        }
        if (this.f49230f != null) {
            objectWriter.q(Param.HEIGHT).C(this.f49230f);
        }
        if (this.f49231g != null) {
            objectWriter.q(Param.f34045X).C(this.f49231g);
        }
        if (this.f49232h != null) {
            objectWriter.q(Param.f34046Y).C(this.f49232h);
        }
        if (this.f49233i != null) {
            objectWriter.q(RemoteMessageConst.Notification.VISIBILITY).u(this.f49233i);
        }
        if (this.f49234j != null) {
            objectWriter.q(Param.ALPHA).C(this.f49234j);
        }
        List list = this.f49235k;
        if (list != null && !list.isEmpty()) {
            objectWriter.q("children").I(iLogger, this.f49235k);
        }
        HashMap hashMap = this.f49236l;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49236l.get(str));
            }
        }
        objectWriter.F();
    }
}
