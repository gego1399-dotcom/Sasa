package com.checkout.components.interfaces.component;

import G8.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \r2\u00020\u0001:\u0001\u000eJ\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J6\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0004H¦B¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/ApmSubmitHandler;", "", "", "apmType", "", "handleSubmissionCallbacks", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fields", "shouldHandleSubmissionCallbacks", "", "invoke", "(Ljava/lang/String;Ljava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "G8/f", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface ApmSubmitHandler {
    public static final f Companion = f.f5601a;

    static /* synthetic */ Object invoke$default(ApmSubmitHandler apmSubmitHandler, String str, Map map, boolean z5, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        return apmSubmitHandler.invoke(str, map, z5, continuation);
    }

    Object handleSubmissionCallbacks(String str, Continuation<? super Boolean> continuation);

    Object invoke(String str, Map<String, ? extends Object> map, boolean z5, Continuation<? super Unit> continuation);
}
