package wl;

import kotlin.UByte;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class C0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C0 f57137a = new C0();

    /* renamed from: b, reason: collision with root package name */
    public static final C5137J f57138b = AbstractC5155i0.a("kotlin.UByte", C5158k.f57215a);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return UByte.m76boximpl(UByte.m77constructorimpl(decoder.n(f57138b).H()));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57138b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.i(f57138b).f(((UByte) obj).f50804a);
    }
}
