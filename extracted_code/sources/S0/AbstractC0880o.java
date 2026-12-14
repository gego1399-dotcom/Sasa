package S0;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import t0.AbstractC4836q;

/* renamed from: S0.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0880o {
    public static final void a(j0.e eVar, AbstractC4836q abstractC4836q) {
        j0.e A9 = g(abstractC4836q).A();
        int i10 = A9.f49737c - 1;
        Object[] objArr = A9.f49735a;
        if (i10 < objArr.length) {
            while (i10 >= 0) {
                eVar.b((AbstractC4836q) ((LayoutNode) objArr[i10]).f20938E.f14820g);
                i10--;
            }
        }
    }

    public static final AbstractC4836q b(j0.e eVar) {
        int i10;
        if (eVar == null || (i10 = eVar.f49737c) == 0) {
            return null;
        }
        return (AbstractC4836q) eVar.n(i10 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C c(AbstractC4836q abstractC4836q) {
        if ((abstractC4836q.f55000c & 2) != 0) {
            if (abstractC4836q instanceof C) {
                return (C) abstractC4836q;
            }
            if (abstractC4836q instanceof AbstractC0881p) {
                AbstractC4836q abstractC4836q2 = ((AbstractC0881p) abstractC4836q).f14868p;
                while (abstractC4836q2 != 0) {
                    if (abstractC4836q2 instanceof C) {
                        return (C) abstractC4836q2;
                    }
                    abstractC4836q2 = (!(abstractC4836q2 instanceof AbstractC0881p) || (abstractC4836q2.f55000c & 2) == 0) ? abstractC4836q2.f55003f : ((AbstractC0881p) abstractC4836q2).f14868p;
                }
            }
        }
        return null;
    }

    public static final void d(InterfaceC0879n interfaceC0879n) {
        u0.c cVar;
        LayoutNode g8 = g(interfaceC0879n);
        if (g8.f20966s || (cVar = ((AndroidComposeView) N.a(g8))._autofillManager) == null) {
            return;
        }
        cVar.f55288d.f22617a.o(g8.f20951b, new u0.b(cVar, g8));
    }

    public static final NodeCoordinator e(InterfaceC0879n interfaceC0879n, int i10) {
        NodeCoordinator nodeCoordinator = ((AbstractC4836q) interfaceC0879n).f54998a.f55005h;
        Intrinsics.checkNotNull(nodeCoordinator);
        if (nodeCoordinator.P0() != interfaceC0879n || !l0.g(i10)) {
            return nodeCoordinator;
        }
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return nodeCoordinator2;
    }

    public static final NodeCoordinator f(InterfaceC0879n interfaceC0879n) {
        if (!((AbstractC4836q) interfaceC0879n).f54998a.n) {
            P0.a.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        NodeCoordinator e10 = e(interfaceC0879n, 2);
        e10.getClass();
        if (!e10.P0().n) {
            P0.a.b("LayoutCoordinates is not attached.");
        }
        return e10;
    }

    public static final LayoutNode g(InterfaceC0879n interfaceC0879n) {
        NodeCoordinator nodeCoordinator = ((AbstractC4836q) interfaceC0879n).f54998a.f55005h;
        if (nodeCoordinator != null) {
            return nodeCoordinator.f20990p;
        }
        throw AbstractC4307q.j("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final u0 h(InterfaceC0879n interfaceC0879n) {
        u0 u0Var = g(interfaceC0879n).m;
        if (u0Var != null) {
            return u0Var;
        }
        throw AbstractC4307q.j("This node does not have an owner.");
    }
}
