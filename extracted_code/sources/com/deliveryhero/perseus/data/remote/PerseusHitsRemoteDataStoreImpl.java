package com.deliveryhero.perseus.data.remote;

import android.util.Log;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.common.PerseusRetrofitBuilder;
import com.deliveryhero.perseus.data.remote.api.PerseusHitsApi;
import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0002J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/PerseusHitsRemoteDataStoreImpl;", "Lcom/deliveryhero/perseus/data/remote/PerseusHitsRemoteDataStore;", "defaultEndpoint", "Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;", "apiBuilder", "Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;", "<init>", "(Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;)V", "apiByEndpoint", "", "", "getPerseusEndpointImplementation", "endpoint", "oneRoutingOnlyAcceptsSingleEvent", "", "config", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", SentryBaseEvent.JsonKeys.REQUEST, "Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "oneRoutingOnlyAcceptsSingleEvent$perseus_release", "sendEventsHits", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "hitRequest", "(Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusHitsRemoteDataStoreImpl implements PerseusHitsRemoteDataStore {
    private final PerseusRetrofitBuilder apiBuilder;
    private Map<String, PerseusHitsApi> apiByEndpoint;
    private final PerseusHitsApi defaultEndpoint;

    public PerseusHitsRemoteDataStoreImpl(PerseusHitsApi defaultEndpoint, PerseusRetrofitBuilder perseusRetrofitBuilder) {
        Intrinsics.d(defaultEndpoint, "defaultEndpoint");
        this.defaultEndpoint = defaultEndpoint;
        this.apiBuilder = perseusRetrofitBuilder;
        this.apiByEndpoint = new LinkedHashMap();
    }

    private final PerseusHitsApi getPerseusEndpointImplementation(String endpoint) {
        PerseusHitsApi perseusHitsApi = this.apiByEndpoint.get(endpoint);
        if (perseusHitsApi != null) {
            return perseusHitsApi;
        }
        PerseusRetrofitBuilder perseusRetrofitBuilder = this.apiBuilder;
        if (perseusRetrofitBuilder == null) {
            return this.defaultEndpoint;
        }
        try {
            PerseusHitsApi perseusHitsApi2 = (PerseusHitsApi) perseusRetrofitBuilder.build(endpoint).b(PerseusHitsApi.class);
            this.apiByEndpoint.put(endpoint, perseusHitsApi2);
            Intrinsics.checkNotNull(perseusHitsApi2);
            return perseusHitsApi2;
        } catch (Exception e10) {
            Log.w("Perseus", k.X(e10));
            return this.defaultEndpoint;
        }
    }

    private static final List oneRoutingOnlyAcceptsSingleEvent$lambda$0(PerseusParamsConfig perseusParamsConfig, HitDetails hit) {
        Intrinsics.d(hit, "hit");
        Map<String, Function1<HitDetails, Boolean>> routing = perseusParamsConfig.getRouting();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Function1<HitDetails, Boolean>> entry : routing.entrySet()) {
            if (entry.getValue().invoke(hit).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new Pair(hit.getHitMatchId$perseus_release(), ((Map.Entry) it.next()).getKey()));
        }
        return arrayList;
    }

    public final boolean oneRoutingOnlyAcceptsSingleEvent$perseus_release(PerseusParamsConfig config, HitsRequest request) {
        Intrinsics.d(config, "config");
        Intrinsics.d(request, "request");
        List<HitDetails> hits = request.getHits();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = hits.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, oneRoutingOnlyAcceptsSingleEvent$lambda$0(config, (HitDetails) it.next()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str = (String) ((Pair) next).getFirst();
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(str, obj);
            }
            ((List) obj).add(next);
        }
        if (!linkedHashMap.isEmpty()) {
            Iterator it3 = linkedHashMap.entrySet().iterator();
            while (it3.hasNext()) {
                if (((List) ((Map.Entry) it3.next()).getValue()).size() != 1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01c8 A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:12:0x006f, B:13:0x0246, B:14:0x01c1, B:16:0x01c8, B:17:0x01ef, B:19:0x01f5, B:21:0x0205, B:26:0x024e, B:29:0x0287, B:33:0x025d, B:35:0x0262, B:37:0x0268, B:39:0x027a, B:50:0x00b3, B:52:0x00bd, B:53:0x00cc, B:55:0x00d2, B:56:0x00ed, B:58:0x00f3, B:61:0x010b, B:66:0x0117, B:67:0x0128, B:69:0x012e, B:71:0x0141, B:73:0x0147, B:75:0x0158, B:78:0x015f, B:79:0x0168, B:81:0x016e, B:83:0x0181, B:85:0x0189, B:88:0x018f, B:89:0x028d, B:90:0x029e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x024e A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:12:0x006f, B:13:0x0246, B:14:0x01c1, B:16:0x01c8, B:17:0x01ef, B:19:0x01f5, B:21:0x0205, B:26:0x024e, B:29:0x0287, B:33:0x025d, B:35:0x0262, B:37:0x0268, B:39:0x027a, B:50:0x00b3, B:52:0x00bd, B:53:0x00cc, B:55:0x00d2, B:56:0x00ed, B:58:0x00f3, B:61:0x010b, B:66:0x0117, B:67:0x0128, B:69:0x012e, B:71:0x0141, B:73:0x0147, B:75:0x0158, B:78:0x015f, B:79:0x0168, B:81:0x016e, B:83:0x0181, B:85:0x0189, B:88:0x018f, B:89:0x028d, B:90:0x029e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:12:0x006f, B:13:0x0246, B:14:0x01c1, B:16:0x01c8, B:17:0x01ef, B:19:0x01f5, B:21:0x0205, B:26:0x024e, B:29:0x0287, B:33:0x025d, B:35:0x0262, B:37:0x0268, B:39:0x027a, B:50:0x00b3, B:52:0x00bd, B:53:0x00cc, B:55:0x00d2, B:56:0x00ed, B:58:0x00f3, B:61:0x010b, B:66:0x0117, B:67:0x0128, B:69:0x012e, B:71:0x0141, B:73:0x0147, B:75:0x0158, B:78:0x015f, B:79:0x0168, B:81:0x016e, B:83:0x0181, B:85:0x0189, B:88:0x018f, B:89:0x028d, B:90:0x029e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028d A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:12:0x006f, B:13:0x0246, B:14:0x01c1, B:16:0x01c8, B:17:0x01ef, B:19:0x01f5, B:21:0x0205, B:26:0x024e, B:29:0x0287, B:33:0x025d, B:35:0x0262, B:37:0x0268, B:39:0x027a, B:50:0x00b3, B:52:0x00bd, B:53:0x00cc, B:55:0x00d2, B:56:0x00ed, B:58:0x00f3, B:61:0x010b, B:66:0x0117, B:67:0x0128, B:69:0x012e, B:71:0x0141, B:73:0x0147, B:75:0x0158, B:78:0x015f, B:79:0x0168, B:81:0x016e, B:83:0x0181, B:85:0x0189, B:88:0x018f, B:89:0x028d, B:90:0x029e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.deliveryhero.perseus.data.remote.api.model.HitsResponse] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0245 -> B:13:0x0246). Please report as a decompilation issue!!! */
    @Override // com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendEventsHits(com.deliveryhero.perseus.data.remote.api.model.HitsRequest r17, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.remote.api.model.HitsResponse> r18) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl.sendEventsHits(com.deliveryhero.perseus.data.remote.api.model.HitsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ PerseusHitsRemoteDataStoreImpl(PerseusHitsApi perseusHitsApi, PerseusRetrofitBuilder perseusRetrofitBuilder, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(perseusHitsApi, (i10 & 2) != 0 ? null : perseusRetrofitBuilder);
    }
}
