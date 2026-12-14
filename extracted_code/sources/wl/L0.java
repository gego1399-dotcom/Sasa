package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class L0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final L0 f57162a = new L0();

    /* renamed from: b, reason: collision with root package name */
    public static final C5137J f57163b = AbstractC5155i0.a("kotlin.UShort", x0.f57258a);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return new kotlin.s(decoder.n(f57163b).p());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57163b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.i(f57163b).n(((kotlin.s) obj).f50915a);
    }
}
