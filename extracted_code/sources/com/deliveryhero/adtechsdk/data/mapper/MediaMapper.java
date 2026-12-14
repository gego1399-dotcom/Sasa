package com.deliveryhero.adtechsdk.data.mapper;

import com.deliveryhero.adtechsdk.data.model.CreativeData;
import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.Media;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0002\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "", "creativeType", "", "getCreativeType", "()Ljava/lang/String;", Param.MAP, "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "creativeData", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "adOptions", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/data/model/CreativeData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface MediaMapper {
    String getCreativeType();

    Object map(CreativeData creativeData, List<? extends AdOptions> list, Continuation<? super Media> continuation);
}
