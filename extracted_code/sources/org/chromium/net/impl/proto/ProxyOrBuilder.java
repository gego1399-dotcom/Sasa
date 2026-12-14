package org.chromium.net.impl.proto;

import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;

/* loaded from: classes4.dex */
public interface ProxyOrBuilder extends InterfaceC2670n0 {
    @Override // com.google.protobuf.InterfaceC2670n0
    /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

    String getHost();

    AbstractC2663k getHostBytes();

    int getPort();

    ProxyScheme getScheme();

    boolean hasHost();

    boolean hasPort();

    boolean hasScheme();

    /* synthetic */ boolean isInitialized();
}
