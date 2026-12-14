package com.deliveryhero.perseus.utils;

import A.B;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/utils/EventVariablesJsonSerializer;", "", "<init>", "()V", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "toJson", "", "eventVariables", "", "fromJson", "json", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EventVariablesJsonSerializer {
    public static final EventVariablesJsonSerializer INSTANCE = new EventVariablesJsonSerializer();
    private static final PerseusLogger logger = new PerseusLogger();

    private EventVariablesJsonSerializer() {
    }

    public final Map<String, String> fromJson(String json) {
        Intrinsics.d(json, "json");
        if (json.length() == 0) {
            PerseusLogger.w$default(logger, "JSON string is null or empty", null, false, 6, null);
        }
        try {
            Object d7 = CoreModule.INSTANCE.getGson().d(json, new TypeToken<Map<String, ? extends String>>() { // from class: com.deliveryhero.perseus.utils.EventVariablesJsonSerializer$fromJson$1
            }.getType());
            Intrinsics.checkNotNull(d7);
            return (Map) d7;
        } catch (r e10) {
            EventVariablesJsonSerializerKt.logJsonException(logger, "Failed to parse JSON for EventVariables", json, e10);
            return y.q(new Pair(UiComponentContainer.RESULT_ERROR, "Failed to parse JSON for EventVariables"), new Pair("rawData", json), new Pair("errorDetails", B.B("Error: ", e10.getMessage(), " - Stack trace: ", k.X(e10))));
        }
    }

    public final String toJson(Map<String, String> eventVariables) {
        Intrinsics.d(eventVariables, "eventVariables");
        try {
            String h6 = CoreModule.INSTANCE.getGson().h(eventVariables);
            Intrinsics.checkNotNull(h6);
            return h6;
        } catch (r e10) {
            EventVariablesJsonSerializerKt.logJsonException(logger, "Failed to serialize EventVariables to JSON", eventVariables, e10);
            throw e10;
        }
    }
}
