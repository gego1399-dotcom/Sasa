package He;

import Vl.C1018i;
import b2.C1439b;
import java.io.FileInputStream;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class K implements b2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final W f6341a;

    public K(W sessionGenerator) {
        Intrinsics.d(sessionGenerator, "sessionGenerator");
        this.f6341a = sessionGenerator;
    }

    @Override // b2.d0
    public final Object a() {
        return new J(this.f6341a.a(null), null, null);
    }

    @Override // b2.d0
    public final Object b(FileInputStream fileInputStream) {
        try {
            C5235c c5235c = AbstractC5236d.f57785d;
            String b12 = kotlin.text.p.b1(A2.k.R(fileInputStream));
            c5235c.getClass();
            return (J) c5235c.a(b12, J.Companion.serializer());
        } catch (Exception e10) {
            throw new C1439b("Cannot parse session data", e10);
        }
    }

    @Override // b2.d0
    public final Unit c(Object obj, C1018i c1018i) {
        c1018i.write(kotlin.text.p.c1(AbstractC5236d.f57785d.b((J) obj, J.Companion.serializer())));
        return Unit.INSTANCE;
    }
}
