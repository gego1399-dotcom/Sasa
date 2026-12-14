package l4;

import a.AbstractC1046a;
import java.util.AbstractSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

/* renamed from: l4.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4141j {

    /* renamed from: a, reason: collision with root package name */
    public final String f51277a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51278b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f51279c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f51280d;

    public C4141j(String str, Map map, AbstractSet foreignKeys, AbstractSet abstractSet) {
        Intrinsics.d(foreignKeys, "foreignKeys");
        this.f51277a = str;
        this.f51278b = map;
        this.f51279c = foreignKeys;
        this.f51280d = abstractSet;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4141j)) {
            return false;
        }
        C4141j c4141j = (C4141j) obj;
        if (!Intrinsics.areEqual(this.f51277a, c4141j.f51277a) || !Intrinsics.areEqual(this.f51278b, c4141j.f51278b) || !Intrinsics.areEqual(this.f51279c, c4141j.f51279c)) {
            return false;
        }
        Set set2 = this.f51280d;
        if (set2 == null || (set = c4141j.f51280d) == null) {
            return true;
        }
        return Intrinsics.areEqual(set2, set);
    }

    public final int hashCode() {
        return this.f51279c.hashCode() + ((this.f51278b.hashCode() + (this.f51277a.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public final String toString() {
        List emptyList;
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(this.f51277a);
        sb2.append("',\n            |    columns = {");
        sb2.append(AbstractC1046a.x(CollectionsKt.w0(this.f51278b.values(), new C1.g(18))));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(AbstractC1046a.x(this.f51279c));
        sb2.append("\n            |    indices = {");
        Set set = this.f51280d;
        if (set == null || (emptyList = CollectionsKt.w0(set, new C1.g(19))) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        sb2.append(AbstractC1046a.x(emptyList));
        sb2.append("\n            |}\n        ");
        return l.Z0(sb2.toString());
    }
}
