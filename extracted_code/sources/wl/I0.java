package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class I0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final I0 f57153a = new I0();

    /* renamed from: b, reason: collision with root package name */
    public static final C5137J f57154b = AbstractC5155i0.a("kotlin.ULong", V.f57177a);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return new kotlin.p(decoder.n(f57154b).j());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57154b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.i(f57154b).j(((kotlin.p) obj).f50912a);
    }
}
