package com.deliveryhero.adtechsdk.domain.processor;

import A.B;
import Rj.InterfaceC0851g;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "", "maxRetries", "", "delayFactorMills", "", "retryIf", "Lkotlin/Function2;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "", "<init>", "(IJLkotlin/jvm/functions/Function2;)V", "getMaxRetries", "()I", "getDelayFactorMills", "()J", "getRetryIf", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BackoffOptions {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* renamed from: default, reason: not valid java name */
    private static final BackoffOptions f0default;
    private static final InterfaceC0851g defaultRetryCondition;
    private static final List<Integer> statusCodesWorthRetrying;
    private final long delayFactorMills;
    private final int maxRetries;
    private final Function2 retryIf;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions$Companion;", "", "<init>", "()V", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", UiComponentContainer.RESULT_ERROR, "", "retryNumber", "", "httpRequestRetryCondition", "(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;I)Z", "", "statusCodesWorthRetrying", "Ljava/util/List;", "getStatusCodesWorthRetrying", "()Ljava/util/List;", "Lkotlin/reflect/KFunction2;", "defaultRetryCondition", "LRj/g;", "getDefaultRetryCondition", "()LRj/g;", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "default", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "getDefault", "()Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean httpRequestRetryCondition(AdtechSDKError error, int retryNumber) {
            if (error instanceof AdtechSDKError.NetworkTransportError) {
                return true;
            }
            if (error instanceof AdtechSDKError.HttpError) {
                return getStatusCodesWorthRetrying().contains(Integer.valueOf(((AdtechSDKError.HttpError) error).getStatusCode()));
            }
            return false;
        }

        public final BackoffOptions getDefault() {
            return BackoffOptions.f0default;
        }

        public final InterfaceC0851g getDefaultRetryCondition() {
            return BackoffOptions.defaultRetryCondition;
        }

        public final List<Integer> getStatusCodesWorthRetrying() {
            return BackoffOptions.statusCodesWorthRetrying;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        statusCodesWorthRetrying = CollectionsKt.listOf(408, 502, 503, 504);
        BackoffOptions$Companion$defaultRetryCondition$1 backoffOptions$Companion$defaultRetryCondition$1 = new BackoffOptions$Companion$defaultRetryCondition$1(companion);
        defaultRetryCondition = backoffOptions$Companion$defaultRetryCondition$1;
        f0default = new BackoffOptions(3, 200L, backoffOptions$Companion$defaultRetryCondition$1);
    }

    public BackoffOptions(int i10, long j10, Function2 retryIf) {
        Intrinsics.d(retryIf, "retryIf");
        this.maxRetries = i10;
        this.delayFactorMills = j10;
        this.retryIf = retryIf;
    }

    public static /* synthetic */ BackoffOptions copy$default(BackoffOptions backoffOptions, int i10, long j10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = backoffOptions.maxRetries;
        }
        if ((i11 & 2) != 0) {
            j10 = backoffOptions.delayFactorMills;
        }
        if ((i11 & 4) != 0) {
            function2 = backoffOptions.retryIf;
        }
        return backoffOptions.copy(i10, j10, function2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    /* renamed from: component2, reason: from getter */
    public final long getDelayFactorMills() {
        return this.delayFactorMills;
    }

    /* renamed from: component3, reason: from getter */
    public final Function2 getRetryIf() {
        return this.retryIf;
    }

    public final BackoffOptions copy(int maxRetries, long delayFactorMills, Function2 retryIf) {
        Intrinsics.d(retryIf, "retryIf");
        return new BackoffOptions(maxRetries, delayFactorMills, retryIf);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackoffOptions)) {
            return false;
        }
        BackoffOptions backoffOptions = (BackoffOptions) other;
        return this.maxRetries == backoffOptions.maxRetries && this.delayFactorMills == backoffOptions.delayFactorMills && Intrinsics.areEqual(this.retryIf, backoffOptions.retryIf);
    }

    public final long getDelayFactorMills() {
        return this.delayFactorMills;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final Function2 getRetryIf() {
        return this.retryIf;
    }

    public int hashCode() {
        return this.retryIf.hashCode() + B.f(Integer.hashCode(this.maxRetries) * 31, 31, this.delayFactorMills);
    }

    public String toString() {
        return "BackoffOptions(maxRetries=" + this.maxRetries + ", delayFactorMills=" + this.delayFactorMills + ", retryIf=" + this.retryIf + ")";
    }

    public /* synthetic */ BackoffOptions(int i10, long j10, Function2 function2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, j10, (i11 & 4) != 0 ? (Function2) defaultRetryCondition : function2);
    }
}
