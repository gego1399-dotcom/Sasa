package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.processor.BackoffOptions;
import com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory;
import com.deliveryhero.adtechsdk.domain.processor.TraceData;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u0086B¢\u0006\u0002\u0010\u0014J$\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesUseCase;", "", "creativesRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;", "processorFactory", "Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorFactory;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorFactory;)V", "invoke", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "requestParams", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "backoffOptions", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "adOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTraceAttributes", "", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GetCreativesUseCase {
    private final CreativesRepository creativesRepository;
    private final ProcessorFactory processorFactory;

    public GetCreativesUseCase(CreativesRepository creativesRepository, ProcessorFactory processorFactory) {
        Intrinsics.d(creativesRepository, "creativesRepository");
        Intrinsics.d(processorFactory, "processorFactory");
        this.creativesRepository = creativesRepository;
        this.processorFactory = processorFactory;
    }

    private final Map<String, String> getTraceAttributes(AdRequestParameters requestParams, AdtechSDKSettings settings) {
        Map<String, String> ext = requestParams.getExt();
        if (ext == null) {
            ext = t.f50853a;
        }
        return y.t(y.t(z.m(new Pair("ad_types", requestParams.getAdTypes().toString())), ext), GetCreativesUseCaseKt.getTraceAttributes(settings));
    }

    public final Object invoke(AdRequestParameters adRequestParameters, BackoffOptions backoffOptions, AdtechSDKSettings adtechSDKSettings, List<? extends AdOptions> list, Continuation<? super AdtechResult<List<Creative>>> continuation) {
        ProcessorFactory processorFactory = this.processorFactory;
        return processorFactory.createLoggerProcessor(ProcessorFactory.createBackoffProcessor$default(processorFactory, backoffOptions, null, 2, null)).process(new TraceData("Get Creatives", getTraceAttributes(adRequestParameters, adtechSDKSettings)), new GetCreativesUseCase$invoke$2(this, adRequestParameters, list, adtechSDKSettings, null), continuation);
    }
}
