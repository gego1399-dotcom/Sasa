package wl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.H, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5135H extends AbstractC5139a0 {

    /* renamed from: c, reason: collision with root package name */
    public final C5134G f57149c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5135H(KSerializer kSerializer, KSerializer vSerializer) {
        super(kSerializer, vSerializer);
        Intrinsics.d(kSerializer, "kSerializer");
        Intrinsics.d(vSerializer, "vSerializer");
        SerialDescriptor keyDesc = kSerializer.getDescriptor();
        SerialDescriptor valueDesc = vSerializer.getDescriptor();
        Intrinsics.d(keyDesc, "keyDesc");
        Intrinsics.d(valueDesc, "valueDesc");
        this.f57149c = new C5134G("kotlin.collections.HashMap", keyDesc, valueDesc);
    }

    @Override // wl.AbstractC5138a
    public final Object a() {
        return new HashMap();
    }

    @Override // wl.AbstractC5138a
    public final int b(Object obj) {
        HashMap hashMap = (HashMap) obj;
        Intrinsics.d(hashMap, "<this>");
        return hashMap.size() * 2;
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
        return new HashMap((Map) null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57149c;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        HashMap hashMap = (HashMap) obj;
        Intrinsics.d(hashMap, "<this>");
        return hashMap;
    }
}
