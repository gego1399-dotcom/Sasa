package rm;

import java.nio.channels.WritableByteChannel;
import java.util.List;

/* loaded from: classes4.dex */
public interface e {
    List getBoxes();

    List getBoxes(Class cls);

    List getBoxes(Class cls, boolean z5);

    void writeContainer(WritableByteChannel writableByteChannel);
}
