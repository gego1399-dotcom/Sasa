package sl;

import Rj.InterfaceC0848d;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.AbstractC5140b;

/* renamed from: sl.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4818d extends AbstractC5140b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0848d f54951a;

    /* renamed from: b, reason: collision with root package name */
    public final List f54952b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f54953c;

    public C4818d(InterfaceC0848d baseClass) {
        Intrinsics.d(baseClass, "baseClass");
        this.f54951a = baseClass;
        this.f54952b = CollectionsKt.emptyList();
        this.f54953c = LazyKt.a(kotlin.j.f50883a, new com.deliveryhero.perseus.e(29, this));
    }

    @Override // wl.AbstractC5140b
    public final InterfaceC0848d c() {
        return this.f54951a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f54953c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f54951a + ')';
    }
}
