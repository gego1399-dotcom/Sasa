package wl;

import Rj.InterfaceC0848d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import nc.C4417u;
import sl.InterfaceC4815a;
import vl.InterfaceC5072a;

/* renamed from: wl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5140b implements KSerializer {
    public InterfaceC4815a a(InterfaceC5072a interfaceC5072a, String str) {
        C4417u d7 = interfaceC5072a.d();
        InterfaceC0848d baseClass = c();
        d7.getClass();
        Intrinsics.d(baseClass, "baseClass");
        kotlin.jvm.internal.A.f(1, null);
        return null;
    }

    public sl.i b(Encoder encoder, Object value) {
        Intrinsics.d(value, "value");
        C4417u d7 = encoder.d();
        InterfaceC0848d baseClass = c();
        d7.getClass();
        Intrinsics.d(baseClass, "baseClass");
        if (!baseClass.t(value)) {
            return null;
        }
        kotlin.jvm.internal.A.f(1, null);
        return null;
    }

    public abstract InterfaceC0848d c();

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5072a a2 = decoder.a(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object obj = null;
        while (true) {
            int l10 = a2.l(getDescriptor());
            if (l10 == -1) {
                if (obj != null) {
                    a2.c(descriptor);
                    return obj;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.f50892a)).toString());
            }
            if (l10 == 0) {
                objectRef.f50892a = a2.k(getDescriptor(), l10);
            } else {
                if (l10 != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) objectRef.f50892a;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(l10);
                    throw new sl.h(sb2.toString());
                }
                Object obj2 = objectRef.f50892a;
                if (obj2 == null) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                objectRef.f50892a = obj2;
                obj = a2.G(getDescriptor(), l10, r0.j.c(this, a2, (String) obj2), null);
            }
        }
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object value) {
        Intrinsics.d(value, "value");
        sl.i d7 = r0.j.d(this, encoder, value);
        SerialDescriptor descriptor = getDescriptor();
        za.f fVar = (za.f) encoder.a(descriptor);
        fVar.L(getDescriptor(), 0, d7.getDescriptor().h());
        fVar.K(getDescriptor(), 1, d7, value);
        fVar.c(descriptor);
    }
}
