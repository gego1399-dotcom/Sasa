package com.deliveryhero.adtechsdk.data.data_source;

import Bj.h;
import com.deliveryhero.adtechsdk.data.model.DebuggerMessageRequest;
import com.deliveryhero.adtechsdk.data.model.DebuggerMessageRequestKt;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpGetRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/DebuggerDataSource;", "", "httpClient", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;", "<init>", "(Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;)V", "sendMessage", "", "url", "", "message", "Lcom/deliveryhero/adtechsdk/data/model/DebuggerMessageRequest;", "(Ljava/lang/String;Lcom/deliveryhero/adtechsdk/data/model/DebuggerMessageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DebuggerDataSource {
    private final HttpClient httpClient;

    public DebuggerDataSource(HttpClient httpClient) {
        Intrinsics.d(httpClient, "httpClient");
        this.httpClient = httpClient;
    }

    public final Object sendMessage(String str, DebuggerMessageRequest debuggerMessageRequest, Continuation<? super Unit> continuation) {
        Object fetch = this.httpClient.fetch(new HttpGetRequest(str + "?message=" + DebuggerMessageRequestKt.toJson(debuggerMessageRequest), null, 0, 6, null), continuation);
        return fetch == h.getCOROUTINE_SUSPENDED() ? fetch : Unit.INSTANCE;
    }
}
