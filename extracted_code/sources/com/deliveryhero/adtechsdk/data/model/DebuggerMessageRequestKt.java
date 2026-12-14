package com.deliveryhero.adtechsdk.data.model;

import com.deliveryhero.adtechsdk.domain.model.DebuggerMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"toDebuggerMessageRequest", "Lcom/deliveryhero/adtechsdk/data/model/DebuggerMessageRequest;", "Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;", "toJson", "Lorg/json/JSONObject;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DebuggerMessageRequestKt {
    public static final DebuggerMessageRequest toDebuggerMessageRequest(DebuggerMessage debuggerMessage) {
        Intrinsics.d(debuggerMessage, "<this>");
        return new DebuggerMessageRequest(debuggerMessage.getCreativeUuid(), debuggerMessage.getDate().getTime(), debuggerMessage.getType(), debuggerMessage.getData());
    }

    public static final JSONObject toJson(DebuggerMessageRequest debuggerMessageRequest) {
        Intrinsics.d(debuggerMessageRequest, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("creativeUuid", debuggerMessageRequest.getCreativeUuid());
        jSONObject.put("timestamp", debuggerMessageRequest.getTimestamp());
        jSONObject.put("type", debuggerMessageRequest.getType());
        if (debuggerMessageRequest.getData() != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, String> entry : debuggerMessageRequest.getData().entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("data", jSONObject2);
        }
        return jSONObject;
    }
}
