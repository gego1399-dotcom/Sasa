package sl;

import Rj.InterfaceC0848d;
import j6.C3927b;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import wl.AbstractC5140b;

/* loaded from: classes4.dex */
public final class f extends AbstractC5140b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0848d f54956a;

    /* renamed from: b, reason: collision with root package name */
    public final List f54957b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f54958c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f54959d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f54960e;

    public f(String str, InterfaceC0848d baseClass, InterfaceC0848d[] interfaceC0848dArr, KSerializer[] kSerializerArr, Annotation[] annotationArr) {
        Intrinsics.d(baseClass, "baseClass");
        this.f54956a = baseClass;
        this.f54957b = CollectionsKt.emptyList();
        this.f54958c = LazyKt.a(kotlin.j.f50883a, new C3927b(12, str, this));
        if (interfaceC0848dArr.length != kSerializerArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.v() + " should be marked @Serializable");
        }
        Map x10 = y.x(ArraysKt.p0(interfaceC0848dArr, kSerializerArr));
        this.f54959d = x10;
        Set<Map.Entry> entrySet = x10.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : entrySet) {
            String h6 = ((KSerializer) entry.getValue()).getDescriptor().h();
            Object obj = linkedHashMap.get(h6);
            if (obj == null) {
                linkedHashMap.containsKey(h6);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f54956a + "' have the same serial name '" + h6 + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(h6, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z.l(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (KSerializer) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f54960e = linkedHashMap2;
        this.f54957b = ArraysKt.o(annotationArr);
    }

    @Override // wl.AbstractC5140b
    public final InterfaceC4815a a(InterfaceC5072a interfaceC5072a, String str) {
        KSerializer kSerializer = (KSerializer) this.f54960e.get(str);
        if (kSerializer != null) {
            return kSerializer;
        }
        super.a(interfaceC5072a, str);
        return null;
    }

    @Override // wl.AbstractC5140b
    public final i b(Encoder encoder, Object value) {
        KSerializer kSerializer;
        Intrinsics.d(value, "value");
        KSerializer kSerializer2 = (KSerializer) this.f54959d.get(w.f50902a.b(value.getClass()));
        if (kSerializer2 != null) {
            kSerializer = kSerializer2;
        } else {
            super.b(encoder, value);
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        return null;
    }

    @Override // wl.AbstractC5140b
    public final InterfaceC0848d c() {
        return this.f54956a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f54958c.getValue();
    }
}
