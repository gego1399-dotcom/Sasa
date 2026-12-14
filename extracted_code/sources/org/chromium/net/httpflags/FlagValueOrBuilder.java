package org.chromium.net.httpflags;

import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;
import java.util.List;
import org.chromium.net.httpflags.FlagValue;

/* loaded from: classes.dex */
public interface FlagValueOrBuilder extends InterfaceC2670n0 {
    FlagValue.ConstrainedValue getConstrainedValues(int i10);

    int getConstrainedValuesCount();

    List<FlagValue.ConstrainedValue> getConstrainedValuesList();

    @Override // com.google.protobuf.InterfaceC2670n0
    /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

    /* synthetic */ boolean isInitialized();
}
