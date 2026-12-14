package xl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import mi.AbstractC4307q;
import q1.AbstractC4630b;
import r3.AbstractC4694c;

/* renamed from: xl.F, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5232F implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5232F f57777a = new C5232F();

    /* renamed from: b, reason: collision with root package name */
    public static final ul.h f57778b = AbstractC4630b.g("kotlinx.serialization.json.JsonPrimitive", ul.e.f56456o, new SerialDescriptor[0]);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        n g8 = q7.b.b(decoder).g();
        if (g8 instanceof AbstractC5231E) {
            return (AbstractC5231E) g8;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw AbstractC4694c.d(-1, g8.toString(), AbstractC4307q.g(kotlin.jvm.internal.w.f50902a, g8.getClass(), sb2));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57778b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5231E value = (AbstractC5231E) obj;
        Intrinsics.d(value, "value");
        q7.b.a(encoder);
        if (value instanceof x) {
            encoder.l(x.INSTANCE, y.f57822a);
        } else {
            encoder.l((t) value, u.f57819a);
        }
    }
}
