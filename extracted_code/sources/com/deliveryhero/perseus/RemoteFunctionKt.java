package com.deliveryhero.perseus;

import com.huawei.hms.flutter.map.constants.Param;
import dl.J;
import dl.W;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¨\u0006\u0006"}, d2 = {"onRemoteFunction", "", Param.MAP, "", "", "", "perseus_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RemoteFunctionKt {
    public static final void onRemoteFunction(Map<String, ? extends Object> map) {
        String str;
        Intrinsics.d(map, "map");
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (str = value.toString()) == null) {
                str = "";
            }
            linkedHashMap.put(key, str);
        }
        C4061e c4061e = W.f42970a;
        J.x(J.b(ExecutorC4060d.f50774b), null, null, new RemoteFunctionKt$onRemoteFunction$1(linkedHashMap, null), 3);
    }
}
