package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import nc.C4417u;
import sl.i;
import vl.InterfaceC5073b;

/* loaded from: classes.dex */
public interface Encoder {
    InterfaceC5073b a(SerialDescriptor serialDescriptor);

    C4417u d();

    void e(double d7);

    void f(byte b7);

    void h(SerialDescriptor serialDescriptor, int i10);

    Encoder i(SerialDescriptor serialDescriptor);

    void j(long j10);

    default void l(Object obj, i serializer) {
        Intrinsics.d(serializer, "serializer");
        serializer.serialize(this, obj);
    }

    void m();

    void n(short s6);

    void o(boolean z5);

    void p(float f6);

    void q(char c2);

    void r(int i10);

    default InterfaceC5073b s(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return a(descriptor);
    }

    void t(String str);
}
