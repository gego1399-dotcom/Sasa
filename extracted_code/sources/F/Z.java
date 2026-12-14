package F;

import A.AbstractC0032a;
import a1.InterfaceC1098A;
import com.checkout.components.interfaces.model.contact.Country;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.C5241i;

/* loaded from: classes3.dex */
public final /* synthetic */ class Z implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4624a;

    public /* synthetic */ Z(int i10) {
        this.f4624a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence a2;
        switch (this.f4624a) {
            case 0:
                ((Long) obj).longValue();
                return Unit.INSTANCE;
            case 1:
                return Boolean.valueOf(!(((M0.w) obj).f10034i == 2));
            case 2:
                String it = (String) obj;
                Intrinsics.d(it, "it");
                return Unit.INSTANCE;
            case 3:
                String it2 = (String) obj;
                Intrinsics.d(it2, "it");
                return Unit.INSTANCE;
            case 4:
                Pair it3 = (Pair) obj;
                Intrinsics.d(it3, "it");
                String str = (String) it3.getFirst();
                if (it3.getSecond() == null) {
                    return str;
                }
                return str + '=' + String.valueOf(it3.getSecond());
            case 5:
                InterfaceC1098A semantics = (InterfaceC1098A) obj;
                Intrinsics.d(semantics, "$this$semantics");
                a1.y.a(semantics);
                return Unit.INSTANCE;
            case 6:
                CharSequence it4 = (CharSequence) obj;
                Intrinsics.d(it4, "it");
                return Integer.valueOf(it4.length());
            case 7:
                Fi.v it5 = (Fi.v) obj;
                Intrinsics.d(it5, "it");
                return Integer.valueOf(it5.f5248a.length());
            case 8:
                return Unit.INSTANCE;
            case 9:
                return Unit.INSTANCE;
            case 10:
                return Unit.INSTANCE;
            case 11:
                return Unit.INSTANCE;
            case 12:
                throw AbstractC0032a.d(obj);
            case 13:
                throw AbstractC0032a.d(obj);
            case 14:
                throw AbstractC0032a.d(obj);
            case 15:
                throw AbstractC0032a.d(obj);
            case 16:
                return Unit.INSTANCE;
            case 17:
                InterfaceC1098A semantics2 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics2, "$this$semantics");
                a1.y.a(semantics2);
                return Unit.INSTANCE;
            case 18:
                InterfaceC1098A semantics3 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics3, "$this$semantics");
                a1.y.a(semantics3);
                return Unit.INSTANCE;
            case 19:
                InterfaceC1098A semantics4 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics4, "$this$semantics");
                a1.y.a(semantics4);
                return Unit.INSTANCE;
            case 20:
                ((Integer) obj).getClass();
                return null;
            case 21:
                return Unit.INSTANCE;
            case 22:
                List list = (List) obj;
                return new K.s(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 23:
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                C5241i Json = (C5241i) obj;
                Intrinsics.d(Json, "$this$Json");
                Json.f57795a = true;
                Json.f57798d = true;
                Json.f57800f = true;
                Json.f57801g = true;
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                a2 = Country.a((char[]) obj);
                return a2;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                v9.n it6 = (v9.n) obj;
                Intrinsics.d(it6, "it");
                return Integer.valueOf(it6.f56751a);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Map.Entry DelegatingMutableSet = (Map.Entry) obj;
                Intrinsics.d(DelegatingMutableSet, "$this$DelegatingMutableSet");
                return new Mi.j(0, ((Mi.e) DelegatingMutableSet.getKey()).f10328a, DelegatingMutableSet.getValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Map.Entry DelegatingMutableSet2 = (Map.Entry) obj;
                Intrinsics.d(DelegatingMutableSet2, "$this$DelegatingMutableSet");
                return new Mi.j(0, io.sentry.config.a.v((String) DelegatingMutableSet2.getKey()), DelegatingMutableSet2.getValue());
            default:
                Mi.e DelegatingMutableSet3 = (Mi.e) obj;
                Intrinsics.d(DelegatingMutableSet3, "$this$DelegatingMutableSet");
                return DelegatingMutableSet3.f10328a;
        }
    }

    public /* synthetic */ Z(int i10, K.n nVar) {
        this.f4624a = 23;
    }
}
