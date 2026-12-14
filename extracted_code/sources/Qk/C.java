package Qk;

import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12976a = 0;

    static {
        int i10 = A.f12973c;
    }

    public static final e0 a(F lowerBound, F upperBound) {
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        return Intrinsics.areEqual(lowerBound, upperBound) ? lowerBound : new C0739u(lowerBound, upperBound);
    }

    public static final F b(M attributes, InterfaceC1186e descriptor, List arguments) {
        Intrinsics.d(attributes, "attributes");
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(arguments, "arguments");
        Q v10 = descriptor.v();
        Intrinsics.c(v10, "descriptor.typeConstructor");
        return c(attributes, v10, arguments, false);
    }

    public static F c(M attributes, Q constructor, List arguments, boolean z5) {
        Jk.o v10;
        dk.y yVar;
        Jk.o d7;
        Jk.o oVar;
        Jk.o n;
        Intrinsics.d(attributes, "attributes");
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z5 && constructor.j() != null) {
            InterfaceC1188g j10 = constructor.j();
            Intrinsics.checkNotNull(j10);
            F m = j10.m();
            Intrinsics.c(m, "constructor.declarationDescriptor!!.defaultType");
            return m;
        }
        InterfaceC1188g j11 = constructor.j();
        if (j11 instanceof InterfaceC1173Q) {
            v10 = ((InterfaceC1173Q) j11).m().n0();
        } else if (j11 instanceof InterfaceC1186e) {
            Gk.e.i(Gk.e.j(j11));
            boolean isEmpty = arguments.isEmpty();
            Rk.f fVar = Rk.f.f14588a;
            if (isEmpty) {
                InterfaceC1186e interfaceC1186e = (InterfaceC1186e) j11;
                yVar = interfaceC1186e instanceof dk.y ? (dk.y) interfaceC1186e : null;
                if (yVar != null && (n = yVar.n(fVar)) != null) {
                    oVar = n;
                    return e(attributes, constructor, arguments, z5, oVar, new B(attributes, constructor, arguments, z5));
                }
                v10 = interfaceC1186e.O0();
                Intrinsics.c(v10, "this.unsubstitutedMemberScope");
            } else {
                InterfaceC1186e interfaceC1186e2 = (InterfaceC1186e) j11;
                X f6 = S.f13009b.f(constructor, arguments);
                yVar = interfaceC1186e2 instanceof dk.y ? (dk.y) interfaceC1186e2 : null;
                if (yVar != null && (d7 = yVar.d(f6, fVar)) != null) {
                    oVar = d7;
                    return e(attributes, constructor, arguments, z5, oVar, new B(attributes, constructor, arguments, z5));
                }
                v10 = interfaceC1186e2.V0(f6);
                Intrinsics.c(v10, "this.getMemberScope(\n   …ubstitution\n            )");
            }
        } else if (j11 instanceof Ok.t) {
            String str = ((Ok.t) j11).getName().f59215a;
            Intrinsics.c(str, "descriptor.name.toString()");
            v10 = Sk.i.b(4, new String[]{str}, true);
        } else {
            if (!(constructor instanceof C0743y)) {
                throw new IllegalStateException("Unsupported classifier: " + j11 + " for constructor: " + constructor);
            }
            v10 = Mj.a.v("member scope for intersection type", ((C0743y) constructor).f13063b);
        }
        oVar = v10;
        return e(attributes, constructor, arguments, z5, oVar, new B(attributes, constructor, arguments, z5));
    }

    public static final F d(Jk.o memberScope, M attributes, Q constructor, List arguments, boolean z5) {
        Intrinsics.d(attributes, "attributes");
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(memberScope, "memberScope");
        G g8 = new G(constructor, arguments, z5, memberScope, new B(memberScope, attributes, constructor, arguments, z5));
        return attributes.isEmpty() ? g8 : new H(g8, attributes);
    }

    public static final F e(M attributes, Q constructor, List arguments, boolean z5, Jk.o memberScope, Function1 function1) {
        Intrinsics.d(attributes, "attributes");
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(memberScope, "memberScope");
        G g8 = new G(constructor, arguments, z5, memberScope, function1);
        return attributes.isEmpty() ? g8 : new H(g8, attributes);
    }
}
