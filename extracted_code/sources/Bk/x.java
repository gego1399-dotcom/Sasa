package Bk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x implements Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public Object f2140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f2141b;

    public x(Object obj, z zVar) {
        this.f2141b = zVar;
        this.f2140a = obj;
    }

    public final void a(Object obj, Rj.x property, Object obj2) {
        Intrinsics.d(property, "property");
        if (this.f2141b.f2166a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        this.f2140a = obj2;
    }

    @Override // Nj.a
    public final Object getValue(Object obj, Rj.x property) {
        Intrinsics.d(property, "property");
        return this.f2140a;
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f2140a + ')';
    }
}
