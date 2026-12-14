package C6;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class c extends IOException {
    public c(int i10, IOException iOException, String str) {
        super(str + ", status code: " + i10, iOException);
    }
}
