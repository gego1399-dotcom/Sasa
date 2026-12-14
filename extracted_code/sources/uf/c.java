package uf;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import vf.AbstractC5060a;
import yf.C5347c;

/* loaded from: classes.dex */
public abstract class c {
    public static c a() {
        String str = C5347c.f58529d;
        return str == null ? C5347c.c("DEFAULT_INSTANCE") : C5347c.c(str);
    }

    public static void b(Context context) {
        ArrayList arrayList = C5347c.f58527b;
        synchronized (C5347c.class) {
            Log.w("AGC_Instance", "agc sdk initialize");
            if (C5347c.f58528c.size() > 0) {
                Log.w("AGC_Instance", "Repeated invoking initialize");
            } else {
                C5347c.e(context, AbstractC5060a.c(context));
            }
        }
    }
}
