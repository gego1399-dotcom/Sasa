package ui;

import com.huawei.hms.android.SystemUtils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.Intrinsics;
import ug.n0;

/* loaded from: classes4.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final Am.b f55875a = Am.d.c("io.ktor.client.plugins.HttpTimeout");

    static {
        q1.z.b("HttpTimeout", M.f55874a, new n0(15));
    }

    public static final SocketTimeoutException a(Bi.d request, IOException iOException) {
        Object obj;
        Intrinsics.d(request, "request");
        StringBuilder sb2 = new StringBuilder("Socket timeout has expired [url=");
        sb2.append(request.f2043a);
        sb2.append(", socket_timeout=");
        L l10 = (L) request.a();
        if (l10 == null || (obj = l10.f55873c) == null) {
            obj = SystemUtils.UNKNOWN;
        }
        sb2.append(obj);
        sb2.append("] ms");
        String message = sb2.toString();
        Intrinsics.d(message, "message");
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(message);
        socketTimeoutException.initCause(iOException);
        return socketTimeoutException;
    }
}
