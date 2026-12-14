package K8;

import com.checkout.components.insight.data.dto.ErrorDetails;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.insight.LogLevel;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public interface c {
    static void b(c cVar, CheckoutError error, String str, int i10) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        C4910c c4910c = (C4910c) cVar;
        c4910c.getClass();
        Intrinsics.d(error, "error");
        C4910c.g(c4910c, LogLevel.ERROR, com.checkout.components.interfaces.error.a.c(error), C4910c.e(error, str), 8);
    }

    static void c(c cVar, String str, String name, String message, String str2, int i10) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        C4910c c4910c = (C4910c) cVar;
        c4910c.getClass();
        Intrinsics.d(name, "name");
        Intrinsics.d(message, "message");
        C4910c.g(c4910c, LogLevel.ERROR, str, new ErrorDetails(name, message, str2, null, null, 24, null), 8);
    }
}
