package xl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5073b;
import wl.C5144d;
import wl.C5146e;

/* renamed from: xl.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5240h implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5240h f57793a = new C5240h();

    /* renamed from: b, reason: collision with root package name */
    public static final C5239g f57794b = C5239g.f57790b;

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        q7.b.b(decoder);
        return new C5238f((List) new C5146e(p.f57814a).deserialize(decoder));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57794b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        C5238f value = (C5238f) obj;
        Intrinsics.d(value, "value");
        q7.b.a(encoder);
        p pVar = p.f57814a;
        SerialDescriptor elementDesc = pVar.getDescriptor();
        Intrinsics.d(elementDesc, "elementDesc");
        C5144d c5144d = new C5144d(elementDesc);
        int size = value.size();
        InterfaceC5073b s6 = encoder.s(c5144d);
        Iterator<n> it = value.iterator();
        for (int i10 = 0; i10 < size; i10++) {
            ((za.f) s6).K(c5144d, i10, pVar, it.next());
        }
        s6.c(c5144d);
    }
}
