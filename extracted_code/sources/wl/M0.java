package wl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class M0 implements KSerializer {

    /* renamed from: b, reason: collision with root package name */
    public static final M0 f57165b = new M0();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5129B f57166a = new C5129B(Unit.INSTANCE, "kotlin.Unit");

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        this.f57166a.deserialize(decoder);
        return Unit.INSTANCE;
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57166a.getDescriptor();
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        Unit value = (Unit) obj;
        Intrinsics.d(value, "value");
        this.f57166a.serialize(encoder, value);
    }
}
