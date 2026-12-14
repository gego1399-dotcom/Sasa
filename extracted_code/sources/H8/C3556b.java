package h8;

import A.B;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$ActionRequired;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$Approved;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$Declined;
import com.checkout.components.core.network.model.response.PaymentAction$Redirect;
import com.checkout.components.core.network.model.response.PaymentAction$ThreeDS;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.paymentsession.PaymentAction;
import com.checkout.components.interfaces.model.paymentsession.PaymentSessionSubmissionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l8.EnumC4145a;
import l8.c;
import l8.e;

/* renamed from: h8.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3556b implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public static final List f46170a = CollectionsKt.listOf("3ds", "redirect");

    public static l8.b b(PaymentSessionSubmissionResult from) {
        Object obj;
        Object obj2;
        Object obj3;
        c paymentAction$Redirect;
        EnumC4145a enumC4145a;
        int collectionSizeOrDefault;
        Intrinsics.d(from, "from");
        String type = from.getType();
        Iterator<T> it = PaymentMethodName.INSTANCE.getEntries().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (Intrinsics.areEqual(((PaymentMethodName) obj2).getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), type)) {
                break;
            }
        }
        PaymentMethodName paymentMethodName = (PaymentMethodName) obj2;
        if (paymentMethodName == null) {
            paymentMethodName = new PaymentMethodName(type);
        }
        String status = from.getStatus();
        Dj.b bVar = e.f51347c;
        bVar.getClass();
        C4073c c4073c = new C4073c(bVar);
        while (true) {
            if (!c4073c.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = c4073c.next();
            if (Intrinsics.areEqual(((e) obj3).f51348a, status)) {
                break;
            }
        }
        e eVar = (e) obj3;
        if (eVar == null) {
            Dj.b bVar2 = e.f51347c;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(bVar2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            bVar2.getClass();
            C4073c c4073c2 = new C4073c(bVar2);
            while (c4073c2.hasNext()) {
                arrayList.add(((e) c4073c2.next()).f51348a);
            }
            throw new IllegalArgumentException("Unknown payment status: '" + status + "'. Valid statuses are: " + arrayList);
        }
        int i10 = AbstractC3555a.f46169a[eVar.ordinal()];
        if (i10 == 1) {
            String id2 = from.getId();
            PaymentAction action = from.getAction();
            if (action == null) {
                throw new IllegalArgumentException("Action is required when status is 'Action Required' but action was null");
            }
            String type2 = action.getType();
            List list = f46170a;
            if (Intrinsics.areEqual(type2, list.get(0))) {
                String url = action.getUrl();
                paymentAction$Redirect = new PaymentAction$ThreeDS(url != null ? url : "");
            } else {
                if (!Intrinsics.areEqual(type2, list.get(1))) {
                    throw new IllegalArgumentException(B.m("Unknown payment action type: '", action.getType(), "'. Valid action types are: [3ds, redirect]"));
                }
                String url2 = action.getUrl();
                paymentAction$Redirect = new PaymentAction$Redirect(url2 != null ? url2 : "");
            }
            return new PayPaymentSessionResponse$ActionRequired(id2, paymentMethodName, paymentAction$Redirect, eVar);
        }
        if (i10 == 2) {
            return new PayPaymentSessionResponse$Approved(from.getId(), paymentMethodName, eVar);
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String id3 = from.getId();
        String declineReason = from.getDeclineReason();
        if (declineReason == null || StringsKt.G1(declineReason)) {
            enumC4145a = EnumC4145a.f51341b;
        } else {
            Dj.b bVar3 = EnumC4145a.f51343d;
            bVar3.getClass();
            C4073c c4073c3 = new C4073c(bVar3);
            while (true) {
                if (!c4073c3.hasNext()) {
                    break;
                }
                Object next = c4073c3.next();
                if (Intrinsics.areEqual(((EnumC4145a) next).f51344a, declineReason)) {
                    obj = next;
                    break;
                }
            }
            enumC4145a = (EnumC4145a) obj;
            if (enumC4145a == null) {
                enumC4145a = EnumC4145a.f51341b;
            }
        }
        return new PayPaymentSessionResponse$Declined(id3, paymentMethodName, enumC4145a, eVar);
    }

    @Override // L8.a
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((PaymentSessionSubmissionResult) obj);
    }
}
