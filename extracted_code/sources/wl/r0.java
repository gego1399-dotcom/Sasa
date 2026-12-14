package wl;

import Rj.InterfaceC0848d;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes4.dex */
public final class r0 extends AbstractC5170t {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0848d f57244b;

    /* renamed from: c, reason: collision with root package name */
    public final C5142c f57245c;

    public r0(InterfaceC0848d interfaceC0848d, KSerializer kSerializer) {
        super(kSerializer);
        this.f57244b = interfaceC0848d;
        SerialDescriptor elementDesc = kSerializer.getDescriptor();
        Intrinsics.d(elementDesc, "elementDesc");
        this.f57245c = new C5142c(elementDesc, 0);
    }

    @Override // wl.AbstractC5138a
    public final Object a() {
        return new ArrayList();
    }

    @Override // wl.AbstractC5138a
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        Intrinsics.d(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // wl.AbstractC5138a
    public final Iterator c(Object obj) {
        Object[] objArr = (Object[]) obj;
        Intrinsics.d(objArr, "<this>");
        return kotlin.jvm.internal.A.g(objArr);
    }

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        Object[] objArr = (Object[]) obj;
        Intrinsics.d(objArr, "<this>");
        return objArr.length;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        Intrinsics.d(null, "<this>");
        ArraysKt.o(null);
        throw null;
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57245c;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        Intrinsics.d(arrayList, "<this>");
        InterfaceC0848d eClass = this.f57244b;
        Intrinsics.d(eClass, "eClass");
        Object newInstance = Array.newInstance((Class<?>) A2.k.A(eClass), arrayList.size());
        Intrinsics.b(newInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) newInstance);
        Intrinsics.c(array, "toArray(...)");
        return array;
    }

    @Override // wl.AbstractC5170t
    public final void i(int i10, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        Intrinsics.d(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
