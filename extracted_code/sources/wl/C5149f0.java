package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.f0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5149f0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public final KSerializer f57201a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f57202b;

    public C5149f0(KSerializer serializer) {
        Intrinsics.d(serializer, "serializer");
        this.f57201a = serializer;
        this.f57202b = new s0(serializer.getDescriptor());
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        if (decoder.D()) {
            return decoder.A(this.f57201a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5149f0.class == obj.getClass() && Intrinsics.areEqual(this.f57201a, ((C5149f0) obj).f57201a);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57202b;
    }

    public final int hashCode() {
        return this.f57201a.hashCode();
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        if (obj != null) {
            encoder.l(obj, this.f57201a);
        } else {
            encoder.m();
        }
    }
}
