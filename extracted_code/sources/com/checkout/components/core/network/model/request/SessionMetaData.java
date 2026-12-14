package com.checkout.components.core.network.model.request;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/checkout/components/core/network/model/request/SessionMetaData;", "", "Lcom/checkout/components/core/network/model/request/InternalPlatform;", "internalPlatform", "Lcom/checkout/components/core/network/model/request/RedirectContext;", "redirectContext", "<init>", "(Lcom/checkout/components/core/network/model/request/InternalPlatform;Lcom/checkout/components/core/network/model/request/RedirectContext;)V", "copy", "(Lcom/checkout/components/core/network/model/request/InternalPlatform;Lcom/checkout/components/core/network/model/request/RedirectContext;)Lcom/checkout/components/core/network/model/request/SessionMetaData;", "a", "Lcom/checkout/components/core/network/model/request/InternalPlatform;", "getInternalPlatform", "()Lcom/checkout/components/core/network/model/request/InternalPlatform;", "getInternalPlatform$annotations", "()V", "b", "Lcom/checkout/components/core/network/model/request/RedirectContext;", "getRedirectContext", "()Lcom/checkout/components/core/network/model/request/RedirectContext;", "getRedirectContext$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SessionMetaData {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final InternalPlatform internalPlatform;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final RedirectContext redirectContext;

    public SessionMetaData(@InterfaceC0529o(name = "internal_platform") InternalPlatform internalPlatform, @InterfaceC0529o(name = "redirect_context") RedirectContext redirectContext) {
        Intrinsics.d(internalPlatform, "internalPlatform");
        this.internalPlatform = internalPlatform;
        this.redirectContext = redirectContext;
    }

    @InterfaceC0529o(name = "internal_platform")
    public static /* synthetic */ void getInternalPlatform$annotations() {
    }

    @InterfaceC0529o(name = "redirect_context")
    public static /* synthetic */ void getRedirectContext$annotations() {
    }

    public final SessionMetaData copy(@InterfaceC0529o(name = "internal_platform") InternalPlatform internalPlatform, @InterfaceC0529o(name = "redirect_context") RedirectContext redirectContext) {
        Intrinsics.d(internalPlatform, "internalPlatform");
        return new SessionMetaData(internalPlatform, redirectContext);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionMetaData)) {
            return false;
        }
        SessionMetaData sessionMetaData = (SessionMetaData) obj;
        return Intrinsics.areEqual(this.internalPlatform, sessionMetaData.internalPlatform) && Intrinsics.areEqual(this.redirectContext, sessionMetaData.redirectContext);
    }

    public final int hashCode() {
        int hashCode = this.internalPlatform.hashCode() * 31;
        RedirectContext redirectContext = this.redirectContext;
        return hashCode + (redirectContext == null ? 0 : redirectContext.hashCode());
    }

    public final String toString() {
        return "SessionMetaData(internalPlatform=" + this.internalPlatform + ", redirectContext=" + this.redirectContext + ")";
    }

    public /* synthetic */ SessionMetaData(InternalPlatform internalPlatform, RedirectContext redirectContext, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(internalPlatform, (i10 & 2) != 0 ? null : redirectContext);
    }
}
