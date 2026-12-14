package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.v1;
import io.sentry.x1;
import io.sentry.z1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class SentryTransaction extends SentryBaseEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49278a;

    /* renamed from: b, reason: collision with root package name */
    public Double f49279b;

    /* renamed from: c, reason: collision with root package name */
    public Double f49280c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f49281d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f49282e;

    /* renamed from: f, reason: collision with root package name */
    public x f49283f;

    /* renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap f49284g;

    public SentryTransaction(v1 v1Var) {
        super(v1Var.g());
        this.f49281d = new ArrayList();
        this.f49282e = new HashMap();
        this.f49279b = Double.valueOf(v1Var.u().d() / 1.0E9d);
        this.f49280c = Double.valueOf(v1Var.u().c(v1Var.s()) / 1.0E9d);
        this.f49278a = v1Var.getName();
        Iterator it = ((CopyOnWriteArrayList) v1Var.y()).iterator();
        while (it.hasNext()) {
            x1 x1Var = (x1) it.next();
            if (Boolean.TRUE.equals(x1Var.C())) {
                this.f49281d.add(new q(x1Var));
            }
        }
        Contexts contexts = getContexts();
        contexts.m(v1Var.z());
        z1 r5 = v1Var.r();
        Map A9 = v1Var.A();
        z1 z1Var = new z1(r5.f49704a, r5.f49705b, r5.f49706c, r5.f49708e, r5.f49709f, r5.f49707d, r5.f49710g, r5.f49712i);
        for (Map.Entry entry : r5.f49711h.entrySet()) {
            setTag((String) entry.getKey(), (String) entry.getValue());
        }
        if (A9 != null) {
            for (Map.Entry entry2 : ((ConcurrentHashMap) A9).entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (str != null) {
                    if (value == null) {
                        z1Var.f49713j.remove(str);
                    } else {
                        z1Var.f49713j.put(str, value);
                    }
                }
            }
        }
        FeatureFlags featureFlags = r5.n.getFeatureFlags();
        if (featureFlags != null) {
            for (g gVar : featureFlags.a()) {
                String str2 = "flag.evaluation." + gVar.a();
                Boolean b7 = gVar.b();
                if (str2 != null) {
                    z1Var.f49713j.put(str2, b7);
                }
            }
        }
        contexts.x(z1Var);
        this.f49283f = new x(v1Var.C().apiName());
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49278a != null) {
            objectWriter.q(SentryEvent.JsonKeys.TRANSACTION).u(this.f49278a);
        }
        objectWriter.q("start_timestamp").I(iLogger, Vb.c.s(this.f49279b.doubleValue()));
        if (this.f49280c != null) {
            objectWriter.q("timestamp").I(iLogger, Vb.c.s(this.f49280c.doubleValue()));
        }
        ArrayList arrayList = this.f49281d;
        if (!arrayList.isEmpty()) {
            objectWriter.q("spans").I(iLogger, arrayList);
        }
        objectWriter.q("type").u(SentryEvent.JsonKeys.TRANSACTION);
        HashMap hashMap = this.f49282e;
        if (!hashMap.isEmpty()) {
            objectWriter.q("measurements").I(iLogger, hashMap);
        }
        objectWriter.q("transaction_info").I(iLogger, this.f49283f);
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
        ConcurrentHashMap concurrentHashMap = this.f49284g;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49284g, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }

    public SentryTransaction(ArrayList arrayList, HashMap hashMap, x xVar) {
        Double valueOf = Double.valueOf(0.0d);
        ArrayList arrayList2 = new ArrayList();
        this.f49281d = arrayList2;
        HashMap hashMap2 = new HashMap();
        this.f49282e = hashMap2;
        this.f49278a = "";
        this.f49279b = valueOf;
        this.f49280c = null;
        arrayList2.addAll(arrayList);
        hashMap2.putAll(hashMap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f49282e.putAll(((q) it.next()).f49417l);
        }
        this.f49283f = xVar;
    }
}
