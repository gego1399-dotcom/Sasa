package xl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import q1.AbstractC4630b;
import ug.n0;

/* loaded from: classes4.dex */
public final class p implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final p f57814a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final ul.h f57815b = AbstractC4630b.f("kotlinx.serialization.json.JsonElement", ul.c.f56453l, new SerialDescriptor[0], new n0(21));

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return q7.b.b(decoder).g();
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57815b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        n value = (n) obj;
        Intrinsics.d(value, "value");
        q7.b.a(encoder);
        if (value instanceof AbstractC5231E) {
            encoder.l(value, C5232F.f57777a);
        } else if (value instanceof C5227A) {
            encoder.l(value, C5229C.f57775a);
        } else {
            if (!(value instanceof C5238f)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.l(value, C5240h.f57793a);
        }
    }
}
