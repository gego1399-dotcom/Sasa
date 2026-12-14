package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5158k implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5158k f57215a = new C5158k();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57216b = new p0("kotlin.Byte", ul.f.f56457k);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Byte.valueOf(decoder.H());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57216b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.f(((Number) obj).byteValue());
    }
}
