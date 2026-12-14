package org.chromium.net.httpflags;

import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;
import java.util.Map;
import org.chromium.net.httpflags.BaseFeatureOverrides;

/* loaded from: classes4.dex */
public interface BaseFeatureOverridesOrBuilder extends InterfaceC2670n0 {
    boolean containsFeatureStates(String str);

    @Override // com.google.protobuf.InterfaceC2670n0
    /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

    @Deprecated
    Map<String, BaseFeatureOverrides.FeatureState> getFeatureStates();

    int getFeatureStatesCount();

    Map<String, BaseFeatureOverrides.FeatureState> getFeatureStatesMap();

    BaseFeatureOverrides.FeatureState getFeatureStatesOrDefault(String str, BaseFeatureOverrides.FeatureState featureState);

    BaseFeatureOverrides.FeatureState getFeatureStatesOrThrow(String str);

    /* synthetic */ boolean isInitialized();
}
