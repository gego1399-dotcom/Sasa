package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5174x implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5174x f57256a = new C5174x();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57257b = new p0("kotlin.Double", ul.e.f56455l);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Double.valueOf(decoder.t());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57257b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.e(((Number) obj).doubleValue());
    }
}
