package Qi;

import Rj.InterfaceC0848d;
import Rj.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0848d f12948a;

    /* renamed from: b, reason: collision with root package name */
    public final y f12949b;

    public a(InterfaceC0848d type, y yVar) {
        Intrinsics.d(type, "type");
        this.f12948a = type;
        this.f12949b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        y yVar = this.f12949b;
        if (yVar == null) {
            a aVar = (a) obj;
            if (aVar.f12949b == null) {
                return Intrinsics.areEqual(this.f12948a, aVar.f12948a);
            }
        }
        return Intrinsics.areEqual(yVar, ((a) obj).f12949b);
    }

    public final int hashCode() {
        y yVar = this.f12949b;
        return yVar != null ? yVar.hashCode() : this.f12948a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TypeInfo(");
        Object obj = this.f12949b;
        if (obj == null) {
            obj = this.f12948a;
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }
}
