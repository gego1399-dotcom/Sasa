package com.deliveryhero.perseus.utils;

import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import io.sentry.SentryEvent;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/deliveryhero/perseus/utils/EcommerceComponentsJsonSerializer;", "", "<init>", "()V", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "toJson", "", "ecommerceComponents", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "fromJson", "json", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EcommerceComponentsJsonSerializer {
    public static final EcommerceComponentsJsonSerializer INSTANCE = new EcommerceComponentsJsonSerializer();
    private static final PerseusLogger logger = new PerseusLogger();

    private EcommerceComponentsJsonSerializer() {
    }

    public final List<EcommerceComponent> fromJson(String json) {
        if (json == null || json.length() == 0) {
            PerseusLogger.w$default(logger, "JSON string is null or empty", null, false, 6, null);
            return null;
        }
        try {
            return (List) CoreModule.INSTANCE.getGson().d(json, new TypeToken<List<? extends EcommerceComponent>>() { // from class: com.deliveryhero.perseus.utils.EcommerceComponentsJsonSerializer$fromJson$1
            }.getType());
        } catch (r e10) {
            EventVariablesJsonSerializerKt.logJsonException(logger, "Failed to parse JSON for EcommerceComponents", json, e10);
            return null;
        }
    }

    public final String toJson(List<EcommerceComponent> ecommerceComponents) {
        try {
            return CoreModule.INSTANCE.getGson().h(ecommerceComponents);
        } catch (r e10) {
            EventVariablesJsonSerializerKt.logJsonException(logger, "Failed to serialize EcommerceComponents to JSON", ecommerceComponents, e10);
            return null;
        }
    }
}
