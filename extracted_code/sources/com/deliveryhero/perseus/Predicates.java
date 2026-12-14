package com.deliveryhero.perseus;

import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import io.sentry.SentryEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/deliveryhero/perseus/Predicates;", "", "<init>", "()V", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Predicates {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String perseusDataSourceKey = "perseusDataSource";
    private static final Function1<PerseusEvent, Boolean> isGlobalHighPriorityEvent = new com.deliveryhero.adtechsdk.di.b(12);
    private static final Function1<HitDetails, Boolean> isNonGtmEvent = new com.deliveryhero.adtechsdk.di.b(13);
    private static final Function1<HitDetails, Boolean> isGtmEvent = new com.deliveryhero.adtechsdk.di.b(14);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/perseus/Predicates$Companion;", "", "<init>", "()V", "perseusDataSourceKey", "", "isGlobalHighPriorityEvent", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/PerseusEvent;", "", "()Lkotlin/jvm/functions/Function1;", "isNonGtmEvent", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "isGtmEvent", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1<PerseusEvent, Boolean> isGlobalHighPriorityEvent() {
            return Predicates.isGlobalHighPriorityEvent;
        }

        public final Function1<HitDetails, Boolean> isGtmEvent() {
            return Predicates.isGtmEvent;
        }

        public final Function1<HitDetails, Boolean> isNonGtmEvent() {
            return Predicates.isNonGtmEvent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isGlobalHighPriorityEvent$lambda$0(PerseusEvent it) {
        Intrinsics.d(it, "it");
        if (Intrinsics.areEqual(it.getEventAction(), SentryEvent.JsonKeys.TRANSACTION)) {
            return true;
        }
        if (!Intrinsics.areEqual(it.getEventAction(), "shop.clicked")) {
            return false;
        }
        String str = it.getParams().get("ncrRequestToken");
        if (str == null) {
            str = "";
        }
        return str.length() > 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isGtmEvent$lambda$0(HitDetails it) {
        Intrinsics.d(it, "it");
        return it.getEventVariables().containsKey(perseusDataSourceKey) && Intrinsics.areEqual(it.getEventVariables().get("perseusDataSource"), "gtm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isNonGtmEvent$lambda$0(HitDetails it) {
        Intrinsics.d(it, "it");
        Map<String, String> eventVariables = it.getEventVariables();
        String str = perseusDataSourceKey;
        return eventVariables.containsKey(str) && !Intrinsics.areEqual(it.getEventVariables().get(str), "gtm");
    }
}
