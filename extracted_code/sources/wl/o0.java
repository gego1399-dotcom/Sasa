package wl;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public abstract class o0 extends AbstractC5170t {

    /* renamed from: b, reason: collision with root package name */
    public final C5165n0 f57235b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(KSerializer primitiveSerializer) {
        super(primitiveSerializer);
        Intrinsics.d(primitiveSerializer, "primitiveSerializer");
        this.f57235b = new C5165n0(primitiveSerializer.getDescriptor());
    }

    @Override // wl.AbstractC5138a
    public final Object a() {
        return (AbstractC5163m0) g(j());
    }

    @Override // wl.AbstractC5138a
    public final int b(Object obj) {
        AbstractC5163m0 abstractC5163m0 = (AbstractC5163m0) obj;
        Intrinsics.d(abstractC5163m0, "<this>");
        return abstractC5163m0.d();
    }

    @Override // wl.AbstractC5138a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // wl.AbstractC5138a, sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57235b;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        AbstractC5163m0 abstractC5163m0 = (AbstractC5163m0) obj;
        Intrinsics.d(abstractC5163m0, "<this>");
        return abstractC5163m0.a();
    }

    @Override // wl.AbstractC5170t
    public final void i(int i10, Object obj, Object obj2) {
        Intrinsics.d((AbstractC5163m0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(InterfaceC5073b interfaceC5073b, Object obj, int i10);

    @Override // wl.AbstractC5170t, sl.i
    public final void serialize(Encoder encoder, Object obj) {
        int d7 = d(obj);
        C5165n0 c5165n0 = this.f57235b;
        InterfaceC5073b s6 = encoder.s(c5165n0);
        k(s6, obj, d7);
        s6.c(c5165n0);
    }
}
