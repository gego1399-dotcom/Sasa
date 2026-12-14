package J9;

import aa.C1138d;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.rememberme.model.CustomerInfo;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import gl.C3434V;
import gl.a0;
import gl.l0;
import h0.InterfaceC3475b0;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8404a;

    /* renamed from: b, reason: collision with root package name */
    public final B9.c f8405b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f8406c;

    /* renamed from: d, reason: collision with root package name */
    public final K8.c f8407d;

    /* renamed from: e, reason: collision with root package name */
    public final K8.a f8408e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8409f;

    /* renamed from: g, reason: collision with root package name */
    public final l0 f8410g;

    /* renamed from: h, reason: collision with root package name */
    public Pair f8411h;

    /* renamed from: i, reason: collision with root package name */
    public final C3434V f8412i;

    public v(boolean z5, B9.c cVar, P9.g gVar, Function1 function1, K8.c cVar2, K8.a aVar, boolean z6) {
        this.f8404a = z5;
        this.f8405b = cVar;
        this.f8406c = function1;
        this.f8407d = cVar2;
        this.f8408e = aVar;
        this.f8409f = z6;
        l0 c2 = a0.c(a(null, false));
        this.f8410g = c2;
        this.f8412i = new C3434V(c2);
    }

    public static void b(Y9.a aVar) {
        aVar.f18688b.f18696a.setValue("");
        aVar.f18688b.f18698c.setValue(Boolean.FALSE);
    }

    public static boolean c(String str) {
        if (str.length() > 0) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (Character.isDigit(str.charAt(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    public final u a(CustomerInfo customerInfo, boolean z5) {
        B9.c cVar = this.f8405b;
        Lazy lazy = cVar.f1703h;
        L8.a aVar = cVar.f1699d;
        Utils utils = Utils.INSTANCE;
        Country phoneCountry = customerInfo != null ? customerInfo.getPhoneCountry() : null;
        List list = P9.a.f12400a;
        if (!CollectionsKt.D(list, phoneCountry)) {
            phoneCountry = null;
        }
        Country deviceCountry = utils.getDeviceCountry(phoneCountry);
        String email = customerInfo != null ? customerInfo.getEmail() : null;
        if (email == null) {
            email = "";
        }
        String str = (email.length() <= 0 || !Q1.c.f12704a.matcher(email).matches()) ? null : email;
        String phoneNumber = customerInfo != null ? customerInfo.getPhoneNumber() : null;
        if (phoneNumber == null) {
            phoneNumber = "";
        }
        String str2 = c(phoneNumber) ? phoneNumber : null;
        Country phoneCountry2 = customerInfo != null ? customerInfo.getPhoneCountry() : null;
        if (!CollectionsKt.D(list, phoneCountry2)) {
            phoneCountry2 = null;
        }
        boolean z6 = (phoneCountry2 == null || str2 == null) ? false : true;
        boolean z10 = this.f8409f;
        boolean z11 = z10 && str != null;
        boolean z12 = z10 && z6;
        boolean z13 = (str == null || z11) ? false : true;
        boolean z14 = z6 && !z12;
        W9.p a2 = W9.p.a((W9.p) cVar.f1710q.getValue(), null, null, 3);
        W9.e a10 = W9.e.a((W9.e) cVar.f1712s.getValue());
        Y9.a aVar2 = a10.f17818a;
        aVar2.f18687a.f18689a.setValue(str == null ? "" : str);
        b(aVar2);
        W9.e a11 = W9.e.a((W9.e) cVar.f1711r.getValue());
        Y9.a aVar3 = a11.f17818a;
        InterfaceC3475b0 interfaceC3475b0 = aVar3.f18687a.f18689a;
        String str3 = z6 ? str2 : null;
        if (str3 == null) {
            str3 = "";
        }
        interfaceC3475b0.setValue(str3);
        b(aVar3);
        W9.e a12 = W9.e.a((W9.e) cVar.f1715w.getValue());
        Y9.a aVar4 = a12.f17818a;
        aVar4.f18687a.f18689a.setValue(Utils.buildPhoneCountryText$default(utils, deviceCountry, this.f8404a, false, null, 12, null));
        b(aVar4);
        W9.p pVar = (W9.p) cVar.f1713t.getValue();
        C1138d c1138d = (C1138d) aVar.a((Z9.g) lazy.getValue());
        Y9.d b7 = V9.h.b((Z9.g) lazy.getValue());
        W9.p pVar2 = new W9.p(c1138d, b7);
        b7.f18696a.setValue(str != null ? str : "");
        W9.p pVar3 = (W9.p) cVar.u.getValue();
        C1138d c1138d2 = (C1138d) aVar.a((Z9.g) lazy.getValue());
        Y9.d b8 = V9.h.b((Z9.g) lazy.getValue());
        W9.p pVar4 = new W9.p(c1138d2, b8);
        if (z6) {
            b8.f18696a.setValue(Utils.buildPhoneCountryText$default(utils, deviceCountry, this.f8404a, false, null, 8, null) + " " + str2);
        }
        return new u(z5, a2, a10, a11, a12, pVar, pVar2, pVar3, pVar4, cVar.b(cVar.f1696a.a(R.string.cko_form_edit)), z13, z14, z11, z12, deviceCountry);
    }

    public final String d(Function1 function1) {
        O8.a aVar = this.f8405b.f1696a;
        if (function1 == null) {
            function1 = this.f8406c;
        }
        l0 l0Var = this.f8410g;
        String str = (String) ((u) l0Var.getValue()).f8393c.f17818a.f18687a.f18689a.getValue();
        String str2 = (String) ((u) l0Var.getValue()).f8394d.f17818a.f18687a.f18689a.getValue();
        boolean z5 = str.length() > 0 && Q1.c.f12704a.matcher(str).matches();
        boolean c2 = c(str2);
        K8.a aVar2 = this.f8408e;
        if (z5 && c2) {
            try {
                return P9.g.a(str, str2, ((u) l0Var.getValue()).f8403o.getDialingCode());
            } catch (Exception e10) {
                String i10 = j0.f.i(kotlin.jvm.internal.w.f50902a.b(e10.getClass()).v(), " at ", e10 instanceof sl.h ? "JSON serialization of JWT payload" : e10 instanceof IllegalArgumentException ? "Base64 encoding of JWT payload" : "JWT token creation");
                CheckoutError.Request request = new CheckoutError.Request("Could not create JWT token.", CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED, com.checkout.components.interfaces.error.a.f(aVar2, null, null, null, 15));
                if (function1 != null) {
                    function1.invoke(request);
                }
                K8.c.b(this.f8407d, request, i10, 4);
                return null;
            }
        }
        if (!z5) {
            Y9.a aVar3 = ((u) l0Var.getValue()).f8393c.f17818a;
            aVar3.f18688b.f18696a.setValue(aVar.a(R.string.cko_remember_me_invalid_email_error));
            aVar3.f18688b.f18698c.setValue(Boolean.TRUE);
        }
        if (!c2) {
            Y9.a aVar4 = ((u) l0Var.getValue()).f8394d.f17818a;
            aVar4.f18688b.f18696a.setValue(aVar.a(R.string.cko_remember_me_invalid_phone_number_error));
            aVar4.f18688b.f18698c.setValue(Boolean.TRUE);
        }
        if (function1 != null) {
            K8.b bVar = (K8.b) aVar2;
            function1.invoke(new CheckoutError.Submit("Email and/or phone number fields are invalid", CheckoutErrorCode.COMPONENT_INVALID, new CheckoutErrorDetails.Submit(bVar.f9096a, bVar.f9097b, bVar.f9098c)));
        }
        return null;
    }
}
