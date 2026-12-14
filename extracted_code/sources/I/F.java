package I;

import android.app.RemoteAction;
import android.view.textclassifier.TextClassification;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class F implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6730b;

    public /* synthetic */ F(int i10, Object obj) {
        this.f6729a = i10;
        this.f6730b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6729a) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    ((C4557b) this.f6730b).invoke(N.f6752a, c3507s, 6);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 1:
                ((Number) obj2).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj);
                c3507s2.W(666084174);
                String str = ((S.d) this.f6730b).f14620b;
                c3507s2.p(false);
                return str;
            case 2:
                ((Number) obj2).intValue();
                C3507s c3507s3 = (C3507s) ((InterfaceC3500o) obj);
                c3507s3.W(950061013);
                String valueOf = String.valueOf(((TextClassification) this.f6730b).getLabel());
                c3507s3.p(false);
                return valueOf;
            case 3:
                ((Number) obj2).intValue();
                C3507s c3507s4 = (C3507s) ((InterfaceC3500o) obj);
                c3507s4.W(-1376593684);
                String obj3 = ((RemoteAction) this.f6730b).getTitle().toString();
                c3507s4.p(false);
                return obj3;
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Number) obj2).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o2;
                if (c3507s5.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    throw null;
                }
                c3507s5.Q();
                return Unit.INSTANCE;
        }
    }
}
