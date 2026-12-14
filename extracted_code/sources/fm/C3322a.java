package fm;

import Rj.InterfaceC0848d;
import d1.y;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fm.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3322a {

    /* renamed from: a, reason: collision with root package name */
    public final mm.a f44850a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0848d f44851b;

    /* renamed from: c, reason: collision with root package name */
    public final mm.a f44852c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f44853d;

    /* renamed from: e, reason: collision with root package name */
    public final c f44854e;

    /* renamed from: f, reason: collision with root package name */
    public final List f44855f;

    public C3322a(mm.a scopeQualifier, InterfaceC0848d primaryType, mm.a aVar, Function2 function2, c cVar, List secondaryTypes) {
        Intrinsics.d(scopeQualifier, "scopeQualifier");
        Intrinsics.d(primaryType, "primaryType");
        Intrinsics.d(secondaryTypes, "secondaryTypes");
        this.f44850a = scopeQualifier;
        this.f44851b = primaryType;
        this.f44852c = aVar;
        this.f44853d = function2;
        this.f44854e = cVar;
        this.f44855f = secondaryTypes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
        C3322a c3322a = (C3322a) obj;
        return Intrinsics.areEqual(this.f44851b, c3322a.f44851b) && Intrinsics.areEqual(this.f44852c, c3322a.f44852c) && Intrinsics.areEqual(this.f44850a, c3322a.f44850a);
    }

    public final int hashCode() {
        mm.a aVar = this.f44852c;
        return this.f44850a.f52112a.hashCode() + ((this.f44851b.hashCode() + ((aVar != null ? aVar.f52112a.hashCode() : 0) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(this.f44854e);
        sb2.append(": '");
        sb2.append(qm.a.a(this.f44851b));
        sb2.append('\'');
        mm.a aVar = this.f44852c;
        if (aVar != null) {
            sb2.append(",qualifier:");
            sb2.append(aVar);
        }
        mm.a aVar2 = nm.a.f53311e;
        mm.a aVar3 = this.f44850a;
        if (!Intrinsics.areEqual(aVar3, aVar2)) {
            sb2.append(",scope:");
            sb2.append(aVar3);
        }
        List list = this.f44855f;
        if (!list.isEmpty()) {
            sb2.append(",binds:");
            CollectionsKt.S(list, sb2, ",", null, null, new y(14), 60);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
