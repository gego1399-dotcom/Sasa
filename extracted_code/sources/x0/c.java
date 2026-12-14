package x0;

import kotlin.jvm.functions.Function1;
import o2.C4479d;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class c implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC5178a f57308a = f.f57312a;

    /* renamed from: b, reason: collision with root package name */
    public C4479d f57309b;

    public final C4479d a(Function1 function1) {
        C4479d c4479d = new C4479d(26, false);
        c4479d.f53358b = function1;
        this.f57309b = c4479d;
        return c4479d;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f57308a.getDensity().f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f57308a.getDensity().getDensity();
    }
}
