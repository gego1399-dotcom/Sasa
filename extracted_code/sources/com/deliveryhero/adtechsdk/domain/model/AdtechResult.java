package com.deliveryhero.adtechsdk.domain.model;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0007J?\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0001\u0010\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\f0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\f0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0001\u0002\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "", "<init>", "()V", "onSuccess", "action", "Lkotlin/Function1;", "", "onFailure", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "fold", "TFold", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Success", "Failure", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Failure;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class AdtechResult<T> {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Failure;", "T", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", UiComponentContainer.RESULT_ERROR, "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;)V", "getError", "()Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure<T> extends AdtechResult<T> {
        private final AdtechSDKError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(AdtechSDKError error) {
            super(null);
            Intrinsics.d(error, "error");
            this.error = error;
        }

        public final AdtechSDKError getError() {
            return this.error;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;", "T", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success<T> extends AdtechResult<T> {
        private final T data;

        public Success(T t9) {
            super(null);
            this.data = t9;
        }

        public final T getData() {
            return this.data;
        }
    }

    public /* synthetic */ AdtechResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final <TFold> TFold fold(Function1<? super T, ? extends TFold> onSuccess, Function1<? super AdtechSDKError, ? extends TFold> onFailure) {
        Intrinsics.d(onSuccess, "onSuccess");
        Intrinsics.d(onFailure, "onFailure");
        if (this instanceof Success) {
            return onSuccess.invoke((Object) ((Success) this).getData());
        }
        if (this instanceof Failure) {
            return onFailure.invoke(((Failure) this).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final AdtechResult<T> onFailure(Function1<? super AdtechSDKError, Unit> action) {
        Intrinsics.d(action, "action");
        if (this instanceof Failure) {
            action.invoke(((Failure) this).getError());
        }
        return this;
    }

    public final AdtechResult<T> onSuccess(Function1<? super T, Unit> action) {
        Intrinsics.d(action, "action");
        if (this instanceof Success) {
            action.invoke((Object) ((Success) this).getData());
        }
        return this;
    }

    private AdtechResult() {
    }
}
