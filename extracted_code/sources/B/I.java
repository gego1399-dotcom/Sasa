package B;

import D.C0240m;
import D.C0241n;
import F.EnumC0338i0;
import S0.AbstractC0882q;
import V3.AbstractC0990u;
import com.braze.BrazeUser;
import com.braze.enums.Gender;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.managers.d1;
import com.braze.managers.h1;
import com.braze.models.outgoing.AttributionData;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import com.talabat.R;
import d1.C2836g;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import z0.C5365c;
import z9.C5405b;
import z9.C5407d;

/* loaded from: classes3.dex */
public final /* synthetic */ class I implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1013a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1014b;

    public /* synthetic */ I(int i10, Object obj) {
        this.f1013a = i10;
        this.f1014b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String emailNotificationSubscriptionType$lambda$25;
        String gender$lambda$17;
        HintType hintType;
        Object obj;
        Object value;
        Km.g gVar;
        String forJsonPut$lambda$0;
        switch (this.f1013a) {
            case 0:
                return Float.valueOf(AbstractC0168w0.g(((dl.G) this.f1014b).getCoroutineContext()));
            case 1:
                C0143j0 c0143j0 = (C0143j0) this.f1014b;
                I0 i02 = c0143j0.f1205e;
                c0143j0.f1206f = i02 != null ? ((Number) i02.f1026l.getValue()).longValue() : 0L;
                return Unit.INSTANCE;
            case 2:
                emailNotificationSubscriptionType$lambda$25 = BrazeUser.setEmailNotificationSubscriptionType$lambda$25((NotificationSubscriptionType) this.f1014b);
                return emailNotificationSubscriptionType$lambda$25;
            case 3:
                gender$lambda$17 = BrazeUser.setGender$lambda$17((Gender) this.f1014b);
                return gender$lambda$17;
            case 4:
                D.y0 y0Var = (D.y0) this.f1014b;
                C0241n c0241n = (C0241n) AbstractC0882q.e(y0Var, D.n0.f2971a);
                y0Var.f3045z = c0241n;
                y0Var.f3035A = c0241n != null ? new C0240m(c0241n.f2967a, c0241n.f2968b, c0241n.f2969c, c0241n.f2970d) : null;
                return Unit.INSTANCE;
            case 5:
                String message = ((D7.c) this.f1014b).f3408a.a(R.string.cko_card_expiry_date_incomplete);
                Intrinsics.d(message, "message");
                return new X9.a("ValidationError:1001", message);
            case 6:
                return (F.Y) fl.p.a(((fl.m) this.f1014b).r());
            case 7:
                return Boolean.valueOf(((F.y0) this.f1014b).n);
            case 8:
                return com.braze.dispatch.f.a((com.braze.dispatch.f) this.f1014b);
            case 9:
                H9.l lVar = (H9.l) this.f1014b;
                C5405b c5405b = (C5405b) lVar.f6269A;
                Object value2 = c5405b.f59068d.f45566a.getValue();
                Continuation continuation = null;
                if (((String) value2).length() <= 0) {
                    value2 = null;
                }
                String str = (String) value2;
                if (str != null && (hintType = (HintType) ((C5407d) lVar.f6281y).f59074d.f45566a.getValue()) != null) {
                    Iterator it = ((Iterable) c5405b.f59070f.f45566a.getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((HintItem) obj).getType() == hintType) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    HintItem hintItem = (HintItem) obj;
                    if (hintItem != null) {
                        int ordinal = hintItem.getOrdinal();
                        gl.l0 l0Var = lVar.f6279K;
                        do {
                            value = l0Var.getValue();
                        } while (!l0Var.h(value, G9.g.a((G9.g) value, P9.a.f12401b, true, null, 0, 8)));
                        dl.E0 e02 = lVar.f6278J;
                        if (e02 != null) {
                            e02.b(null);
                        }
                        lVar.f6278J = dl.J.x(androidx.lifecycle.g0.e(lVar), null, null, new v9.q(lVar, ordinal, str, continuation, 1), 3);
                    }
                }
                return Unit.INSTANCE;
            case 10:
                ((AbstractC0990u) this.f1014b).l();
                return Unit.INSTANCE;
            case 11:
                Km.m mVar = (Km.m) this.f1014b;
                if (mVar.n && (gVar = mVar.f9389e) != null) {
                    gVar.start();
                }
                return Unit.INSTANCE;
            case 12:
                return (C5365c) this.f1014b;
            case 13:
                return com.braze.managers.c.a((com.braze.managers.c) this.f1014b);
            case 14:
                return com.braze.managers.g0.b((com.braze.models.dust.g) this.f1014b);
            case 15:
                return com.braze.managers.g0.a((com.braze.models.dust.f) this.f1014b);
            case 16:
                return com.braze.managers.g0.a((com.braze.events.internal.h) this.f1014b);
            case 17:
                return h1.a((d1) this.f1014b);
            case 18:
                return h1.a((com.braze.events.internal.t) this.f1014b);
            case 19:
                return com.braze.managers.j.a((com.braze.managers.j) this.f1014b);
            case 20:
                return com.braze.managers.v0.a((com.braze.models.push.a) this.f1014b);
            case 21:
                return new CheckoutError.Validation("Failed to decode consumer token", CheckoutErrorCode.VALIDATION_FAILED, com.checkout.components.interfaces.error.a.e(((O9.n) this.f1014b).f11255e, null));
            case 22:
                return (C2836g) this.f1014b;
            case 23:
                return new P.w0((EnumC0338i0) this.f1014b, BitmapDescriptorFactory.HUE_RED);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return ((P.Z) this.f1014b).d();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new q1.n(((q1.p) this.f1014b).c());
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                forJsonPut$lambda$0 = AttributionData.forJsonPut$lambda$0((JSONException) this.f1014b);
                return forJsonPut$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.models.outgoing.event.a.b((com.braze.models.q) this.f1014b);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                ((T9.d) this.f1014b).a("", null);
                return Unit.INSTANCE;
            default:
                return ((W.e) this.f1014b).v();
        }
    }
}
