package Uj;

import Qk.AbstractC0744z;
import ak.InterfaceC1168L;
import ak.InterfaceC1184c;
import ak.InterfaceC1201t;
import dk.AbstractC3017m;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Bk.t f16403a = Bk.o.f2113a;

    public static void a(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        dk.u h6 = A0.h(interfaceC1184c);
        dk.u A02 = interfaceC1184c.A0();
        if (h6 != null) {
            sb2.append(e(h6.getType()));
            sb2.append(".");
        }
        boolean z5 = (h6 == null || A02 == null) ? false : true;
        if (z5) {
            sb2.append("(");
        }
        if (A02 != null) {
            sb2.append(e(A02.getType()));
            sb2.append(".");
        }
        if (z5) {
            sb2.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(InterfaceC1201t interfaceC1201t) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        a(interfaceC1201t, sb2);
        C5435f name = ((AbstractC3017m) interfaceC1201t).getName();
        Intrinsics.c(name, "descriptor.name");
        sb2.append(f16403a.O(name, true));
        List o02 = interfaceC1201t.o0();
        Intrinsics.c(o02, "descriptor.valueParameters");
        CollectionsKt.S(o02, sb2, ", ", "(", ")", C0949f.f16313h, 48);
        sb2.append(": ");
        AbstractC0744z returnType = interfaceC1201t.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb2.append(e(returnType));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static String c(InterfaceC1201t interfaceC1201t) {
        StringBuilder sb2 = new StringBuilder();
        a(interfaceC1201t, sb2);
        List o02 = interfaceC1201t.o0();
        Intrinsics.c(o02, "invoke.valueParameters");
        CollectionsKt.S(o02, sb2, ", ", "(", ")", C0949f.f16314i, 48);
        sb2.append(" -> ");
        AbstractC0744z returnType = interfaceC1201t.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb2.append(e(returnType));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static String d(InterfaceC1168L interfaceC1168L) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(interfaceC1168L.z0() ? "var " : "val ");
        a(interfaceC1168L, sb2);
        C5435f name = interfaceC1168L.getName();
        Intrinsics.c(name, "descriptor.name");
        sb2.append(f16403a.O(name, true));
        sb2.append(": ");
        AbstractC0744z type = interfaceC1168L.getType();
        Intrinsics.c(type, "descriptor.type");
        sb2.append(e(type));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static String e(AbstractC0744z type) {
        Intrinsics.d(type, "type");
        return f16403a.Y(type);
    }
}
