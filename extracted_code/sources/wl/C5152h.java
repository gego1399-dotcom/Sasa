package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5152h implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5152h f57205a = new C5152h();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57206b = new p0("kotlin.Boolean", ul.e.f56454k);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Boolean.valueOf(decoder.w());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57206b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.o(((Boolean) obj).booleanValue());
    }
}
