package Em;

import java.io.IOException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class E extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final Method f4331c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4332d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0310o f4333e;

    public E(Method method, int i10, InterfaceC0310o interfaceC0310o) {
        this.f4331c = method;
        this.f4332d = i10;
        this.f4333e = interfaceC0310o;
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        int i10 = this.f4332d;
        Method method = this.f4331c;
        if (obj == null) {
            throw e0.m(method, i10, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            s6.f4375k = (Gl.G) this.f4333e.h(obj);
        } catch (IOException e10) {
            throw e0.n(method, e10, i10, Rh.C.q("Unable to convert ", " to RequestBody", obj), new Object[0]);
        }
    }
}
