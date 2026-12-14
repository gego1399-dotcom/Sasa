package G8;

import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.component.CheckoutComponentConfiguration;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.PaymentSessionResponse;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import h1.AbstractC3533l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n implements CheckoutComponentConfiguration {

    /* renamed from: a, reason: collision with root package name */
    public final Context f5615a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5616b;

    /* renamed from: c, reason: collision with root package name */
    public final Environment f5617c;

    /* renamed from: d, reason: collision with root package name */
    public final Locale f5618d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f5619e;

    /* renamed from: f, reason: collision with root package name */
    public final DesignTokens f5620f;

    /* renamed from: g, reason: collision with root package name */
    public final PaymentSessionResponse f5621g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f5622h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f5623i;

    /* renamed from: j, reason: collision with root package name */
    public final o f5624j;

    public n(Context context, String publicKey, Environment environment, Locale locale, Map map, DesignTokens designTokens, PaymentSessionResponse paymentSessionResponse, Map map2, Map map3, o oVar) {
        Intrinsics.d(context, "context");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(environment, "environment");
        this.f5615a = context;
        this.f5616b = publicKey;
        this.f5617c = environment;
        this.f5618d = locale;
        this.f5619e = map;
        this.f5620f = designTokens;
        this.f5621g = paymentSessionResponse;
        this.f5622h = map2;
        this.f5623i = map3;
        this.f5624j = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f5615a, nVar.f5615a) && Intrinsics.areEqual(this.f5616b, nVar.f5616b) && this.f5617c == nVar.f5617c && Intrinsics.areEqual(this.f5618d, nVar.f5618d) && Intrinsics.areEqual(this.f5619e, nVar.f5619e) && Intrinsics.areEqual(this.f5620f, nVar.f5620f) && Intrinsics.areEqual(this.f5621g, nVar.f5621g) && Intrinsics.areEqual(this.f5622h, nVar.f5622h) && Intrinsics.areEqual(this.f5623i, nVar.f5623i) && Intrinsics.areEqual(this.f5624j, nVar.f5624j);
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final DesignTokens getAppearance() {
        return this.f5620f;
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final Context getContext() {
        return this.f5615a;
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final Environment getEnvironment() {
        return this.f5617c;
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final Locale getLocale() {
        return this.f5618d;
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final String getPublicKey() {
        return this.f5616b;
    }

    @Override // com.checkout.components.interfaces.component.CheckoutComponentConfiguration
    public final Map getTranslations() {
        return this.f5619e;
    }

    public final int hashCode() {
        int hashCode = (this.f5617c.hashCode() + android.support.v4.media.session.a.e(this.f5616b, this.f5615a.hashCode() * 31)) * 31;
        Locale locale = this.f5618d;
        int hashCode2 = (hashCode + (locale == null ? 0 : locale.hashCode())) * 31;
        Map map = this.f5619e;
        int hashCode3 = (hashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        DesignTokens designTokens = this.f5620f;
        return this.f5624j.hashCode() + AbstractC3533l.j(AbstractC3533l.j((this.f5621g.hashCode() + ((hashCode3 + (designTokens != null ? designTokens.hashCode() : 0)) * 31)) * 31, 31, this.f5622h), 31, this.f5623i);
    }

    public final String toString() {
        return "Payment(context=" + this.f5615a + ", publicKey=" + this.f5616b + ", environment=" + this.f5617c + ", locale=" + this.f5618d + ", translations=" + this.f5619e + ", appearance=" + this.f5620f + ", paymentSession=" + this.f5621g + ", componentOptions=" + this.f5622h + ", flowCoordinators=" + this.f5623i + ", componentCallback=" + this.f5624j + ")";
    }
}
