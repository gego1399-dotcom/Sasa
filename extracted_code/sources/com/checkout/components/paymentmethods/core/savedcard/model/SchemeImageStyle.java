package com.checkout.components.paymentmethods.core.savedcard.model;

import Z9.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;", "", "LZ9/c;", "defaultScheme", "localScheme", "<init>", "(LZ9/c;LZ9/c;)V", "component1", "()LZ9/c;", "component2", "copy", "(LZ9/c;LZ9/c;)Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "LZ9/c;", "getDefaultScheme", "getLocalScheme", "payment-methods-core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SchemeImageStyle {
    public static final int $stable = 0;
    private final c defaultScheme;
    private final c localScheme;

    public SchemeImageStyle(c defaultScheme, c cVar) {
        Intrinsics.d(defaultScheme, "defaultScheme");
        this.defaultScheme = defaultScheme;
        this.localScheme = cVar;
    }

    public static /* synthetic */ SchemeImageStyle copy$default(SchemeImageStyle schemeImageStyle, c cVar, c cVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = schemeImageStyle.defaultScheme;
        }
        if ((i10 & 2) != 0) {
            cVar2 = schemeImageStyle.localScheme;
        }
        return schemeImageStyle.copy(cVar, cVar2);
    }

    /* renamed from: component1, reason: from getter */
    public final c getDefaultScheme() {
        return this.defaultScheme;
    }

    /* renamed from: component2, reason: from getter */
    public final c getLocalScheme() {
        return this.localScheme;
    }

    public final SchemeImageStyle copy(c defaultScheme, c localScheme) {
        Intrinsics.d(defaultScheme, "defaultScheme");
        return new SchemeImageStyle(defaultScheme, localScheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchemeImageStyle)) {
            return false;
        }
        SchemeImageStyle schemeImageStyle = (SchemeImageStyle) other;
        return Intrinsics.areEqual(this.defaultScheme, schemeImageStyle.defaultScheme) && Intrinsics.areEqual(this.localScheme, schemeImageStyle.localScheme);
    }

    public final c getDefaultScheme() {
        return this.defaultScheme;
    }

    public final c getLocalScheme() {
        return this.localScheme;
    }

    public int hashCode() {
        int hashCode = this.defaultScheme.hashCode() * 31;
        c cVar = this.localScheme;
        return hashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "SchemeImageStyle(defaultScheme=" + this.defaultScheme + ", localScheme=" + this.localScheme + ")";
    }

    public /* synthetic */ SchemeImageStyle(c cVar, c cVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i10 & 2) != 0 ? null : cVar2);
    }
}
