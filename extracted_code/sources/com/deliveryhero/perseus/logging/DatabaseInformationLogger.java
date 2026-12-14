package com.deliveryhero.perseus.logging;

import Bj.h;
import Gl.v;
import com.deliveryhero.perseus.common.PerseusRetrofitBuilder;
import com.deliveryhero.perseus.common.TimeHelperKt;
import com.deliveryhero.perseus.logging.clients.PerseusLoggerApi;
import com.deliveryhero.perseus.logging.types.BackLogInfoRequest;
import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ£\u0001\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142 \b\u0002\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u001c0\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$¨\u0006%"}, d2 = {"Lcom/deliveryhero/perseus/logging/DatabaseInformationLogger;", "", "", "endpoint", "", "LGl/v;", "interceptors", "Lcom/deliveryhero/perseus/logging/clients/PerseusLoggerApi;", "client", "<init>", "(Ljava/lang/String;Ljava/util/Collection;Lcom/deliveryhero/perseus/logging/clients/PerseusLoggerApi;)V", "Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "infoRequest", "", "logBacklogInfo", "(Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionId", "clientId", "sdkVersion", CopyAndPayFragment.BRAND_KEY, "", "batchSize", "appVersionName", "country", "globalEntityId", "Ljava/util/Calendar;", "clock", "numberOfDeletedStaleEvents", "", "parsedBacklogMetadata", "backlogSize", "", "oldestMessageTimestamp", "batchDispatchHitsDelay", "createBacklogInfoRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/Integer;Ljava/util/Map;IJJ)Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "Lcom/deliveryhero/perseus/logging/clients/PerseusLoggerApi;", "perseus.logging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseInformationLogger {
    private final PerseusLoggerApi client;

    public DatabaseInformationLogger() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BackLogInfoRequest createBacklogInfoRequest$default(DatabaseInformationLogger databaseInformationLogger, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, Calendar calendar, Integer num, Map map, int i11, long j10, long j11, int i12, Object obj) {
        Calendar calendar2;
        long j12;
        DatabaseInformationLogger databaseInformationLogger2;
        String str8;
        String str9;
        String str10;
        String str11;
        int i13;
        String str12;
        String str13;
        String str14;
        if ((i12 & 256) != 0) {
            Calendar calendar3 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            Intrinsics.c(calendar3, "getInstance(...)");
            calendar2 = calendar3;
        } else {
            calendar2 = calendar;
        }
        Integer num2 = (i12 & 512) != 0 ? null : num;
        Map map2 = (i12 & 1024) != 0 ? t.f50853a : map;
        int i14 = (i12 & 2048) != 0 ? 0 : i11;
        long j13 = (i12 & 4096) != 0 ? 0L : j10;
        if ((i12 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0) {
            j12 = 0;
            str8 = str;
            str9 = str2;
            str10 = str3;
            str11 = str4;
            i13 = i10;
            str12 = str5;
            str13 = str6;
            str14 = str7;
            databaseInformationLogger2 = databaseInformationLogger;
        } else {
            j12 = j11;
            databaseInformationLogger2 = databaseInformationLogger;
            str8 = str;
            str9 = str2;
            str10 = str3;
            str11 = str4;
            i13 = i10;
            str12 = str5;
            str13 = str6;
            str14 = str7;
        }
        return databaseInformationLogger2.createBacklogInfoRequest(str8, str9, str10, str11, i13, str12, str13, str14, calendar2, num2, map2, i14, j13, j12);
    }

    public final BackLogInfoRequest createBacklogInfoRequest(String sessionId, String clientId, String sdkVersion, String brand, int batchSize, String appVersionName, String country, String globalEntityId, Calendar clock, Integer numberOfDeletedStaleEvents, Map<String, ? extends Map<String, Integer>> parsedBacklogMetadata, int backlogSize, long oldestMessageTimestamp, long batchDispatchHitsDelay) {
        long j10;
        Intrinsics.d(sessionId, "sessionId");
        Intrinsics.d(clientId, "clientId");
        Intrinsics.d(sdkVersion, "sdkVersion");
        Intrinsics.d(brand, "brand");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(country, "country");
        Intrinsics.d(globalEntityId, "globalEntityId");
        Intrinsics.d(clock, "clock");
        Intrinsics.d(parsedBacklogMetadata, "parsedBacklogMetadata");
        Object clone = clock.clone();
        Intrinsics.b(clone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) clone;
        if (backlogSize > 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            j10 = timeUnit.toSeconds(calendar.getTimeInMillis()) - timeUnit.toSeconds(oldestMessageTimestamp);
        } else {
            j10 = 0;
        }
        return new BackLogInfoRequest(TimeHelperKt.createTimeStamp(calendar), brand, backlogSize, j10, numberOfDeletedStaleEvents, batchDispatchHitsDelay, batchSize, appVersionName, "Android", country, globalEntityId, sdkVersion, sessionId, clientId, parsedBacklogMetadata);
    }

    public final Object logBacklogInfo(BackLogInfoRequest backLogInfoRequest, Continuation<? super Unit> continuation) {
        Object logBackInfo = this.client.logBackInfo(backLogInfoRequest, continuation);
        return logBackInfo == h.getCOROUTINE_SUSPENDED() ? logBackInfo : Unit.INSTANCE;
    }

    public DatabaseInformationLogger(String endpoint, Collection<? extends v> interceptors, PerseusLoggerApi perseusLoggerApi) {
        Intrinsics.d(endpoint, "endpoint");
        Intrinsics.d(interceptors, "interceptors");
        if (perseusLoggerApi == null) {
            Object b7 = new PerseusRetrofitBuilder(endpoint, CollectionsKt.K0(interceptors)).build().b(PerseusLoggerApi.class);
            Intrinsics.c(b7, "create(...)");
            perseusLoggerApi = (PerseusLoggerApi) b7;
        }
        this.client = perseusLoggerApi;
    }

    public /* synthetic */ DatabaseInformationLogger(String str, List list, PerseusLoggerApi perseusLoggerApi, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list, (i10 & 4) != 0 ? null : perseusLoggerApi);
    }
}
