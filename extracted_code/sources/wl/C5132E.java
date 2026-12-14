package wl;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5132E implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5132E f57142a = new C5132E();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57143b = new p0("kotlin.Float", ul.f.m);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return Float.valueOf(decoder.r());
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57143b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.p(((Number) obj).floatValue());
    }
}
