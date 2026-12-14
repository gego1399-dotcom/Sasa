package V9;

import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final L8.a f16919a;

    public f(c imageMapper) {
        Intrinsics.d(imageMapper, "imageMapper");
        this.f16919a = imageMapper;
    }

    @Override // L8.a
    public final Object a(Object obj) {
        Z9.f from = (Z9.f) obj;
        Intrinsics.d(from, "from");
        from.f19205a.getClass();
        InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(null);
        Z9.c cVar = from.f19213i;
        L8.a aVar = this.f16919a;
        return new Y9.b(j10, (Function2) aVar.a(cVar), (Function2) aVar.a(from.f19214j), 17);
    }
}
