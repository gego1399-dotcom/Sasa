package com.deliveryhero.adtechsdk.data.data_source;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/AppInfoDataSource;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "appId", "", "getAppId", "()Ljava/lang/String;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AppInfoDataSource {
    private final Context context;

    public AppInfoDataSource(Context context) {
        Intrinsics.d(context, "context");
        this.context = context;
    }

    public final String getAppId() {
        String packageName = this.context.getPackageName();
        Intrinsics.c(packageName, "getPackageName(...)");
        return packageName;
    }

    public final Context getContext() {
        return this.context;
    }
}
