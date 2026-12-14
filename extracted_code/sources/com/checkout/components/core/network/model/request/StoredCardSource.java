package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/checkout/components/core/network/model/request/StoredCardSource;", "", "", "instrumentReference", "cvvToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/StoredCardSource;", "a", "Ljava/lang/String;", "getInstrumentReference", "()Ljava/lang/String;", "getInstrumentReference$annotations", "()V", "b", "getCvvToken", "getCvvToken$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoredCardSource {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String instrumentReference;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String cvvToken;

    public StoredCardSource(@InterfaceC0529o(name = "instrument_reference") String instrumentReference, @InterfaceC0529o(name = "cvv") String str) {
        Intrinsics.d(instrumentReference, "instrumentReference");
        this.instrumentReference = instrumentReference;
        this.cvvToken = str;
    }

    @InterfaceC0529o(name = "cvv")
    public static /* synthetic */ void getCvvToken$annotations() {
    }

    @InterfaceC0529o(name = "instrument_reference")
    public static /* synthetic */ void getInstrumentReference$annotations() {
    }

    public final StoredCardSource copy(@InterfaceC0529o(name = "instrument_reference") String instrumentReference, @InterfaceC0529o(name = "cvv") String cvvToken) {
        Intrinsics.d(instrumentReference, "instrumentReference");
        return new StoredCardSource(instrumentReference, cvvToken);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoredCardSource)) {
            return false;
        }
        StoredCardSource storedCardSource = (StoredCardSource) obj;
        return Intrinsics.areEqual(this.instrumentReference, storedCardSource.instrumentReference) && Intrinsics.areEqual(this.cvvToken, storedCardSource.cvvToken);
    }

    public final int hashCode() {
        int hashCode = this.instrumentReference.hashCode() * 31;
        String str = this.cvvToken;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return B.o("StoredCardSource(instrumentReference=", this.instrumentReference, ", cvvToken=", this.cvvToken, ")");
    }

    public /* synthetic */ StoredCardSource(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }
}
