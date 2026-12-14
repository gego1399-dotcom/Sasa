package com.deliveryhero.adtechsdk.infrastructure.networking;

import kotlin.Metadata;
import kotlin.Pair;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"jsonContentTypeHeader", "Lkotlin/Pair;", "", "getJsonContentTypeHeader", "()Lkotlin/Pair;", "jsonAcceptHeader", "getJsonAcceptHeader", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HttpRequestsKt {
    private static final Pair<String, String> jsonContentTypeHeader = new Pair<>("Content-Type", "application/json; charset=UTF-8");
    private static final Pair<String, String> jsonAcceptHeader = new Pair<>("Accept", "application/json; charset=UTF-8");

    public static final Pair<String, String> getJsonAcceptHeader() {
        return jsonAcceptHeader;
    }

    public static final Pair<String, String> getJsonContentTypeHeader() {
        return jsonContentTypeHeader;
    }
}
