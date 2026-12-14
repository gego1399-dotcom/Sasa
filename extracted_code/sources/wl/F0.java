package wl;

import kotlin.UInt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class F0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final F0 f57145a = new F0();

    /* renamed from: b, reason: collision with root package name */
    public static final C5137J f57146b = AbstractC5155i0.a("kotlin.UInt", N.f57167a);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return new UInt(UInt.m78constructorimpl(decoder.n(f57146b).h()));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57146b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        encoder.i(f57146b).r(((UInt) obj).f50805a);
    }
}
