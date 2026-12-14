package com.checkout.components.rememberme.model;

import A.B;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"com/checkout/components/rememberme/model/SaveCardScreen$WebViewDialog", "Lcom/checkout/components/rememberme/model/k;", "Companion", "$serializer", "com/checkout/components/rememberme/model/j", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SaveCardScreen$WebViewDialog extends k {
    public static final j Companion = new j();

    /* renamed from: b, reason: collision with root package name */
    public final String f26383b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26384c;

    public /* synthetic */ SaveCardScreen$WebViewDialog(int i10, String str, String str2) {
        if (1 != (i10 & 1)) {
            AbstractC5155i0.j(i10, 1, SaveCardScreen$WebViewDialog$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f26383b = str;
        if ((i10 & 2) == 0) {
            this.f26384c = "";
        } else {
            this.f26384c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaveCardScreen$WebViewDialog)) {
            return false;
        }
        SaveCardScreen$WebViewDialog saveCardScreen$WebViewDialog = (SaveCardScreen$WebViewDialog) obj;
        return Intrinsics.areEqual(this.f26383b, saveCardScreen$WebViewDialog.f26383b) && Intrinsics.areEqual(this.f26384c, saveCardScreen$WebViewDialog.f26384c);
    }

    public final int hashCode() {
        return this.f26384c.hashCode() + (this.f26383b.hashCode() * 31);
    }

    public final String toString() {
        return B.o("WebViewDialog(url=", this.f26383b, ", title=", this.f26384c, ")");
    }

    public SaveCardScreen$WebViewDialog(String url) {
        Intrinsics.d(url, "url");
        this.f26383b = url;
        this.f26384c = "";
    }
}
