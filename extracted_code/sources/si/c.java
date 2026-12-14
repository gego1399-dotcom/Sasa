package si;

import Aj.i;
import Aj.k;
import C3.h;
import Rd.A0;
import com.shakebugs.shake.internal.O2;
import dl.C3027D;
import dl.C3049j0;
import dl.C3059o0;
import dl.C3064r0;
import dl.G0;
import dl.H;
import dl.InterfaceC3061p0;
import dl.InterfaceC3068u;
import dl.J;
import hh.C3598b;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import ui.K;
import zi.C5427a;

/* loaded from: classes4.dex */
public final class c extends ri.f {

    /* renamed from: i, reason: collision with root package name */
    public static final Lazy f54897i = LazyKt.lazy(new o6.a(17));

    /* renamed from: d, reason: collision with root package name */
    public final h f54898d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f54899e = ArraysKt.o0(new ri.g[]{K.f55870a, Ai.a.f831a, C5427a.f59197a});

    /* renamed from: f, reason: collision with root package name */
    public final k f54900f;

    /* renamed from: g, reason: collision with root package name */
    public final k f54901g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f54902h;

    public c(h hVar) {
        this.f54898d = hVar;
        Map synchronizedMap = Collections.synchronizedMap(new Mi.k(new O2(1, this, c.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0, 24), new K0(11), hVar.f2540b));
        Intrinsics.c(synchronizedMap, "synchronizedMap(...)");
        this.f54902h = synchronizedMap;
        i iVar = super.getCoroutineContext().get(C3059o0.f43021a);
        Intrinsics.checkNotNull(iVar);
        k L10 = A0.L(new G0((InterfaceC3061p0) iVar), new Mi.g(C3027D.f42929a, 0));
        this.f54900f = L10;
        this.f54901g = super.getCoroutineContext().plus(L10);
        J.w(C3049j0.f43008a, super.getCoroutineContext(), H.f42934c, new C3598b(this, null, 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x006f, code lost:
    
        if (r2 == r6) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Bi.d r23, Cj.c r24) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: si.c.a(Bi.d, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Gl.A r17, Gl.D r18, Aj.k r19, Bi.d r20, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: si.c.b(Gl.A, Gl.D, Aj.k, Bi.d, Cj.c):java.lang.Object");
    }

    @Override // ri.f, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        i iVar = this.f54900f.get(C3059o0.f43021a);
        Intrinsics.b(iVar, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        ((C3064r0) ((InterfaceC3068u) iVar)).h0();
    }

    @Override // ri.f, dl.G
    public final k getCoroutineContext() {
        return this.f54901g;
    }

    @Override // ri.f, ri.d
    public final Set p1() {
        return this.f54899e;
    }
}
