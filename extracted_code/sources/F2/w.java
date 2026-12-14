package F2;

import com.adjust.sdk.network.ErrorCodes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes3.dex */
public class w extends i {

    /* renamed from: b, reason: collision with root package name */
    public final int f4886b;

    public w() {
        super(2008);
        this.f4886b = 1;
    }

    public static w a(IOException iOException, int i10) {
        String message = iOException.getMessage();
        int i11 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? ErrorCodes.PROTOCOL_EXCEPTION : (message == null || !za.f.C0(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i11 == 2007 ? new v(2007, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted") : new w(iOException, i11, i10);
    }

    public w(String str, int i10) {
        super(str, i10 == 2000 ? 2001 : i10);
        this.f4886b = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public w(java.io.IOException r2, int r3, int r4) {
        /*
            r1 = this;
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r3 != r0) goto L9
            r0 = 1
            if (r4 != r0) goto L9
            r3 = 2001(0x7d1, float:2.804E-42)
        L9:
            r1.<init>(r3, r2)
            r1.f4886b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.w.<init>(java.io.IOException, int, int):void");
    }

    public w(int i10, IOException iOException, String str) {
        super(i10 == 2000 ? 2001 : i10, iOException, str);
        this.f4886b = 1;
    }
}
