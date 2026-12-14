package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5168q implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5168q f57239a = new C5168q();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57240b = new p0("kotlin.Char", ul.f.f56458l);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Character.valueOf(decoder.x());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57240b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.q(((Character) obj).charValue());
    }
}
