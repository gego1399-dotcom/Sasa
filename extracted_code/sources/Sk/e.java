package Sk;

import Jk.o;
import Rh.C;
import ak.AbstractC1196o;
import ak.InterfaceC1170N;
import ak.InterfaceC1188g;
import bk.C1535g;
import h1.AbstractC3533l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public class e implements o {

    /* renamed from: b, reason: collision with root package name */
    public final String f15113b;

    public e(int i10, String... formatParams) {
        String str;
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(formatParams, "formatParams");
        switch (i10) {
            case 1:
                str = "No member resolution should be done on captured type, it used only during constraint system resolution";
                break;
            case 2:
                str = "Scope for integer literal type (%s)";
                break;
            case 3:
                str = "Error scope for erased receiver type";
                break;
            case 4:
                str = "Scope for abbreviation %s";
                break;
            case 5:
                str = "Scope for stub type %s";
                break;
            case 6:
                str = "A scope for common supertype which is not a normal classifier";
                break;
            case 7:
                str = "Scope for error type %s";
                break;
            case 8:
                str = "Scope for unsupported type %s";
                break;
            case 9:
                str = "Error scope for class %s with arguments: %s";
                break;
            case 10:
                str = "Error resolution candidate for call %s";
                break;
            default:
                throw null;
        }
        Object[] copyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f15113b = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // Jk.o
    public Set a() {
        return u.f50854a;
    }

    @Override // Jk.q
    public InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return new a(C5435f.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // Jk.q
    public Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return CollectionsKt.emptyList();
    }

    @Override // Jk.o
    public Set f() {
        return u.f50854a;
    }

    @Override // Jk.o
    public Set g() {
        return u.f50854a;
    }

    @Override // Jk.o
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        a containingDeclaration = i.f15155c;
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        b bVar2 = new b(containingDeclaration, null, C1535g.f23178a, C5435f.g("<Error function>"), 1, InterfaceC1170N.f20014i0);
        bVar2.i3(null, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), i.c(h.RETURN_TYPE_FOR_FUNCTION, new String[0]), 3, AbstractC1196o.f20042e);
        return kotlin.collections.o.i(bVar2);
    }

    @Override // Jk.o
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return i.f15158f;
    }

    public String toString() {
        return C.s(new StringBuilder("ErrorScope{"), this.f15113b, '}');
    }
}
