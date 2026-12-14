package wi;

import Fi.C0382g;
import Fi.C0386k;
import Fi.InterfaceC0391p;
import Fi.M;
import Fi.s;
import Fi.t;
import Kj.p;
import io.ktor.utils.io.InterfaceC3796t;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import vi.C5065b;

/* renamed from: wi.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5119f extends Cj.i implements p {

    /* renamed from: j, reason: collision with root package name */
    public int f57064j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Ci.c f57065k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ InterfaceC3796t f57066l;
    public /* synthetic */ Qi.a m;
    public final /* synthetic */ Set n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f57067o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C5065b f57068p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5119f(List list, Set set, Continuation continuation, C5065b c5065b) {
        super(5, continuation);
        this.n = set;
        this.f57067o = list;
        this.f57068p = c5065b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Charset charset;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f57064j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        Ci.c cVar = this.f57065k;
        InterfaceC3796t interfaceC3796t = this.f57066l;
        Qi.a aVar = this.m;
        C0382g p10 = jc.g.p(cVar);
        if (p10 == null) {
            return null;
        }
        InterfaceC0391p a2 = kotlin.jvm.internal.j.M(cVar).a();
        Charset defaultCharset = kotlin.text.a.f50919a;
        Intrinsics.d(a2, "<this>");
        Intrinsics.d(defaultCharset, "defaultCharset");
        List list = t.f5242a;
        Iterator it = CollectionsKt.w0(io.sentry.config.a.R(a2.get("Accept-Charset")), new s()).iterator();
        while (true) {
            if (!it.hasNext()) {
                charset = null;
                break;
            }
            String name = ((C0386k) it.next()).f5229a;
            if (Intrinsics.areEqual(name, "*")) {
                charset = defaultCharset;
                break;
            }
            Charset charset2 = kotlin.text.a.f50919a;
            Intrinsics.d(name, "name");
            if (Charset.isSupported(name)) {
                charset = Charset.forName(name);
                Intrinsics.c(charset, "forName(...)");
                break;
            }
        }
        Charset charset3 = charset == null ? defaultCharset : charset;
        M url = kotlin.jvm.internal.j.M(cVar).getUrl();
        this.f57065k = null;
        this.f57066l = null;
        this.f57064j = 1;
        Object b7 = i.b(this.n, this.f57067o, url, aVar, interfaceC3796t, p10, charset3, this);
        return b7 == coroutine_suspended ? coroutine_suspended : b7;
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        List list = this.f57067o;
        C5065b c5065b = this.f57068p;
        C5119f c5119f = new C5119f(list, this.n, (Continuation) obj5, c5065b);
        c5119f.f57065k = (Ci.c) obj2;
        c5119f.f57066l = (InterfaceC3796t) obj3;
        c5119f.m = (Qi.a) obj4;
        return c5119f.invokeSuspend(Unit.INSTANCE);
    }
}
