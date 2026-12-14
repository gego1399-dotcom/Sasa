package S7;

import B.F;
import G8.h;
import P.Y;
import P9.m;
import V9.g;
import aa.C1135a;
import android.content.Context;
import ca.C1599a;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.ContextExtensionsKt;
import com.checkout.components.interfaces.model.CardCvvComponentConfig;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import h0.InterfaceC3475b0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p0.C4557b;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15030a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f15031b;

    public /* synthetic */ a(b bVar, int i10) {
        this.f15030a = i10;
        this.f15031b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f15030a) {
            case 0:
                CardCvvComponentConfig cardCvvComponentConfig = this.f15031b.f15032a;
                Context context = ContextExtensionsKt.toConfigContext(cardCvvComponentConfig.getContext(), cardCvvComponentConfig.getLocale());
                Map<ComponentTranslationKey, String> translation = cardCvvComponentConfig.getTranslation();
                Intrinsics.d(context, "context");
                break;
            case 1:
                b bVar = this.f15031b;
                DesignTokens appearance = bVar.f15032a.getAppearance();
                Lazy lazy = bVar.f15035d;
                Z9.d c2 = C1599a.c(C1599a.f23651a, ((O8.a) lazy.getValue()).a(R.string.cko_card_security_code_placeholder), appearance, null, new Y(8, 0, 123), C1599a.e(), 4);
                Z9.d a2 = Z9.d.a(c2, Z9.f.a(c2.f19193a, null, null, C1599a.i(Long.valueOf(Utils.INSTANCE.primaryColor(appearance)), 2131230880), 15871));
                m mVar = new m(2);
                C1135a a10 = new V9.e(new m(1), mVar, new g(mVar)).a(a2);
                Z9.f from = a2.f19193a;
                Intrinsics.d(from, "from");
                from.f19205a.getClass();
                InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(null);
                Z9.c cVar = from.f19213i;
                C4557b c4557b = (cVar == null || cVar.f19184a == null) ? null : new C4557b(true, -418326101, new F(14, cVar));
                Z9.c cVar2 = from.f19214j;
                Y9.b bVar2 = new Y9.b(j10, c4557b, (cVar2 == null || cVar2.f19184a == null) ? null : new C4557b(true, -418326101, new F(14, cVar2)), 17);
                Z9.g gVar = a2.f19194b;
                String str = gVar != null ? gVar.f19218a : null;
                if (str == null) {
                    str = "";
                }
                Integer num = gVar != null ? gVar.f19219b : null;
                Y9.a aVar = new Y9.a(bVar2, new Y9.d(androidx.compose.runtime.d.j(str), androidx.compose.runtime.d.j(num), androidx.compose.runtime.d.j(Boolean.valueOf((StringsKt.G1(str) && num == null) ? false : true))));
                Integer num2 = a2.f19195c;
                if (num2 != null) {
                    bVar2.f18690b.setValue(Integer.valueOf(num2.intValue()));
                }
                break;
            case 2:
                b bVar3 = this.f15031b;
                break;
            case 3:
                h hVar = this.f15031b.f15032a.getName().getConfiguration().f5610a;
                break;
            default:
                b bVar4 = this.f15031b;
                Function1 function1 = bVar4.f15032a.getName().getConfiguration().f5610a.f5608a;
                if (function1 != null) {
                    function1.invoke(bVar4);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
