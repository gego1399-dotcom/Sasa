package um;

import java.nio.channels.WritableByteChannel;
import org.mp4parser.boxes.sampleentry.SampleEntry;

/* loaded from: classes4.dex */
public interface g {
    SampleEntry a();

    void b(WritableByteChannel writableByteChannel);

    long getSize();
}
