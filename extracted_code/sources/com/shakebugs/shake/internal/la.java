package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.da;
import com.shakebugs.shake.internal.ea;
import com.shakebugs.shake.internal.f6;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class la {

    /* renamed from: a, reason: collision with root package name */
    private final f6 f40820a;

    /* renamed from: b, reason: collision with root package name */
    private final ea f40821b;

    /* renamed from: c, reason: collision with root package name */
    private final da f40822c;

    /* renamed from: d, reason: collision with root package name */
    private final x8 f40823d;

    /* renamed from: e, reason: collision with root package name */
    private final ca f40824e;

    /* renamed from: f, reason: collision with root package name */
    private final dl.G f40825f;

    /* renamed from: g, reason: collision with root package name */
    private final fl.m f40826g;

    public la(f6 registerUserUseCase, ea updateUserMetadataUseCase, da updateUserIdUseCase, x8 syncUserUseCase, ca unregisterUserUseCase) {
        Intrinsics.d(registerUserUseCase, "registerUserUseCase");
        Intrinsics.d(updateUserMetadataUseCase, "updateUserMetadataUseCase");
        Intrinsics.d(updateUserIdUseCase, "updateUserIdUseCase");
        Intrinsics.d(syncUserUseCase, "syncUserUseCase");
        Intrinsics.d(unregisterUserUseCase, "unregisterUserUseCase");
        this.f40820a = registerUserUseCase;
        this.f40821b = updateUserMetadataUseCase;
        this.f40822c = updateUserIdUseCase;
        this.f40823d = syncUserUseCase;
        this.f40824e = unregisterUserUseCase;
        C4061e c4061e = dl.W.f42970a;
        il.d b7 = dl.J.b(ExecutorC4060d.f50774b);
        this.f40825f = b7;
        fl.i a2 = Rd.A0.a(Integer.MAX_VALUE, null, null, 6);
        dl.J.x(b7, null, null, new T0.B0(a2, null, 1), 3);
        this.f40826g = a2;
    }

    public final void a(f6.a aVar) {
        this.f40826g.n(dl.J.x(this.f40825f, null, dl.H.f42933b, new B1(this, aVar, null), 1));
    }

    public final void b() {
        this.f40826g.n(dl.J.x(this.f40825f, null, dl.H.f42933b, new C1(this, null, 1), 1));
    }

    public final void a(ea.a aVar) {
        this.f40826g.n(dl.J.x(this.f40825f, null, dl.H.f42933b, new E1(this, aVar, null), 1));
    }

    public final void a(da.a aVar) {
        this.f40826g.n(dl.J.x(this.f40825f, null, dl.H.f42933b, new D1(this, aVar, null), 1));
    }

    public final void a() {
        this.f40826g.n(dl.J.x(this.f40825f, null, dl.H.f42933b, new C1(this, null, 0), 1));
    }
}
