package com.braze.managers;

import B5.C0185k;
import Rh.C;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.support.BrazeLogger;
import java.util.EnumSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class o {
    public final EnumSet a(BrazeConfigurationProvider appConfigurationProvider) {
        Intrinsics.d(appConfigurationProvider, "appConfigurationProvider");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = EnumSet.of(LocationProviderName.PASSIVE, LocationProviderName.NETWORK);
        if (!appConfigurationProvider.getCustomLocationProviderNames().isEmpty()) {
            objectRef.f50892a = appConfigurationProvider.getCustomLocationProviderNames();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0185k(objectRef, 3), 6, (Object) null);
        }
        Object element = objectRef.f50892a;
        Intrinsics.c(element, "element");
        return (EnumSet) element;
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return C.m(objectRef.f50892a, "Using location providers: ");
    }
}
