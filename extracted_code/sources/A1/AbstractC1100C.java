package a1;

import A.P;
import S0.F;
import androidx.compose.ui.node.LayoutNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* renamed from: a1.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1100C {

    /* renamed from: a, reason: collision with root package name */
    public static final Comparator[] f19612a;

    /* renamed from: b, reason: collision with root package name */
    public static final u f19613b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            C1106f c1106f = i10 == 0 ? C1106f.f19622c : C1106f.f19621b;
            F f6 = LayoutNode.f20930Q;
            comparatorArr[i10] = new Ec.d(4, new Ec.d(c1106f));
            i10++;
        }
        f19612a = comparatorArr;
        f19613b = u.f19695v;
    }

    public static final void a(C1117q c1117q, ArrayList arrayList, P p10, P p11, y.z zVar) {
        C1111k c1111k = c1117q.f19669d;
        z zVar2 = v.m;
        C1112l c1112l = C1112l.f19662g;
        Object g8 = c1111k.f19655a.g(zVar2);
        if (g8 == null) {
            c1112l.getClass();
            g8 = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) g8).booleanValue();
        if ((booleanValue || ((Boolean) p11.invoke(c1117q)).booleanValue()) && ((Boolean) p10.invoke(c1117q)).booleanValue()) {
            arrayList.add(c1117q);
        }
        if (booleanValue) {
            zVar.h(c1117q.f19672g, b(c1117q, p10, p11, C1117q.j(7, c1117q)));
            return;
        }
        List j10 = C1117q.j(7, c1117q);
        int size = j10.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((C1117q) j10.get(i10), arrayList, p10, p11, zVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f1 A[LOOP:1: B:11:0x0047->B:29:0x00f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f7 A[EDGE_INSN: B:30:0x00f7->B:31:0x00f7 BREAK  A[LOOP:1: B:11:0x0047->B:29:0x00f1], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList b(a1.C1117q r17, A.P r18, A.P r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.AbstractC1100C.b(a1.q, A.P, A.P, java.util.List):java.util.ArrayList");
    }
}
