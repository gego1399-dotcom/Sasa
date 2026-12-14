package C4;

import D4.B;
import D4.C0254b;
import D4.z;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final D4.q f2556a;

    static {
        D4.q qVar = new D4.q();
        C0254b c0254b = z.u;
        if (c0254b.a()) {
            qVar.f3323a = D0.o.n();
            qVar.f3324b = null;
        } else {
            if (!c0254b.b()) {
                throw z.a();
            }
            qVar.f3323a = null;
            qVar.f3324b = B.f3292a.getTracingController();
        }
        f2556a = qVar;
    }
}
