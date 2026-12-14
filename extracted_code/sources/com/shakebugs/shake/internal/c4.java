package com.shakebugs.shake.internal;

import com.shakebugs.shake.LogLevel;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class c4 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40361a;

    /* renamed from: b, reason: collision with root package name */
    private final s9 f40362b;

    /* renamed from: c, reason: collision with root package name */
    private final ExecutorService f40363c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC2803w1 f40364d;

    public c4(InterfaceC2758k1 interfaceC2758k1, s9 s9Var, InterfaceC2803w1 interfaceC2803w1, ExecutorService executorService) {
        this.f40361a = interfaceC2758k1;
        this.f40362b = s9Var;
        this.f40363c = executorService;
        this.f40364d = interfaceC2803w1;
    }

    public List b() {
        return this.f40361a.q();
    }

    public void a(LogLevel logLevel, String str) {
        if (!this.f40364d.k() || logLevel == null || str == null) {
            return;
        }
        this.f40363c.execute(new Ac.d(this, logLevel, t8.a(str, 5120), 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(LogLevel logLevel) {
        return logLevel.toString().toUpperCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a() {
        return this.f40362b.a();
    }
}
