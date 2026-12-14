package Ec;

import P4.y;
import Qk.AbstractC0744z;
import S0.F;
import a1.C1117q;
import androidx.compose.ui.node.LayoutNode;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import k9.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m9.C4217c;
import m9.EnumC4216b;

/* loaded from: classes3.dex */
public final class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4223a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4224b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f4223a = i10;
        this.f4224b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4223a) {
            case 0:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f4224b;
                int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return compareTo2 != 0 ? compareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 1:
                AbstractC0744z it = (AbstractC0744z) obj;
                Function1 function1 = (Function1) this.f4224b;
                Intrinsics.c(it, "it");
                String obj3 = function1.invoke(it).toString();
                AbstractC0744z it2 = (AbstractC0744z) obj2;
                Intrinsics.c(it2, "it");
                return y.D(obj3, function1.invoke(it2).toString());
            case 2:
                Function2 tmp0 = (Function2) this.f4224b;
                Intrinsics.d(tmp0, "$tmp0");
                return ((Number) tmp0.invoke(obj, obj2)).intValue();
            case 3:
                int compare = ((Comparator) this.f4224b).compare(obj, obj2);
                return compare != 0 ? compare : LayoutNode.f20933T.compare(((C1117q) obj).f19668c, ((C1117q) obj2).f19668c);
            case 4:
                int compare2 = ((d) this.f4224b).compare(obj, obj2);
                return compare2 != 0 ? compare2 : y.D(Integer.valueOf(((C1117q) obj).f19672g), Integer.valueOf(((C1117q) obj2).f19672g));
            default:
                j jVar = (j) this.f4224b;
                C4217c d7 = j.d(jVar, (StoredCardInstrument) obj);
                Integer valueOf = Integer.valueOf((d7.f51708a ? EnumC4216b.f51706c : d7.f51709b == null ? EnumC4216b.f51704a : EnumC4216b.f51705b).ordinal());
                C4217c d8 = j.d(jVar, (StoredCardInstrument) obj2);
                return y.D(valueOf, Integer.valueOf((d8.f51708a ? EnumC4216b.f51706c : d8.f51709b == null ? EnumC4216b.f51704a : EnumC4216b.f51705b).ordinal()));
        }
    }

    public d(Comparator comparator) {
        this.f4223a = 3;
        F f6 = LayoutNode.f20930Q;
        this.f4224b = comparator;
    }
}
