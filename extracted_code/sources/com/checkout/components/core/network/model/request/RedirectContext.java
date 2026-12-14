package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/checkout/components/core/network/model/request/RedirectContext;", "", "", "scheme", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "appIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/RedirectContext;", "c", "Ljava/lang/String;", "getAppIdentifier", "()Ljava/lang/String;", "getAppIdentifier$annotations", "()V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RedirectContext {

    /* renamed from: a, reason: collision with root package name */
    public final String f25784a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25785b;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String appIdentifier;

    public RedirectContext(String scheme, String host, @InterfaceC0529o(name = "app_identifier") String appIdentifier) {
        Intrinsics.d(scheme, "scheme");
        Intrinsics.d(host, "host");
        Intrinsics.d(appIdentifier, "appIdentifier");
        this.f25784a = scheme;
        this.f25785b = host;
        this.appIdentifier = appIdentifier;
    }

    @InterfaceC0529o(name = "app_identifier")
    public static /* synthetic */ void getAppIdentifier$annotations() {
    }

    public final RedirectContext copy(String scheme, String host, @InterfaceC0529o(name = "app_identifier") String appIdentifier) {
        Intrinsics.d(scheme, "scheme");
        Intrinsics.d(host, "host");
        Intrinsics.d(appIdentifier, "appIdentifier");
        return new RedirectContext(scheme, host, appIdentifier);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedirectContext)) {
            return false;
        }
        RedirectContext redirectContext = (RedirectContext) obj;
        return Intrinsics.areEqual(this.f25784a, redirectContext.f25784a) && Intrinsics.areEqual(this.f25785b, redirectContext.f25785b) && Intrinsics.areEqual(this.appIdentifier, redirectContext.appIdentifier);
    }

    public final int hashCode() {
        return this.appIdentifier.hashCode() + C.e(this.f25784a.hashCode() * 31, 31, this.f25785b);
    }

    public final String toString() {
        return B.q(f.p("RedirectContext(scheme=", this.f25784a, ", host=", this.f25785b, ", appIdentifier="), this.appIdentifier, ")");
    }
}
