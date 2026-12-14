package T0;

import a1.C1107g;
import a1.C1108h;
import a1.C1111k;
import a1.C1117q;
import android.content.res.Resources;
import androidx.compose.ui.node.LayoutNode;
import c1.EnumC1547a;
import com.talabat.R;
import d1.C2836g;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public abstract class F {
    public static final boolean a(C1117q c1117q) {
        C1111k k10 = c1117q.k();
        return !k10.f19655a.c(a1.v.f19720i);
    }

    public static final boolean b(C1117q c1117q, Resources resources) {
        List list = (List) a1.t.d(c1117q.f19669d, a1.v.f19712a);
        return !a1.t.e(c1117q) && (c1117q.f19669d.f19657c || (c1117q.o() && ((list != null ? (String) CollectionsKt.L(list) : null) != null || f(c1117q) != null || e(c1117q, resources) != null || d(c1117q))));
    }

    public static final LayoutNode c(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode v10 = layoutNode.v(); v10 != null; v10 = v10.v()) {
            if (((Boolean) function1.invoke(v10)).booleanValue()) {
                return v10;
            }
        }
        return null;
    }

    public static final boolean d(C1117q c1117q) {
        EnumC1547a enumC1547a = (EnumC1547a) a1.t.d(c1117q.f19669d, a1.v.f19705I);
        C1111k c1111k = c1117q.f19669d;
        C1108h c1108h = (C1108h) a1.t.d(c1111k, a1.v.f19732x);
        boolean z5 = enumC1547a != null;
        if (((Boolean) a1.t.d(c1111k, a1.v.f19704H)) == null || (c1108h != null && c1108h.f19627a == 4)) {
            return z5;
        }
        return true;
    }

    public static final String e(C1117q c1117q, Resources resources) {
        Collection collection;
        CharSequence charSequence;
        Object d7 = a1.t.d(c1117q.f19669d, a1.v.f19713b);
        C1111k c1111k = c1117q.f19669d;
        EnumC1547a enumC1547a = (EnumC1547a) a1.t.d(c1111k, a1.v.f19705I);
        C1108h c1108h = (C1108h) a1.t.d(c1111k, a1.v.f19732x);
        if (enumC1547a != null) {
            int ordinal = enumC1547a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (d7 == null) {
                        d7 = resources.getString(R.string.indeterminate);
                    }
                } else if (c1108h != null && c1108h.f19627a == 2 && d7 == null) {
                    d7 = resources.getString(R.string.state_off);
                }
            } else if (c1108h != null && c1108h.f19627a == 2 && d7 == null) {
                d7 = resources.getString(R.string.state_on);
            }
        }
        Boolean bool = (Boolean) a1.t.d(c1111k, a1.v.f19704H);
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((c1108h == null || c1108h.f19627a != 4) && d7 == null) {
                d7 = booleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        C1107g c1107g = (C1107g) a1.t.d(c1111k, a1.v.f19714c);
        if (c1107g != null) {
            if (c1107g != C1107g.f19625b) {
                if (d7 == null) {
                    d7 = resources.getString(R.string.template_percent, 0);
                }
            } else if (d7 == null) {
                d7 = resources.getString(R.string.in_progress);
            }
        }
        a1.z zVar = a1.v.f19701E;
        if (c1111k.f19655a.c(zVar)) {
            C1111k k10 = new C1117q(c1117q.f19666a, true, c1117q.f19668c, c1111k).k();
            Collection collection2 = (Collection) a1.t.d(k10, a1.v.f19712a);
            d7 = ((collection2 == null || collection2.isEmpty()) && ((collection = (Collection) a1.t.d(k10, a1.v.f19697A)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) a1.t.d(k10, zVar)) == null || charSequence.length() == 0)) ? resources.getString(R.string.state_empty) : null;
        }
        return (String) d7;
    }

    public static final C2836g f(C1117q c1117q) {
        C1111k c1111k = c1117q.f19669d;
        a1.z zVar = a1.v.f19712a;
        C2836g c2836g = (C2836g) a1.t.d(c1111k, a1.v.f19701E);
        List list = (List) a1.t.d(c1117q.f19669d, a1.v.f19697A);
        return c2836g == null ? list != null ? (C2836g) CollectionsKt.L(list) : null : c2836g;
    }
}
