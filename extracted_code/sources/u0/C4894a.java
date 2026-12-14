package u0;

import Kj.o;
import android.graphics.Rect;
import android.view.autofill.AutofillManager;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;
import o2.C4479d;

/* renamed from: u0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4894a extends Lambda implements o {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f55281c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4894a(c cVar, int i10) {
        super(4);
        this.f55281c = cVar;
        this.f55282d = i10;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        c cVar = this.f55281c;
        C4479d c4479d = cVar.f55285a;
        ((AutofillManager) c4479d.f53358b).notifyViewEntered(cVar.f55287c, this.f55282d, new Rect(intValue, intValue2, intValue3, intValue4));
        return Unit.INSTANCE;
    }
}
