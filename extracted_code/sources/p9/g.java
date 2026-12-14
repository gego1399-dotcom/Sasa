package P9;

import A.B;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import v9.p;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Hj.c f12405a;

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f12406b;

    static {
        Hj.c.f6669f.getClass();
        Hj.c cVar = Hj.c.f6671h;
        Hj.b bVar = Hj.b.f6666b;
        if (cVar.f6675d != bVar) {
            cVar = new Hj.c(cVar.f6672a, cVar.f6673b, cVar.f6674c, bVar);
        }
        f12405a = cVar;
        f12406b = LazyKt.lazy(new N5.a(12));
    }

    public static String a(String str, String str2, String countryCode) {
        Intrinsics.d(countryCode, "countryCode");
        p pVar = new p(System.currentTimeMillis() / 1000, str, str2, "+".concat(countryCode));
        C5235c c5235c = AbstractC5236d.f57785d;
        c5235c.getClass();
        byte[] bytes = c5235c.b(pVar, p.f56757e.serializer()).getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        return B.n((String) f12406b.getValue(), ".", Hj.c.b(f12405a, bytes), ".");
    }
}
