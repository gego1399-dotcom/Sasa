package l4;

import A.B;
import Rh.C;
import a.AbstractC1046a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

/* renamed from: l4.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4139h {

    /* renamed from: a, reason: collision with root package name */
    public final String f51268a;

    /* renamed from: b, reason: collision with root package name */
    public final String f51269b;

    /* renamed from: c, reason: collision with root package name */
    public final String f51270c;

    /* renamed from: d, reason: collision with root package name */
    public final List f51271d;

    /* renamed from: e, reason: collision with root package name */
    public final List f51272e;

    public C4139h(String referenceTable, String onDelete, List list, String onUpdate, List list2) {
        Intrinsics.d(referenceTable, "referenceTable");
        Intrinsics.d(onDelete, "onDelete");
        Intrinsics.d(onUpdate, "onUpdate");
        this.f51268a = referenceTable;
        this.f51269b = onDelete;
        this.f51270c = onUpdate;
        this.f51271d = list;
        this.f51272e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4139h)) {
            return false;
        }
        C4139h c4139h = (C4139h) obj;
        if (Intrinsics.areEqual(this.f51268a, c4139h.f51268a) && Intrinsics.areEqual(this.f51269b, c4139h.f51269b) && Intrinsics.areEqual(this.f51270c, c4139h.f51270c) && Intrinsics.areEqual(this.f51271d, c4139h.f51271d)) {
            return Intrinsics.areEqual(this.f51272e, c4139h.f51272e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f51272e.hashCode() + B.g(C.e(C.e(this.f51268a.hashCode() * 31, 31, this.f51269b), 31, this.f51270c), 31, this.f51271d);
    }

    public final String toString() {
        return l.X0(l.Z0("\n            |ForeignKey {\n            |   referenceTable = '" + this.f51268a + "',\n            |   onDelete = '" + this.f51269b + "',\n            |   onUpdate = '" + this.f51270c + "',\n            |   columnNames = {" + AbstractC1046a.K(CollectionsKt.v0(this.f51271d)) + "\n            |   referenceColumnNames = {" + AbstractC1046a.J(CollectionsKt.v0(this.f51272e)) + "\n            |}\n        "));
    }
}
