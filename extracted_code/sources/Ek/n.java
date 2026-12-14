package Ek;

import Qk.C;
import Qk.M;
import Qk.Q;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4303a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f4304b;

    public n(LinkedHashSet linkedHashSet) {
        M.f12994b.getClass();
        M attributes = M.f12995c;
        int i10 = C.f12976a;
        Intrinsics.d(attributes, "attributes");
        C.d(Sk.i.b(2, new String[]{"unknown integer literal type"}, true), attributes, this, CollectionsKt.emptyList(), false);
        this.f4304b = LazyKt.lazy(new l(0));
        this.f4303a = linkedHashSet;
    }

    @Override // Qk.Q
    public final List getParameters() {
        return CollectionsKt.emptyList();
    }

    @Override // Qk.Q
    public final Xj.h i() {
        throw null;
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        return null;
    }

    @Override // Qk.Q
    public final Collection k() {
        return (List) this.f4304b.getValue();
    }

    @Override // Qk.Q
    public final boolean l() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + CollectionsKt.T(this.f4303a, ",", null, null, m.f4302c, 30) + ']');
        return sb2.toString();
    }
}
