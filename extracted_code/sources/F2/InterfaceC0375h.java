package F2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import z2.InterfaceC5383i;

/* renamed from: F2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0375h extends InterfaceC5383i {
    void close();

    long d(l lVar);

    Uri getUri();

    default Map n() {
        return Collections.EMPTY_MAP;
    }

    void o(F f6);
}
