package com.braze.enums;

import B5.C0182h;
import Rh.C;
import com.braze.support.BrazeLogger;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {
    public static final String b(String str) {
        return C.p("DataStoreKey not found for key: ", str);
    }

    public final DataStoreKey a(String key) {
        Lazy lazy;
        Intrinsics.d(key, "key");
        lazy = DataStoreKey.keyMap$delegate;
        DataStoreKey dataStoreKey = (DataStoreKey) ((Map) lazy.getValue()).get(key);
        if (dataStoreKey == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0182h(key, 9), 6, (Object) null);
        }
        return dataStoreKey;
    }
}
