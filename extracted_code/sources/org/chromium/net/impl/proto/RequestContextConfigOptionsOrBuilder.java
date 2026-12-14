package org.chromium.net.impl.proto;

import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;

/* loaded from: classes4.dex */
public interface RequestContextConfigOptionsOrBuilder extends InterfaceC2670n0 {
    boolean getBrotliEnabled();

    boolean getBypassPublicKeyPinningForLocalTrustAnchors();

    @Override // com.google.protobuf.InterfaceC2670n0
    /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

    boolean getDisableCache();

    boolean getEnableNetworkQualityEstimator();

    String getExperimentalOptions();

    AbstractC2663k getExperimentalOptionsBytes();

    boolean getHttp2Enabled();

    long getHttpCacheMaxSize();

    int getHttpCacheMode();

    long getMockCertVerifier();

    int getNetworkThreadPriority();

    ProxyOptions getProxyOptions();

    String getQuicDefaultUserAgentId();

    AbstractC2663k getQuicDefaultUserAgentIdBytes();

    boolean getQuicEnabled();

    String getStoragePath();

    AbstractC2663k getStoragePathBytes();

    String getUserAgent();

    AbstractC2663k getUserAgentBytes();

    boolean hasBrotliEnabled();

    boolean hasBypassPublicKeyPinningForLocalTrustAnchors();

    boolean hasDisableCache();

    boolean hasEnableNetworkQualityEstimator();

    boolean hasExperimentalOptions();

    boolean hasHttp2Enabled();

    boolean hasHttpCacheMaxSize();

    boolean hasHttpCacheMode();

    boolean hasMockCertVerifier();

    boolean hasNetworkThreadPriority();

    boolean hasProxyOptions();

    boolean hasQuicDefaultUserAgentId();

    boolean hasQuicEnabled();

    boolean hasStoragePath();

    boolean hasUserAgent();

    /* synthetic */ boolean isInitialized();
}
