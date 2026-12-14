package ri;

import Rj.B;
import Rj.InterfaceC0848d;
import Rj.y;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.o;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import ui.K;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Mi.a f54634a;

    static {
        y yVar;
        x xVar = w.f50902a;
        InterfaceC0848d b7 = xVar.b(Map.class);
        try {
            yVar = xVar.d(xVar.m(xVar.b(Map.class), Arrays.asList(AbstractC2083t.A(w.b(g.class, B.f14555c)), AbstractC2083t.A(w.a(Object.class))), false));
        } catch (Throwable unused) {
            yVar = null;
        }
        f54634a = new Mi.a("EngineCapabilities", new Qi.a(b7, yVar));
        o.i(K.f55870a);
    }
}
