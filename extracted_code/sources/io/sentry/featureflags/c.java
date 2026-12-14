package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;

/* loaded from: classes4.dex */
public final class c implements IFeatureFlagBuffer {

    /* renamed from: a, reason: collision with root package name */
    public static final c f49103a = new c();

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void clear() {
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m61clone() {
        return f49103a;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final FeatureFlags getFeatureFlags() {
        return null;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void y(String str, Boolean bool) {
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final IFeatureFlagBuffer clone() {
        return f49103a;
    }
}
