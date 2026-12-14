package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes.dex */
public final class N implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final N f57167a = new N();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57168b = new p0("kotlin.Int", ul.e.m);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Integer.valueOf(decoder.h());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57168b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.r(((Number) obj).intValue());
    }
}
