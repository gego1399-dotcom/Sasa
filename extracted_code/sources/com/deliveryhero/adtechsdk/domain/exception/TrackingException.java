package com.deliveryhero.adtechsdk.domain.exception;

import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/exception/TrackingException;", "", "errors", "", "Lkotlin/Pair;", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "<init>", "(Ljava/util/List;)V", "message", "", "getMessage", "()Ljava/lang/String;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TrackingException extends Throwable {
    private final List<Pair<AdTracker, AdtechSDKError>> errors;

    /* JADX WARN: Multi-variable type inference failed */
    public TrackingException(List<? extends Pair<AdTracker, ? extends AdtechSDKError>> errors) {
        Intrinsics.d(errors, "errors");
        this.errors = errors;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Iterator<T> it = this.errors.iterator();
        String str = "One or more trackers have failed";
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AdTracker adTracker = (AdTracker) pair.f50799a;
            str = ((Object) str) + ", Tracker Error: " + ((AdtechSDKError) pair.f50800b).getMessage() + ", Tracker: " + adTracker;
        }
        return str;
    }
}
