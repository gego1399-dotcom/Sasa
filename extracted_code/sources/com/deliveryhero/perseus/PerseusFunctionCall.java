package com.deliveryhero.perseus;

import com.huawei.hms.flutter.map.constants.Param;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sc.InterfaceC4799a;

@kotlin.c
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/perseus/PerseusFunctionCall;", "Lsc/a;", "<init>", "()V", "", "", "", Param.MAP, "", "execute", "(Ljava/util/Map;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PerseusFunctionCall implements InterfaceC4799a {
    @Override // sc.InterfaceC4799a
    public void execute(Map<String, ? extends Object> map) {
        Intrinsics.d(map, "map");
        RemoteFunctionKt.onRemoteFunction(map);
    }
}
