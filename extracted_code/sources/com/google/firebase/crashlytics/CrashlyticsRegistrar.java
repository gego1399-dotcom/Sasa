package com.google.firebase.crashlytics;

import B5.K;
import Gd.a;
import Gd.b;
import Gd.c;
import Id.j;
import Id.t;
import Ie.d;
import androidx.room.I;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import nl.C4452c;

/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f33029d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final t f33030a = new t(a.class, ExecutorService.class);

    /* renamed from: b, reason: collision with root package name */
    public final t f33031b = new t(b.class, ExecutorService.class);

    /* renamed from: c, reason: collision with root package name */
    public final t f33032c = new t(c.class, ExecutorService.class);

    static {
        d dVar = d.f7936a;
        Map map = Ie.c.f7935b;
        if (map.containsKey(dVar)) {
            dVar.toString();
        } else {
            map.put(dVar, new Ie.a(new C4452c(true)));
            dVar.toString();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Id.a b7 = Id.b.b(Kd.d.class);
        b7.f7871c = "fire-cls";
        b7.a(j.b(FirebaseApp.class));
        b7.a(j.b(ze.d.class));
        b7.a(new j(this.f33030a, 1, 0));
        b7.a(new j(this.f33031b, 1, 0));
        b7.a(new j(this.f33032c, 1, 0));
        b7.a(new j(0, 2, Ld.c.class));
        b7.a(new j(0, 2, AnalyticsConnector.class));
        b7.a(new j(0, 2, Ge.a.class));
        b7.f7875g = new K(8, this);
        b7.c(2);
        return Arrays.asList(b7.b(), I.Z("fire-cls", "20.0.5"));
    }
}
