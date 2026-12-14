package com.deliveryhero.adtechsdk.infrastructure.networking;

import com.huawei.hms.android.HwBuildEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpPostRequest;", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpURLRequest;", "url", "", "body", "Lorg/json/JSONObject;", "headers", "", "timeout", "", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/Map;I)V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HttpPostRequest extends HttpURLRequest {
    public /* synthetic */ HttpPostRequest(String str, JSONObject jSONObject, Map map, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jSONObject, (i11 & 4) != 0 ? t.f50853a : map, (i11 & 8) != 0 ? HwBuildEx.VersionCodes.CUR_DEVELOPMENT : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPostRequest(String url, JSONObject body, Map<String, String> headers, int i10) {
        super(url, URLRequestMethod.POST, y.t(y.q(HttpRequestsKt.getJsonContentTypeHeader(), HttpRequestsKt.getJsonAcceptHeader()), headers), i10, body.toString());
        Intrinsics.d(url, "url");
        Intrinsics.d(body, "body");
        Intrinsics.d(headers, "headers");
    }
}
