package Ke;

import Vl.C1018i;
import b2.C1439b;
import b2.d0;
import java.io.FileInputStream;
import kotlin.Unit;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class j implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j f9160a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final i f9161b = new i(null, null, null, null, null);

    @Override // b2.d0
    public final /* bridge */ /* synthetic */ Object a() {
        return f9161b;
    }

    @Override // b2.d0
    public final Object b(FileInputStream fileInputStream) {
        try {
            C5235c c5235c = AbstractC5236d.f57785d;
            String b12 = kotlin.text.p.b1(A2.k.R(fileInputStream));
            c5235c.getClass();
            return (i) c5235c.a(b12, i.Companion.serializer());
        } catch (Exception e10) {
            throw new C1439b("Cannot parse session configs", e10);
        }
    }

    @Override // b2.d0
    public final Unit c(Object obj, C1018i c1018i) {
        c1018i.write(kotlin.text.p.c1(AbstractC5236d.f57785d.b((i) obj, i.Companion.serializer())));
        return Unit.INSTANCE;
    }
}
