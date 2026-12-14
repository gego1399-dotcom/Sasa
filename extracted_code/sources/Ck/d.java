package Ck;

import Qk.Q;
import R6.p;
import ak.InterfaceC1160D;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1205x;
import dk.AbstractC3003C;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements Rk.c {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2770a = new d();

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static InterfaceC1170N f(InterfaceC1183b interfaceC1183b) {
        while (interfaceC1183b instanceof InterfaceC1184c) {
            InterfaceC1184c interfaceC1184c = (InterfaceC1184c) interfaceC1183b;
            if (interfaceC1184c.l() != 2) {
                break;
            }
            Collection overriddenDescriptors = interfaceC1184c.k();
            Intrinsics.c(overriddenDescriptors, "overriddenDescriptors");
            interfaceC1183b = (InterfaceC1184c) CollectionsKt.s0(overriddenDescriptors);
            if (interfaceC1183b == null) {
                return null;
            }
        }
        return interfaceC1183b.b();
    }

    @Override // Rk.c
    public boolean b(Q q5, Q q10) {
        if (q5 == null) {
            a(0);
            throw null;
        }
        if (q10 != null) {
            return q5.equals(q10);
        }
        a(1);
        throw null;
    }

    public boolean c(InterfaceC1191j interfaceC1191j, InterfaceC1191j interfaceC1191j2, boolean z5) {
        if ((interfaceC1191j instanceof InterfaceC1186e) && (interfaceC1191j2 instanceof InterfaceC1186e)) {
            return Intrinsics.areEqual(((InterfaceC1186e) interfaceC1191j).v(), ((InterfaceC1186e) interfaceC1191j2).v());
        }
        if ((interfaceC1191j instanceof InterfaceC1173Q) && (interfaceC1191j2 instanceof InterfaceC1173Q)) {
            return d((InterfaceC1173Q) interfaceC1191j, (InterfaceC1173Q) interfaceC1191j2, z5, c.f2769c);
        }
        if (!(interfaceC1191j instanceof InterfaceC1183b) || !(interfaceC1191j2 instanceof InterfaceC1183b)) {
            return ((interfaceC1191j instanceof InterfaceC1160D) && (interfaceC1191j2 instanceof InterfaceC1160D)) ? Intrinsics.areEqual(((AbstractC3003C) ((InterfaceC1160D) interfaceC1191j)).f42759e, ((AbstractC3003C) ((InterfaceC1160D) interfaceC1191j2)).f42759e) : Intrinsics.areEqual(interfaceC1191j, interfaceC1191j2);
        }
        InterfaceC1183b interfaceC1183b = (InterfaceC1183b) interfaceC1191j;
        InterfaceC1183b interfaceC1183b2 = (InterfaceC1183b) interfaceC1191j2;
        if (!Intrinsics.areEqual(interfaceC1183b, interfaceC1183b2)) {
            if (!Intrinsics.areEqual(interfaceC1183b.getName(), interfaceC1183b2.getName())) {
                return false;
            }
            if ((interfaceC1183b instanceof InterfaceC1205x) && (interfaceC1183b2 instanceof InterfaceC1205x) && ((InterfaceC1205x) interfaceC1183b).r1() != ((InterfaceC1205x) interfaceC1183b2).r1()) {
                return false;
            }
            if ((Intrinsics.areEqual(interfaceC1183b.j(), interfaceC1183b2.j()) && (!z5 || !Intrinsics.areEqual(f(interfaceC1183b), f(interfaceC1183b2)))) || f.o(interfaceC1183b) || f.o(interfaceC1183b2) || !e(interfaceC1183b, interfaceC1183b2, a.f2765c, z5)) {
                return false;
            }
            m mVar = new m(new p(2, interfaceC1183b, interfaceC1183b2, z5));
            if (mVar.m(interfaceC1183b, interfaceC1183b2, null, true).c() != 1 || mVar.m(interfaceC1183b2, interfaceC1183b, null, true).c() != 1) {
                return false;
            }
        }
        return true;
    }

    public boolean d(InterfaceC1173Q a2, InterfaceC1173Q b7, boolean z5, Function2 equivalentCallables) {
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        Intrinsics.d(equivalentCallables, "equivalentCallables");
        if (Intrinsics.areEqual(a2, b7)) {
            return true;
        }
        return !Intrinsics.areEqual(a2.j(), b7.j()) && e(a2, b7, equivalentCallables, z5) && a2.getIndex() == b7.getIndex();
    }

    public boolean e(InterfaceC1191j interfaceC1191j, InterfaceC1191j interfaceC1191j2, Function2 function2, boolean z5) {
        InterfaceC1191j j10 = interfaceC1191j.j();
        InterfaceC1191j j11 = interfaceC1191j2.j();
        return ((j10 instanceof InterfaceC1184c) || (j11 instanceof InterfaceC1184c)) ? ((Boolean) function2.invoke(j10, j11)).booleanValue() : c(j10, j11, z5);
    }
}
