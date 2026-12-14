package com.deliveryhero.adtechsdk.domain.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0086\b¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"find", "T", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "", "(Ljava/util/List;)Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdOptionsKt {
    public static final /* synthetic */ <T extends AdOptions> T find(List<? extends AdOptions> list) {
        Intrinsics.d(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            return (T) CollectionsKt.L(arrayList);
        }
        it.next();
        Intrinsics.h();
        throw null;
    }
}
