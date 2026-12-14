package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class x0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f57258a = new x0();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57259b = new p0("kotlin.Short", ul.f.n);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Short.valueOf(decoder.p());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57259b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.n(((Number) obj).shortValue());
    }
}
