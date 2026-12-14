package Qk;

import ak.C1171O;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0729j implements Q {

    /* renamed from: a, reason: collision with root package name */
    public int f13040a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.d f13041b;

    public AbstractC0729j(Pk.o storageManager) {
        Intrinsics.d(storageManager, "storageManager");
        this.f13041b = new Pk.d((Pk.l) storageManager, new A.D(16, this), C0727h.f13037c, new C0728i(this, 1));
    }

    public abstract Collection a();

    public abstract AbstractC0744z b();

    public Collection c() {
        return CollectionsKt.emptyList();
    }

    public abstract C1171O d();

    @Override // Qk.Q
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final List k() {
        return ((C0726g) this.f13041b.invoke()).f13036b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Q) && obj.hashCode() == hashCode()) {
            Q q5 = (Q) obj;
            if (q5.getParameters().size() == getParameters().size()) {
                InterfaceC1188g j10 = j();
                InterfaceC1188g j11 = q5.j();
                if (j11 == null || Sk.i.f(j10) || Ck.f.o(j10) || Sk.i.f(j11) || Ck.f.o(j11)) {
                    return false;
                }
                return f(j11);
            }
        }
        return false;
    }

    public abstract boolean f(InterfaceC1188g interfaceC1188g);

    public List g(List supertypes) {
        Intrinsics.d(supertypes, "supertypes");
        return supertypes;
    }

    public void h(AbstractC0744z type) {
        Intrinsics.d(type, "type");
    }

    public final int hashCode() {
        int i10 = this.f13040a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC1188g j10 = j();
        int identityHashCode = (Sk.i.f(j10) || Ck.f.o(j10)) ? System.identityHashCode(this) : Ck.f.g(j10).f59211a.hashCode();
        this.f13040a = identityHashCode;
        return identityHashCode;
    }
}
