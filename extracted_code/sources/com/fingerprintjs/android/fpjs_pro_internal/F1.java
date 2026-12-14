package com.fingerprintjs.android.fpjs_pro_internal;

import android.util.Log;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class F1 implements InterfaceC2017x {
    public final void a(SafeWithTimeoutProContext safeWithTimeoutProContext, String str) {
        Iterator it = StringsKt.R1(j0.f.i(safeWithTimeoutProContext.getClass().getCanonicalName(), ": ", str), new char[]{'\n'}).iterator();
        while (it.hasNext()) {
            Log.e("FingerprintJS", (String) it.next());
        }
    }
}
