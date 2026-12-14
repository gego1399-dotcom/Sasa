package pi;

import Aj.k;
import Rj.InterfaceC0848d;
import Rj.y;
import dl.G;
import io.sentry.SentryBaseEvent;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import oi.C4526b;

/* renamed from: pi.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4595f implements G {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f54011d;

    /* renamed from: e, reason: collision with root package name */
    public static final Mi.a f54012e;

    /* renamed from: a, reason: collision with root package name */
    public final C4526b f54013a;

    /* renamed from: b, reason: collision with root package name */
    public Bi.b f54014b;

    /* renamed from: c, reason: collision with root package name */
    public Ci.c f54015c;
    private volatile /* synthetic */ int received = 0;

    static {
        y yVar;
        InterfaceC0848d b7 = w.f50902a.b(Object.class);
        try {
            yVar = w.a(Object.class);
        } catch (Throwable unused) {
            yVar = null;
        }
        f54012e = new Mi.a("CustomResponse", new Qi.a(b7, yVar));
        f54011d = AtomicIntegerFieldUpdater.newUpdater(C4595f.class, "received");
    }

    public C4595f(C4526b c4526b) {
        this.f54013a = c4526b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        if (r8 != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Qi.a r7, Cj.c r8) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pi.C4595f.a(Qi.a, Cj.c):java.lang.Object");
    }

    public boolean b() {
        return false;
    }

    public final Bi.b c() {
        Bi.b bVar = this.f54014b;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k(SentryBaseEvent.JsonKeys.REQUEST);
        throw null;
    }

    public final Ci.c d() {
        Ci.c cVar = this.f54015c;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.k("response");
        throw null;
    }

    public Object e() {
        return d().c();
    }

    public final Mi.f getAttributes() {
        return c().getAttributes();
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return d().getCoroutineContext();
    }

    public final String toString() {
        return "HttpClientCall[" + c().getUrl() + ", " + d().f() + ']';
    }
}
