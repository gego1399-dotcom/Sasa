package Wk;

import Qk.AbstractC0744z;
import Qk.e0;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import dk.AbstractC3017m;
import dk.S;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class t extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final t f18074c = new t(1);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Qk.F m;
        e0 b0;
        AbstractC0744z returnType;
        InterfaceC1201t $receiver = (InterfaceC1201t) obj;
        Intrinsics.d($receiver, "$this$$receiver");
        List list = v.f18076c;
        InterfaceC1191j containingDeclaration = $receiver.j();
        Intrinsics.c(containingDeclaration, "containingDeclaration");
        if (containingDeclaration instanceof InterfaceC1186e) {
            C5435f c5435f = Xj.h.f18399e;
            if (Xj.h.b((InterfaceC1186e) containingDeclaration, Xj.m.f18451a)) {
                return null;
            }
        }
        Collection overriddenDescriptors = $receiver.k();
        Intrinsics.c(overriddenDescriptors, "overriddenDescriptors");
        Collection collection = overriddenDescriptors;
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                InterfaceC1191j j10 = ((InterfaceC1201t) it.next()).j();
                Intrinsics.c(j10, "it.containingDeclaration");
                if (j10 instanceof InterfaceC1186e) {
                    C5435f c5435f2 = Xj.h.f18399e;
                    if (Xj.h.b((InterfaceC1186e) j10, Xj.m.f18451a)) {
                        return null;
                    }
                }
            }
        }
        InterfaceC1191j j11 = $receiver.j();
        InterfaceC1186e interfaceC1186e = j11 instanceof InterfaceC1186e ? (InterfaceC1186e) j11 : null;
        if (interfaceC1186e != null) {
            if (!Ck.h.e(interfaceC1186e)) {
                interfaceC1186e = null;
            }
            if (interfaceC1186e != null && (m = interfaceC1186e.m()) != null && (b0 = Ol.l.b0(m)) != null && (returnType = $receiver.getReturnType()) != null && Intrinsics.areEqual(((AbstractC3017m) $receiver).getName(), w.f18080d)) {
                C5435f c5435f3 = Xj.h.f18399e;
                if ((Xj.h.A(returnType, Xj.m.f18459h) || Xj.h.D(returnType)) && $receiver.o0().size() == 1) {
                    AbstractC0744z type = ((S) $receiver.o0().get(0)).getType();
                    Intrinsics.c(type, "valueParameters[0].type");
                    if (Intrinsics.areEqual(Ol.l.b0(type), b0) && $receiver.U1().isEmpty() && $receiver.A0() == null) {
                        return null;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
        InterfaceC1191j containingDeclaration2 = $receiver.j();
        Intrinsics.c(containingDeclaration2, "containingDeclaration");
        if (Ck.h.e(containingDeclaration2)) {
            Bk.t tVar = Bk.o.f2114b;
            InterfaceC1191j j12 = $receiver.j();
            Intrinsics.b(j12, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Qk.F m6 = ((InterfaceC1186e) j12).m();
            Intrinsics.c(m6, "containingDeclaration as…ssDescriptor).defaultType");
            sb2.append(" or define ''equals(other: " + tVar.Y(Ol.l.b0(m6)) + "): Boolean''");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
