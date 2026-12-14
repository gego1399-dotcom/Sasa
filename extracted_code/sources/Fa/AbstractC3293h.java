package fa;

import com.checkout.components.interfaces.component.AcceptedCardSchemes;
import com.checkout.components.interfaces.model.CardSchemeName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.paymentsession.PaymentMethod;
import com.checkout.components.interfaces.model.paymentsession.PaymentSession;
import com.checkout.components.ui.model.CardScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import za.i;

/* renamed from: fa.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3293h {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f44650a;

    static {
        Dj.a entries = CardScheme.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((CardScheme) obj) != CardScheme.UNKNOWN) {
                arrayList.add(obj);
            }
        }
        f44650a = arrayList;
    }

    public static final ArrayList a(AcceptedCardSchemes acceptedCardSchemes, PaymentMethodName paymentMethodName, PaymentSession paymentSession, Function1 function1) {
        ArrayList arrayList;
        Object obj;
        List<CardSchemeName> acceptedCardSchemes2;
        Intrinsics.d(paymentMethodName, "paymentMethodName");
        Intrinsics.d(paymentSession, "paymentSession");
        Iterator<T> it = paymentSession.getPaymentMethods().iterator();
        while (true) {
            arrayList = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((PaymentMethod) obj).getType(), paymentMethodName.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String())) {
                break;
            }
        }
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        List list = paymentMethod != null ? (List) function1.invoke(paymentMethod) : null;
        List emptyList = list == null ? CollectionsKt.emptyList() : list;
        Intrinsics.d(emptyList, "<this>");
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = emptyList.iterator();
        while (it2.hasNext()) {
            CardScheme q02 = i.q0((String) it2.next());
            if (q02 != null) {
                arrayList2.add(q02);
            }
        }
        if (paymentMethod == null || list == null) {
            if ((acceptedCardSchemes != null ? acceptedCardSchemes.getAcceptedCardSchemes() : null) == null) {
                return f44650a;
            }
        }
        if (acceptedCardSchemes != null && (acceptedCardSchemes2 = acceptedCardSchemes.getAcceptedCardSchemes()) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it3 = acceptedCardSchemes2.iterator();
            while (it3.hasNext()) {
                CardScheme q03 = i.q0(CardSchemeName.INSTANCE.displayName((CardSchemeName) it3.next()));
                if (q03 != null) {
                    arrayList3.add(q03);
                }
            }
            arrayList = new ArrayList();
            int size = arrayList3.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList3.get(i10);
                i10++;
                if (arrayList2.contains((CardScheme) obj2)) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList == null ? arrayList2 : arrayList;
    }
}
