package io.sentry.protocol;

import Rh.C;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.protocol.User;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class u implements P {

    /* renamed from: a, reason: collision with root package name */
    public Long f49442a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f49443b;

    /* renamed from: c, reason: collision with root package name */
    public String f49444c;

    /* renamed from: d, reason: collision with root package name */
    public String f49445d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f49446e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f49447f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f49448g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f49449h;

    /* renamed from: i, reason: collision with root package name */
    public t f49450i;

    /* renamed from: j, reason: collision with root package name */
    public Map f49451j;

    /* renamed from: k, reason: collision with root package name */
    public ConcurrentHashMap f49452k;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49442a != null) {
            objectWriter.q(User.JsonKeys.ID).C(this.f49442a);
        }
        if (this.f49443b != null) {
            objectWriter.q(RemoteMessageConst.Notification.PRIORITY).C(this.f49443b);
        }
        if (this.f49444c != null) {
            objectWriter.q("name").u(this.f49444c);
        }
        if (this.f49445d != null) {
            objectWriter.q("state").u(this.f49445d);
        }
        if (this.f49446e != null) {
            objectWriter.q("crashed").L(this.f49446e);
        }
        if (this.f49447f != null) {
            objectWriter.q("current").L(this.f49447f);
        }
        if (this.f49448g != null) {
            objectWriter.q("daemon").L(this.f49448g);
        }
        if (this.f49449h != null) {
            objectWriter.q("main").L(this.f49449h);
        }
        if (this.f49450i != null) {
            objectWriter.q("stacktrace").I(iLogger, this.f49450i);
        }
        if (this.f49451j != null) {
            objectWriter.q("held_locks").I(iLogger, this.f49451j);
        }
        ConcurrentHashMap concurrentHashMap = this.f49452k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49452k, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
