package um;

import java.io.Closeable;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;

/* loaded from: classes4.dex */
public interface h extends Closeable {
    long[] E1();

    List J();

    long[] Y();

    SubSampleInformationBox b0();

    String getHandler();

    String getName();

    i o1();

    List o2();

    List s0();

    List w0();
}
