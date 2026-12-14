package com.shakebugs.shake.internal;

import B.C0133e0;
import com.shakebugs.shake.internal.helpers.BackgroundObserver;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.k0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2757k0 implements InterfaceC2787s {

    /* renamed from: a, reason: collision with root package name */
    private final BackgroundObserver f40756a;

    /* renamed from: b, reason: collision with root package name */
    private final n9 f40757b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f40758c;

    /* renamed from: d, reason: collision with root package name */
    private final dl.G f40759d;

    public C2757k0(BackgroundObserver backgroundObserver, n9 ticketRepository, ia userRepository) {
        Intrinsics.d(backgroundObserver, "backgroundObserver");
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        this.f40756a = backgroundObserver;
        this.f40757b = ticketRepository;
        this.f40758c = userRepository;
        C4061e c4061e = dl.W.f42970a;
        this.f40759d = dl.J.b(ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void b() {
    }

    public final void c() {
        this.f40756a.a(this);
        this.f40756a.a();
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void a() {
        dl.J.x(this.f40759d, null, null, new C0133e0(this, null, 24), 3);
    }
}
