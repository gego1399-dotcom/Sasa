package com.checkout.components.interfaces.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JH\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0015¨\u0006-"}, d2 = {"Lcom/checkout/components/interfaces/model/TokenizationResult;", "", "", "type", "Lcom/checkout/components/interfaces/model/TokenDetails;", "data", "Lcom/checkout/components/interfaces/model/CardMetadata;", "cardMetadata", "preferredScheme", "", "storeForFutureUse", "<init>", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/TokenDetails;Lcom/checkout/components/interfaces/model/CardMetadata;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/checkout/components/interfaces/model/TokenDetails;", "component3", "()Lcom/checkout/components/interfaces/model/CardMetadata;", "component4", "component5", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/TokenDetails;Lcom/checkout/components/interfaces/model/CardMetadata;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/checkout/components/interfaces/model/TokenizationResult;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType", "b", "Lcom/checkout/components/interfaces/model/TokenDetails;", "getData", "c", "Lcom/checkout/components/interfaces/model/CardMetadata;", "getCardMetadata", "d", "getPreferredScheme", "e", "Ljava/lang/Boolean;", "getStoreForFutureUse", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TokenizationResult {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String type;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TokenDetails data;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CardMetadata cardMetadata;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String preferredScheme;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Boolean storeForFutureUse;

    public TokenizationResult(String type, TokenDetails data, CardMetadata cardMetadata, String str, Boolean bool) {
        Intrinsics.d(type, "type");
        Intrinsics.d(data, "data");
        this.type = type;
        this.data = data;
        this.cardMetadata = cardMetadata;
        this.preferredScheme = str;
        this.storeForFutureUse = bool;
    }

    public static /* synthetic */ TokenizationResult copy$default(TokenizationResult tokenizationResult, String str, TokenDetails tokenDetails, CardMetadata cardMetadata, String str2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tokenizationResult.type;
        }
        if ((i10 & 2) != 0) {
            tokenDetails = tokenizationResult.data;
        }
        if ((i10 & 4) != 0) {
            cardMetadata = tokenizationResult.cardMetadata;
        }
        if ((i10 & 8) != 0) {
            str2 = tokenizationResult.preferredScheme;
        }
        if ((i10 & 16) != 0) {
            bool = tokenizationResult.storeForFutureUse;
        }
        Boolean bool2 = bool;
        CardMetadata cardMetadata2 = cardMetadata;
        return tokenizationResult.copy(str, tokenDetails, cardMetadata2, str2, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final TokenDetails getData() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final CardMetadata getCardMetadata() {
        return this.cardMetadata;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPreferredScheme() {
        return this.preferredScheme;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getStoreForFutureUse() {
        return this.storeForFutureUse;
    }

    public final TokenizationResult copy(String type, TokenDetails data, CardMetadata cardMetadata, String preferredScheme, Boolean storeForFutureUse) {
        Intrinsics.d(type, "type");
        Intrinsics.d(data, "data");
        return new TokenizationResult(type, data, cardMetadata, preferredScheme, storeForFutureUse);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenizationResult)) {
            return false;
        }
        TokenizationResult tokenizationResult = (TokenizationResult) other;
        return Intrinsics.areEqual(this.type, tokenizationResult.type) && Intrinsics.areEqual(this.data, tokenizationResult.data) && Intrinsics.areEqual(this.cardMetadata, tokenizationResult.cardMetadata) && Intrinsics.areEqual(this.preferredScheme, tokenizationResult.preferredScheme) && Intrinsics.areEqual(this.storeForFutureUse, tokenizationResult.storeForFutureUse);
    }

    public final CardMetadata getCardMetadata() {
        return this.cardMetadata;
    }

    public final TokenDetails getData() {
        return this.data;
    }

    public final String getPreferredScheme() {
        return this.preferredScheme;
    }

    public final Boolean getStoreForFutureUse() {
        return this.storeForFutureUse;
    }

    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int hashCode = (this.data.hashCode() + (this.type.hashCode() * 31)) * 31;
        CardMetadata cardMetadata = this.cardMetadata;
        int hashCode2 = (hashCode + (cardMetadata == null ? 0 : cardMetadata.hashCode())) * 31;
        String str = this.preferredScheme;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.storeForFutureUse;
        return hashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "TokenizationResult(type=" + this.type + ", data=" + this.data + ", cardMetadata=" + this.cardMetadata + ", preferredScheme=" + this.preferredScheme + ", storeForFutureUse=" + this.storeForFutureUse + ")";
    }

    public /* synthetic */ TokenizationResult(String str, TokenDetails tokenDetails, CardMetadata cardMetadata, String str2, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, tokenDetails, cardMetadata, str2, (i10 & 16) != 0 ? null : bool);
    }
}
