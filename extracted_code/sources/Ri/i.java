package ri;

import Rj.B;
import Rj.InterfaceC0848d;
import Rj.y;
import dl.C3029F;
import kotlin.jvm.internal.w;
import oi.C4529e;

/* loaded from: classes4.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final C3029F f54635a = new C3029F("call-context");

    /* renamed from: b, reason: collision with root package name */
    public static final Mi.a f54636b;

    static {
        y yVar;
        InterfaceC0848d b7 = w.f50902a.b(C4529e.class);
        try {
            yVar = w.b(C4529e.class, B.f14555c);
        } catch (Throwable unused) {
            yVar = null;
        }
        f54636b = new Mi.a("client-config", new Qi.a(b7, yVar));
    }
}
