package xl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import q1.AbstractC4630b;

/* loaded from: classes4.dex */
public final class y implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final y f57822a = new y();

    /* renamed from: b, reason: collision with root package name */
    public static final ul.h f57823b = AbstractC4630b.g("kotlinx.serialization.json.JsonNull", ul.j.f56472k, new SerialDescriptor[0]);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        q7.b.b(decoder);
        if (decoder.D()) {
            throw new yl.m("Expected 'null' literal");
        }
        return x.INSTANCE;
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57823b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        x value = (x) obj;
        Intrinsics.d(value, "value");
        q7.b.a(encoder);
        encoder.m();
    }
}
