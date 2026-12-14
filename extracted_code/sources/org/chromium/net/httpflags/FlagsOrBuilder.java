package org.chromium.net.httpflags;

import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;
import java.util.Map;

/* loaded from: classes.dex */
public interface FlagsOrBuilder extends InterfaceC2670n0 {
    boolean containsFlags(String str);

    @Override // com.google.protobuf.InterfaceC2670n0
    /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

    @Deprecated
    Map<String, FlagValue> getFlags();

    int getFlagsCount();

    Map<String, FlagValue> getFlagsMap();

    FlagValue getFlagsOrDefault(String str, FlagValue flagValue);

    FlagValue getFlagsOrThrow(String str);

    /* synthetic */ boolean isInitialized();
}
