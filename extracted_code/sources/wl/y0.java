package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes.dex */
public final class y0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f57262a = new y0();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57263b = new p0("kotlin.String", ul.e.f56456o);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return decoder.B();
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57263b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        String value = (String) obj;
        Intrinsics.d(value, "value");
        encoder.t(value);
    }
}
