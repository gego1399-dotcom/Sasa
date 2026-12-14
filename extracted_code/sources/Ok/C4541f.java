package ok;

import Bk.p;
import Bk.t;
import Ol.l;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.M;
import Qk.U;
import Qk.e0;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ok.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4541f extends AbstractC0738t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4541f(F lowerBound, F upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        Rk.d.f14586a.b(lowerBound, upperBound);
    }

    public static final ArrayList H(t tVar, AbstractC0744z abstractC0744z) {
        int collectionSizeOrDefault;
        List<U> t9 = abstractC0744z.t();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(t9, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (U typeProjection : t9) {
            Intrinsics.d(typeProjection, "typeProjection");
            StringBuilder sb2 = new StringBuilder();
            CollectionsKt.S(o.h(typeProjection), sb2, ", ", null, null, new p(tVar, 0), 60);
            String sb3 = sb2.toString();
            Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
            arrayList.add(sb3);
        }
        return arrayList;
    }

    public static final String I(String str, String str2) {
        if (!StringsKt.x1(str, '<')) {
            return str;
        }
        return StringsKt.Z1(str, '<') + '<' + str2 + '>' + StringsKt.Y1('>', str, str);
    }

    @Override // Qk.e0
    public final e0 B(boolean z5) {
        return new C4541f(this.f13054b.B(z5), this.f13055c.B(z5));
    }

    @Override // Qk.e0
    /* renamed from: D */
    public final e0 z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f13054b;
        Intrinsics.d(type, "type");
        F type2 = this.f13055c;
        Intrinsics.d(type2, "type");
        return new C4541f(type, type2);
    }

    @Override // Qk.e0
    public final e0 E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new C4541f(this.f13054b.E(newAttributes), this.f13055c.E(newAttributes));
    }

    @Override // Qk.AbstractC0738t
    public final F F() {
        return this.f13054b;
    }

    @Override // Qk.AbstractC0738t
    public final String G(t tVar, t tVar2) {
        F f6 = this.f13054b;
        String Y10 = tVar.Y(f6);
        F f10 = this.f13055c;
        String Y11 = tVar.Y(f10);
        if (tVar2.f2121d.n()) {
            return "raw (" + Y10 + ".." + Y11 + ')';
        }
        if (f10.t().isEmpty()) {
            return tVar.F(Y10, Y11, l.D(this));
        }
        ArrayList H4 = H(tVar, f6);
        ArrayList H10 = H(tVar, f10);
        String T7 = CollectionsKt.T(H4, ", ", null, null, C4540e.f53601c, 30);
        ArrayList O02 = CollectionsKt.O0(H4, H10);
        if (!O02.isEmpty()) {
            Iterator it = O02.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!Intrinsics.areEqual(str, StringsKt.N1(str2, "out ")) && !Intrinsics.areEqual(str2, "*")) {
                    break;
                }
            }
        }
        Y11 = I(Y11, T7);
        String I10 = I(Y10, T7);
        return Intrinsics.areEqual(I10, Y11) ? I10 : tVar.F(I10, Y11, l.D(this));
    }

    @Override // Qk.AbstractC0738t, Qk.AbstractC0744z
    public final Jk.o n0() {
        InterfaceC1188g j10 = x().j();
        InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
        if (interfaceC1186e != null) {
            Jk.o V0 = interfaceC1186e.V0(new C4539d());
            Intrinsics.c(V0, "classDescriptor.getMemberScope(RawSubstitution())");
            return V0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + x().j()).toString());
    }

    @Override // Qk.AbstractC0744z
    public final AbstractC0744z z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f13054b;
        Intrinsics.d(type, "type");
        F type2 = this.f13055c;
        Intrinsics.d(type2, "type");
        return new C4541f(type, type2);
    }
}
