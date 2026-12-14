package com.braze.location;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import java.util.EnumSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {
    public b(Context context, EnumSet allowedProviders, BrazeConfigurationProvider appConfigurationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(allowedProviders, "allowedProviders");
        Intrinsics.d(appConfigurationProvider, "appConfigurationProvider");
        try {
            Intrinsics.b(Class.forName("com.braze.location.BrazeInternalLocationApi").getDeclaredConstructor(null).newInstance(null), "null cannot be cast to non-null type com.braze.location.IBrazeLocationApi");
            throw new ClassCastException();
        } catch (Exception unused) {
        }
    }
}
