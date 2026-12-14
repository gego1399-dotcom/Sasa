package com.shakebugs.shake.internal;

/* loaded from: classes4.dex */
public class c8 implements Gl.v {
    @Override // Gl.v
    public Gl.I intercept(Gl.u uVar) {
        Ll.f fVar = (Ll.f) uVar;
        Gl.C b7 = fVar.f9903e.b();
        b7.a("X-OS", "Android");
        b7.a("X-PLATFORM", AbstractC2792t0.f().getPlatform());
        b7.a("X-SHAKE-VERSION", "17.0.2");
        b7.a("X-APP-ID", AbstractC2792t0.c());
        b7.a("X-DEVICE-ID", a6.d(AbstractC2792t0.b(), "app_uuid"));
        return fVar.b(b7.b());
    }
}
