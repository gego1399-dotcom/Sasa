package p8;

import G8.o;
import android.content.Context;
import com.checkout.components.rememberme.CheckoutRememberMe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import q1.t;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Map f53870a;

    /* renamed from: b, reason: collision with root package name */
    public final c f53871b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f53872c;

    /* renamed from: d, reason: collision with root package name */
    public final t f53873d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f53874e;

    /* renamed from: f, reason: collision with root package name */
    public final o f53875f;

    /* renamed from: g, reason: collision with root package name */
    public final K8.b f53876g;

    /* renamed from: h, reason: collision with root package name */
    public final CheckoutRememberMe f53877h;

    /* renamed from: i, reason: collision with root package name */
    public final C4479d f53878i;

    /* renamed from: j, reason: collision with root package name */
    public final K8.c f53879j;

    /* renamed from: k, reason: collision with root package name */
    public final J8.a f53880k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f53881l;

    public d(LinkedHashMap components, c style, Context context, t tVar, Map map, o oVar, K8.b bVar, CheckoutRememberMe checkoutRememberMe, C4479d selection, C4910c c4910c, J8.a aVar, boolean z5) {
        Intrinsics.d(components, "components");
        Intrinsics.d(style, "style");
        Intrinsics.d(context, "context");
        Intrinsics.d(selection, "selection");
        this.f53870a = components;
        this.f53871b = style;
        this.f53872c = context;
        this.f53873d = tVar;
        this.f53874e = map;
        this.f53875f = oVar;
        this.f53876g = bVar;
        this.f53877h = checkoutRememberMe;
        this.f53878i = selection;
        this.f53879j = c4910c;
        this.f53880k = aVar;
        this.f53881l = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f53870a, dVar.f53870a) && Intrinsics.areEqual(this.f53871b, dVar.f53871b) && Intrinsics.areEqual(this.f53872c, dVar.f53872c) && this.f53873d == dVar.f53873d && Intrinsics.areEqual(this.f53874e, dVar.f53874e) && Intrinsics.areEqual(this.f53875f, dVar.f53875f) && Intrinsics.areEqual(this.f53876g, dVar.f53876g) && Intrinsics.areEqual(this.f53877h, dVar.f53877h) && Intrinsics.areEqual(this.f53878i, dVar.f53878i) && Intrinsics.areEqual(this.f53879j, dVar.f53879j) && Intrinsics.areEqual(this.f53880k, dVar.f53880k) && this.f53881l == dVar.f53881l;
    }

    public final int hashCode() {
        int hashCode = (this.f53873d.hashCode() + ((this.f53872c.hashCode() + ((this.f53871b.hashCode() + (this.f53870a.hashCode() * 31)) * 31)) * 31)) * 31;
        Map map = this.f53874e;
        int hashCode2 = (this.f53876g.hashCode() + ((this.f53875f.hashCode() + ((hashCode + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31;
        CheckoutRememberMe checkoutRememberMe = this.f53877h;
        int hashCode3 = (this.f53878i.hashCode() + ((hashCode2 + (checkoutRememberMe == null ? 0 : checkoutRememberMe.hashCode())) * 31)) * 31;
        K8.c cVar = this.f53879j;
        int hashCode4 = (hashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        J8.a aVar = this.f53880k;
        return Boolean.hashCode(this.f53881l) + ((hashCode4 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "FlowComponentConfig(components=" + this.f53870a + ", style=" + this.f53871b + ", context=" + this.f53872c + ", layoutDirection=" + this.f53873d + ", translation=" + this.f53874e + ", componentCallback=" + this.f53875f + ", logDetails=" + this.f53876g + ", rememberMe=" + this.f53877h + ", selection=" + this.f53878i + ", logger=" + this.f53879j + ", hostActivityProvider=" + this.f53880k + ", storedCardsWithRememberMeEnabled=" + this.f53881l + ")";
    }
}
