package com.checkout.components.rememberme.model;

import A.B;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"com/checkout/components/rememberme/model/RememberMeScreen$WebViewDialog", "Lcom/checkout/components/rememberme/model/f;", "Companion", "$serializer", "com/checkout/components/rememberme/model/e", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RememberMeScreen$WebViewDialog extends f {
    public static final e Companion = new e();

    /* renamed from: b, reason: collision with root package name */
    public final String f26382b;

    public /* synthetic */ RememberMeScreen$WebViewDialog(int i10, String str) {
        if (1 == (i10 & 1)) {
            this.f26382b = str;
        } else {
            AbstractC5155i0.j(i10, 1, RememberMeScreen$WebViewDialog$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RememberMeScreen$WebViewDialog) && Intrinsics.areEqual(this.f26382b, ((RememberMeScreen$WebViewDialog) obj).f26382b);
    }

    public final int hashCode() {
        return this.f26382b.hashCode();
    }

    public final String toString() {
        return B.m("WebViewDialog(url=", this.f26382b, ")");
    }
}
