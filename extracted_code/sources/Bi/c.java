package Bi;

import Fi.D;
import Fi.q;
import Fi.v;
import dl.G0;
import dl.J;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final D f2037a = new D();

    /* renamed from: b, reason: collision with root package name */
    public v f2038b = v.f5243b;

    /* renamed from: c, reason: collision with root package name */
    public final q f2039c = new q(0);

    /* renamed from: d, reason: collision with root package name */
    public Object f2040d = Di.b.f3568a;

    /* renamed from: e, reason: collision with root package name */
    public G0 f2041e = J.d();

    /* renamed from: f, reason: collision with root package name */
    public final Mi.f f2042f = new Mi.f();

    public final void a(Qi.a aVar) {
        Mi.f fVar = this.f2042f;
        if (aVar != null) {
            fVar.f(h.f2068a, aVar);
            return;
        }
        Mi.a key = h.f2068a;
        fVar.getClass();
        Intrinsics.d(key, "key");
        fVar.d().remove(key);
    }

    public final void b(c builder) {
        Intrinsics.d(builder, "builder");
        this.f2041e = builder.f2041e;
        this.f2038b = builder.f2038b;
        this.f2040d = builder.f2040d;
        Mi.f other = builder.f2042f;
        a((Qi.a) other.e(h.f2068a));
        D d7 = builder.f2037a;
        D d8 = this.f2037a;
        k.Y(d8, d7);
        List list = d8.f5181h;
        Intrinsics.d(list, "<set-?>");
        d8.f5181h = list;
        im.c.i(this.f2039c, builder.f2039c);
        Mi.f fVar = this.f2042f;
        Intrinsics.d(fVar, "<this>");
        Intrinsics.d(other, "other");
        for (Mi.a aVar : CollectionsKt.G0(other.d().keySet())) {
            Intrinsics.b(aVar, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
            fVar.f(aVar, other.c(aVar));
        }
    }
}
