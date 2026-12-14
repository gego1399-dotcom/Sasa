package Em;

import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public final class H extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4342c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f4343d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4344e;

    public /* synthetic */ H(Method method, int i10, int i11) {
        this.f4342c = i11;
        this.f4343d = method;
        this.f4344e = i10;
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        switch (this.f4342c) {
            case 0:
                Gl.r rVar = (Gl.r) obj;
                if (rVar == null) {
                    throw e0.m(this.f4343d, this.f4344e, "Headers parameter must not be null.", new Object[0]);
                }
                Gl.q qVar = s6.f4370f;
                qVar.getClass();
                int size = rVar.size();
                for (int i10 = 0; i10 < size; i10++) {
                    qVar.b(rVar.n(i10), rVar.t(i10));
                }
                return;
            default:
                if (obj == null) {
                    throw e0.m(this.f4343d, this.f4344e, "@Url parameter is null.", new Object[0]);
                }
                s6.f4367c = obj.toString();
                return;
        }
    }
}
