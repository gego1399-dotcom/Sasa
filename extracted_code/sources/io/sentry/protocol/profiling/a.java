package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class a implements P {

    /* renamed from: a, reason: collision with root package name */
    public List f49394a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public List f49395b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public List f49396c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public Map f49397d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public ConcurrentHashMap f49398e;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("samples").I(iLogger, this.f49394a);
        objectWriter.q("stacks").I(iLogger, this.f49395b);
        objectWriter.q("frames").I(iLogger, this.f49396c);
        objectWriter.q("thread_metadata").I(iLogger, this.f49397d);
        ConcurrentHashMap concurrentHashMap = this.f49398e;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49398e.get(str));
            }
        }
        objectWriter.F();
    }
}
