package com.deliveryhero.adtechsdk.domain.repository;

import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ0\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;", "", "getCreatives", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "requestParams", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "adOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;Ljava/util/List;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreativesFromJson", "jsonString", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface CreativesRepository {
    Object getCreatives(AdRequestParameters adRequestParameters, List<? extends AdOptions> list, AdtechSDKSettings adtechSDKSettings, Continuation<? super AdtechResult<List<Creative>>> continuation);

    Object getCreativesFromJson(String str, List<? extends AdOptions> list, Continuation<? super AdtechResult<List<Creative>>> continuation);
}
