package com.deliveryhero.perseus.utils;

import com.deliveryhero.perseus.logger.PerseusLogger;
import com.google.gson.r;
import io.sentry.SentryEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/logger/PerseusLogger;", "", "message", "", "data", "Lcom/google/gson/r;", SentryEvent.JsonKeys.EXCEPTION, "", "logJsonException", "(Lcom/deliveryhero/perseus/logger/PerseusLogger;Ljava/lang/String;Ljava/lang/Object;Lcom/google/gson/r;)V", "JSON_NULL_OR_EMPTY_MSG", "Ljava/lang/String;", "perseus_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EventVariablesJsonSerializerKt {
    private static final String JSON_NULL_OR_EMPTY_MSG = "JSON string is null or empty";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logJsonException(PerseusLogger perseusLogger, String str, Object obj, r rVar) {
        PerseusLogger.e$default(perseusLogger, str + ": " + rVar.getMessage() + ". Data: " + obj, null, false, 6, null);
    }
}
