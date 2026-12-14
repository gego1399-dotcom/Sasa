package Fi;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import q1.AbstractC4630b;
import wl.p0;

/* loaded from: classes4.dex */
public final class P implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final P f5209a = new P();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f5210b = AbstractC4630b.b("io.ktor.http.Url");

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return kotlin.jvm.internal.k.h(decoder.B());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f5210b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        M value = (M) obj;
        Intrinsics.d(value, "value");
        encoder.t(value.f5198e);
    }
}
