package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.SystemEvent;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class b9 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40347a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2758k1 f40348b;

    /* renamed from: c, reason: collision with root package name */
    private final ExecutorService f40349c;

    public b9(InterfaceC2803w1 interfaceC2803w1, InterfaceC2758k1 interfaceC2758k1, ExecutorService executorService) {
        this.f40347a = interfaceC2803w1;
        this.f40348b = interfaceC2758k1;
        this.f40349c = executorService;
    }

    public void b() {
        if (this.f40347a.k()) {
            a(SystemEvent.buildBackgroundSystemEvent());
        }
    }

    public void c() {
        if (this.f40347a.k()) {
            a(SystemEvent.buildForegroundSystemEvent());
        }
    }

    public List d() {
        return this.f40348b.j();
    }

    public void e() {
    }

    public void a() {
        if (this.f40347a.k()) {
            a(SystemEvent.buildAppLaunchedSystemEvent());
        }
    }

    private void a(SystemEvent systemEvent) {
        this.f40349c.execute(new md.K(22, this, systemEvent, false));
    }
}
