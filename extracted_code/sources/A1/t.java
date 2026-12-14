package a1;

import Q0.j0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.D0;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.AbstractC5272o;
import y.C5252J;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final C5365c f19679a = new C5365c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 10.0f, 10.0f);

    public static final C1117q a(LayoutNode layoutNode, boolean z5) {
        AbstractC4836q abstractC4836q = (AbstractC4836q) layoutNode.f20938E.f14820g;
        Object obj = null;
        if ((abstractC4836q.f55001d & 8) != 0) {
            loop0: while (true) {
                if (abstractC4836q == null) {
                    break;
                }
                if ((abstractC4836q.f55000c & 8) != 0) {
                    AbstractC4836q abstractC4836q2 = abstractC4836q;
                    j0.e eVar = null;
                    while (abstractC4836q2 != null) {
                        if (abstractC4836q2 instanceof D0) {
                            obj = abstractC4836q2;
                            break loop0;
                        }
                        if ((abstractC4836q2.f55000c & 8) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                            int i10 = 0;
                            for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                if ((abstractC4836q3.f55000c & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        abstractC4836q2 = abstractC4836q3;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC4836q2 != null) {
                                            eVar.b(abstractC4836q2);
                                            abstractC4836q2 = null;
                                        }
                                        eVar.b(abstractC4836q3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC4836q2 = AbstractC0880o.b(eVar);
                    }
                }
                if ((abstractC4836q.f55001d & 8) == 0) {
                    break;
                }
                abstractC4836q = abstractC4836q.f55003f;
            }
        }
        Intrinsics.checkNotNull(obj);
        AbstractC4836q abstractC4836q4 = ((AbstractC4836q) ((D0) obj)).f54998a;
        C1111k x10 = layoutNode.x();
        if (x10 == null) {
            x10 = new C1111k();
        }
        return new C1117q(abstractC4836q4, z5, layoutNode, x10);
    }

    public static final y.z b(s sVar) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            C1117q a2 = sVar.a();
            LayoutNode layoutNode = a2.f19668c;
            if (layoutNode.K() && layoutNode.J()) {
                y.z zVar = new y.z(48);
                W2.o oVar = new W2.o(10);
                q1.p h6 = q1.q.h(a2.g());
                ((Region) oVar.f17407b).set(h6.f54254a, h6.f54255b, h6.f54256c, h6.f54257d);
                c(oVar, a2, zVar, a2, new W2.o(10));
                return zVar;
            }
            y.z zVar2 = AbstractC5272o.f57939a;
            Intrinsics.b(zVar2, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
            return zVar2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void c(W2.o oVar, C1117q c1117q, y.z zVar, C1117q c1117q2, W2.o oVar2) {
        C5365c l12;
        LayoutNode layoutNode;
        int i10 = c1117q.f19672g;
        Region region = (Region) oVar2.f17407b;
        LayoutNode layoutNode2 = c1117q2.f19668c;
        int i11 = c1117q2.f19672g;
        boolean z5 = (layoutNode2.K() && layoutNode2.J()) ? false : true;
        Region region2 = (Region) oVar.f17407b;
        if (!region2.isEmpty() || i11 == i10) {
            if (!z5 || c1117q2.f19670e) {
                Object f6 = c1117q2.f();
                if (f6 == null) {
                    l12 = ((androidx.compose.ui.node.a) layoutNode2.f20938E.f14817d).l1();
                } else {
                    AbstractC4836q abstractC4836q = ((AbstractC4836q) f6).f54998a;
                    boolean z6 = d(c1117q2.f19669d, AbstractC1110j.f19633b) != null;
                    if (!abstractC4836q.f54998a.n) {
                        l12 = C5365c.f58659e;
                    } else if (z6) {
                        l12 = AbstractC0880o.e(abstractC4836q, 8).l1();
                    } else {
                        NodeCoordinator e10 = AbstractC0880o.e(abstractC4836q, 8);
                        l12 = j0.h(e10).v(e10, true);
                    }
                }
                q1.p h6 = q1.q.h(l12);
                region.set(h6.f54254a, h6.f54255b, h6.f54256c, h6.f54257d);
                if (i11 == i10) {
                    i11 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (c1117q2.f19670e) {
                        C1117q l10 = c1117q2.l();
                        zVar.h(i11, new C1118r(c1117q2, q1.q.h((l10 == null || (layoutNode = l10.f19668c) == null || !layoutNode.K()) ? f19679a : l10.g())));
                        return;
                    } else {
                        if (i11 == -1) {
                            Rect bounds = region.getBounds();
                            zVar.h(i11, new C1118r(c1117q2, new q1.p(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                zVar.h(i11, new C1118r(c1117q2, new q1.p(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List j10 = C1117q.j(4, c1117q2);
                for (int size = j10.size() - 1; -1 < size; size--) {
                    if (!((C1117q) j10.get(size)).k().f19655a.c(v.f19734z)) {
                        c(oVar, c1117q, zVar, (C1117q) j10.get(size), oVar2);
                    }
                }
                if (f(c1117q2)) {
                    region2.op(h6.f54254a, h6.f54255b, h6.f54256c, h6.f54257d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final Object d(C1111k c1111k, z zVar) {
        C1112l c1112l = C1112l.f19659d;
        Object g8 = c1111k.f19655a.g(zVar);
        return g8 == null ? c1112l.invoke() : g8;
    }

    public static final boolean e(C1117q c1117q) {
        NodeCoordinator d7 = c1117q.d();
        C1111k c1111k = c1117q.f19669d;
        if (d7 != null ? d7.X0() : false) {
            return true;
        }
        z zVar = v.f19712a;
        if (c1111k.f19655a.c(v.f19725p)) {
            return true;
        }
        return c1111k.f19655a.c(v.f19724o);
    }

    public static final boolean f(C1117q c1117q) {
        if (!e(c1117q)) {
            C1111k c1111k = c1117q.f19669d;
            if (c1111k.f19657c) {
                return true;
            }
            C5252J c5252j = c1111k.f19655a;
            Object[] objArr = c5252j.f57871b;
            Object[] objArr2 = c5252j.f57872c;
            long[] jArr = c5252j.f57870a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr[i13];
                                Object obj2 = objArr2[i13];
                                if (((z) obj).f19741c) {
                                    return true;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }
}
