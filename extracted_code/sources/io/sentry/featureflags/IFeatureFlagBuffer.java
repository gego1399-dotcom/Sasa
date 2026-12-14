package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;

/* loaded from: classes.dex */
public interface IFeatureFlagBuffer {
    void clear();

    IFeatureFlagBuffer clone();

    FeatureFlags getFeatureFlags();

    void y(String str, Boolean bool);
}
