package Aj;

import Rh.C;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* loaded from: classes.dex */
public final class e implements k, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final k f837a;

    /* renamed from: b, reason: collision with root package name */
    public final i f838b;

    public e(i element, k left) {
        Intrinsics.d(left, "left");
        Intrinsics.d(element, "element");
        this.f837a = left;
        this.f838b = element;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int a2 = a();
        k[] kVarArr = new k[a2];
        u uVar = new u();
        fold(Unit.INSTANCE, new b(0, kVarArr, uVar));
        if (uVar.f50900a == a2) {
            return new d(kVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a() {
        int i10 = 2;
        e eVar = this;
        while (true) {
            k kVar = eVar.f837a;
            eVar = kVar instanceof e ? (e) kVar : null;
            if (eVar == null) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        boolean z5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.a() == a()) {
                e eVar2 = this;
                while (true) {
                    i iVar = eVar2.f838b;
                    if (!Intrinsics.areEqual(eVar.get(iVar.getKey()), iVar)) {
                        z5 = false;
                        break;
                    }
                    k kVar = eVar2.f837a;
                    if (!(kVar instanceof e)) {
                        Intrinsics.b(kVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        i iVar2 = (i) kVar;
                        z5 = Intrinsics.areEqual(eVar.get(iVar2.getKey()), iVar2);
                        break;
                    }
                    eVar2 = (e) kVar;
                }
                if (z5) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(this.f837a.fold(obj, function2), this.f838b);
    }

    @Override // Aj.k
    public final i get(j key) {
        Intrinsics.d(key, "key");
        e eVar = this;
        while (true) {
            i iVar = eVar.f838b.get(key);
            if (iVar != null) {
                return iVar;
            }
            k kVar = eVar.f837a;
            if (!(kVar instanceof e)) {
                return kVar.get(key);
            }
            eVar = (e) kVar;
        }
    }

    public final int hashCode() {
        return this.f838b.hashCode() + this.f837a.hashCode();
    }

    @Override // Aj.k
    public final k minusKey(j key) {
        Intrinsics.d(key, "key");
        i iVar = this.f838b;
        i iVar2 = iVar.get(key);
        k kVar = this.f837a;
        if (iVar2 != null) {
            return kVar;
        }
        k minusKey = kVar.minusKey(key);
        return minusKey == kVar ? this : minusKey == l.f841a ? iVar : new e(iVar, minusKey);
    }

    @Override // Aj.k
    public final k plus(k context) {
        Intrinsics.d(context, "context");
        return context == l.f841a ? this : (k) context.fold(this, new h(0));
    }

    public final String toString() {
        return C.s(new StringBuilder("["), (String) fold("", new c(0, (byte) 0)), ']');
    }
}
