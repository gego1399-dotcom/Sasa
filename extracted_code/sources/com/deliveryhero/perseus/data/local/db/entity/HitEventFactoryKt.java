package com.deliveryhero.perseus.data.local.db.entity;

import com.deliveryhero.perseus.logger.PerseusLogger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\b"}, d2 = {"logPredicateFailure", "", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "tag", "", "message", "data", "", "perseus_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HitEventFactoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void logPredicateFailure(PerseusLogger perseusLogger, String str, String str2, Object obj) {
        PerseusLogger.e$default(perseusLogger, str + ": " + str2 + ". Data: " + obj, null, false, 6, null);
    }

    public static /* synthetic */ void logPredicateFailure$default(PerseusLogger perseusLogger, String str, String str2, Object obj, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            obj = null;
        }
        logPredicateFailure(perseusLogger, str, str2, obj);
    }
}
