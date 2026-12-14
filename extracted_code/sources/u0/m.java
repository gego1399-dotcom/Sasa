package u0;

import Kj.o;
import android.view.ViewStructure;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class m extends Lambda implements o {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewStructure f55301c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ViewStructure viewStructure) {
        super(4);
        this.f55301c = viewStructure;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue() - intValue2;
        this.f55301c.setDimens(intValue, intValue2, 0, 0, intValue3 - intValue, intValue4);
        return Unit.INSTANCE;
    }
}
