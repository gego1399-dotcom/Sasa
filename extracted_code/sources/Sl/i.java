package sl;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes.dex */
public interface i {
    SerialDescriptor getDescriptor();

    void serialize(Encoder encoder, Object obj);
}
