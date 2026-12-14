package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.e0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5147e0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5147e0 f57197a = new C5147e0();

    /* renamed from: b, reason: collision with root package name */
    public static final C5145d0 f57198b = C5145d0.f57195a;

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        throw new sl.h("'kotlin.Nothing' does not have instances");
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57198b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        Void value = (Void) obj;
        Intrinsics.d(value, "value");
        throw new sl.h("'kotlin.Nothing' cannot be serialized");
    }
}
