package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import sl.InterfaceC4815a;
import vl.InterfaceC5072a;

/* loaded from: classes.dex */
public interface Decoder {
    default Object A(InterfaceC4815a deserializer) {
        Intrinsics.d(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    String B();

    boolean D();

    byte H();

    InterfaceC5072a a(SerialDescriptor serialDescriptor);

    int b(SerialDescriptor serialDescriptor);

    int h();

    long j();

    Decoder n(SerialDescriptor serialDescriptor);

    short p();

    float r();

    double t();

    boolean w();

    char x();
}
