package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class c5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40365a;

    /* renamed from: b, reason: collision with root package name */
    private final s9 f40366b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2803w1 f40367c;

    /* renamed from: d, reason: collision with root package name */
    private final b6 f40368d;

    /* renamed from: e, reason: collision with root package name */
    private final ExecutorService f40369e;

    /* renamed from: f, reason: collision with root package name */
    private final q7 f40370f;

    /* renamed from: g, reason: collision with root package name */
    private final b5 f40371g;

    public c5(InterfaceC2758k1 interfaceC2758k1, s9 s9Var, InterfaceC2803w1 interfaceC2803w1, b6 b6Var, ExecutorService executorService, q7 q7Var, b5 b5Var) {
        this.f40365a = interfaceC2758k1;
        this.f40366b = s9Var;
        this.f40367c = interfaceC2803w1;
        this.f40368d = b6Var;
        this.f40369e = executorService;
        this.f40370f = q7Var;
        this.f40371g = b5Var;
    }

    public List a() {
        return this.f40365a.m();
    }

    public void b(NotificationEvent notificationEvent) {
        if (notificationEvent == null || !this.f40367c.k()) {
            return;
        }
        this.f40369e.execute(new md.K(24, this, notificationEvent, false));
    }

    public void a(NotificationEvent notificationEvent) {
        NotificationEvent a2;
        if (notificationEvent == null || !this.f40367c.k() || (a2 = this.f40368d.a(notificationEvent)) == null) {
            return;
        }
        b(a2);
    }
}
