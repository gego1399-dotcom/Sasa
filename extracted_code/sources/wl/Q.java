package wl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes.dex */
public final class Q extends AbstractC5139a0 {

    /* renamed from: c, reason: collision with root package name */
    public final P f57172c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(KSerializer kSerializer, KSerializer vSerializer) {
        super(kSerializer, vSerializer);
        Intrinsics.d(kSerializer, "kSerializer");
        Intrinsics.d(vSerializer, "vSerializer");
        SerialDescriptor keyDesc = kSerializer.getDescriptor();
        SerialDescriptor valueDesc = vSerializer.getDescriptor();
        Intrinsics.d(keyDesc, "keyDesc");
        Intrinsics.d(valueDesc, "valueDesc");
        this.f57172c = new P("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
    }

    @Override // wl.AbstractC5138a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // wl.AbstractC5138a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        Intrinsics.d(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // wl.AbstractC5138a
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        Intrinsics.d(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        Map map = (Map) obj;
        Intrinsics.d(map, "<this>");
        return map.size();
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        Intrinsics.d(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57172c;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        Intrinsics.d(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
