package wl;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5146e extends AbstractC5171u {

    /* renamed from: b, reason: collision with root package name */
    public final C5144d f57196b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5146e(KSerializer element) {
        super(element);
        Intrinsics.d(element, "element");
        SerialDescriptor elementDesc = element.getDescriptor();
        Intrinsics.d(elementDesc, "elementDesc");
        this.f57196b = new C5144d(elementDesc);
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
    public final Object g(Object obj) {
        Intrinsics.d(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57196b;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        Intrinsics.d(arrayList, "<this>");
        return arrayList;
    }

    @Override // wl.AbstractC5170t
    public final void i(int i10, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        Intrinsics.d(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
