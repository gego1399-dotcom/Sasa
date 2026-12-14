package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes.dex */
public final class V implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final V f57177a = new V();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57178b = new p0("kotlin.Long", ul.e.n);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Long.valueOf(decoder.j());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57178b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.j(((Number) obj).longValue());
    }
}
