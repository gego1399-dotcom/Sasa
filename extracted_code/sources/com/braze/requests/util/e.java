package com.braze.requests.util;

import A.B;
import android.content.Context;
import android.content.SharedPreferences;
import com.braze.dispatch.h;
import com.braze.managers.j1;
import com.braze.support.StringUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class e {
    public static SharedPreferences a(h dispatchDataProvider, String filePrefix, String specificName) {
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        Intrinsics.d(filePrefix, "filePrefix");
        Intrinsics.d(specificName, "specificName");
        j1 j1Var = (j1) dispatchDataProvider.f();
        Context b7 = j1Var.b();
        SharedPreferences sharedPreferences = b7.getSharedPreferences(B.n(filePrefix, ".", specificName, StringUtils.getCacheFileSuffix(b7, j1Var.c(), j1Var.a())), 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
