package xl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import mi.AbstractC4307q;
import q1.AbstractC4630b;
import r3.AbstractC4694c;
import wl.I0;
import wl.p0;

/* loaded from: classes4.dex */
public final class u implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final u f57819a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57820b = AbstractC4630b.b("kotlinx.serialization.json.JsonLiteral");

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        n g8 = q7.b.b(decoder).g();
        if (g8 instanceof t) {
            return (t) g8;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw AbstractC4694c.d(-1, g8.toString(), AbstractC4307q.g(kotlin.jvm.internal.w.f50902a, g8.getClass(), sb2));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57820b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        t value = (t) obj;
        Intrinsics.d(value, "value");
        String str = value.f57818b;
        q7.b.a(encoder);
        if (value.f57817a) {
            encoder.t(str);
            return;
        }
        Long p1 = kotlin.text.p.p1(str);
        if (p1 != null) {
            encoder.j(p1.longValue());
            return;
        }
        kotlin.p X10 = Mj.a.X(str);
        if (X10 != null) {
            encoder.i(I0.f57154b).j(X10.f50912a);
            return;
        }
        Double n12 = kotlin.text.p.n1(str);
        if (n12 != null) {
            encoder.e(n12.doubleValue());
            return;
        }
        Boolean f22 = StringsKt.f2(str);
        if (f22 != null) {
            encoder.o(f22.booleanValue());
        } else {
            encoder.t(str);
        }
    }
}
