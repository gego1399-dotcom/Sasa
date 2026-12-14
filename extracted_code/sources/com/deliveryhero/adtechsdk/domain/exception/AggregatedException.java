package com.deliveryhero.adtechsdk.domain.exception;

import Rh.C;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/exception/AggregatedException;", "", "errors", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "<init>", "(Ljava/util/List;)V", "message", "", "getMessage", "()Ljava/lang/String;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AggregatedException extends Throwable {
    private final List<AdtechSDKError> errors;

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedException(List<? extends AdtechSDKError> errors) {
        Intrinsics.d(errors, "errors");
        this.errors = errors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_message_$lambda$0(AdtechSDKError it) {
        Intrinsics.d(it, "it");
        return C.p(", Error: ", it.getMessage());
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return C.p("One or more operations have failed", CollectionsKt.T(this.errors, "", null, null, new K0(15), 30));
    }
}
