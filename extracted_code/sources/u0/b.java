package u0;

import Kj.o;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class b extends Lambda implements o {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f55283c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LayoutNode f55284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, LayoutNode layoutNode) {
        super(4);
        this.f55283c = cVar;
        this.f55284d = layoutNode;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        c cVar = this.f55283c;
        cVar.f55290f.set(intValue, intValue2, intValue3, intValue4);
        C4479d c4479d = cVar.f55285a;
        ((AutofillManager) c4479d.f53358b).requestAutofill(cVar.f55287c, this.f55284d.f20951b, cVar.f55290f);
        return Unit.INSTANCE;
    }
}
