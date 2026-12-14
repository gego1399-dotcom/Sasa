package ba;

import A.F;
import V3.AbstractC0990u;
import dl.G;
import dl.J;
import e0.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

/* renamed from: ba.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1509b extends i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f22967a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1 f22968b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0990u f22969c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f22970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509b(G g8, t1 t1Var, AbstractC0990u abstractC0990u, Function0 function0) {
        super(0, k.class, "dismissBottomSheet", "PickerBottomSheetScreen_cf5BqRc$dismissBottomSheet(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/material3/SheetState;Landroidx/navigation/NavController;Lkotlin/jvm/functions/Function0;)V", 0);
        this.f22967a = g8;
        this.f22968b = t1Var;
        this.f22969c = abstractC0990u;
        this.f22970d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        J.x(this.f22967a, null, null, new F(this.f22968b, this.f22969c, this.f22970d, null, 20), 3);
        return Unit.INSTANCE;
    }
}
