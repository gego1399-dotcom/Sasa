package androidx.emoji2.text;

import Eg.b;
import android.content.Context;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.ProcessLifecycleInitializer;
import h2.j;
import h2.k;
import h2.r;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import v4.C5019a;
import v4.InterfaceC5020b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC5020b {
    @Override // v4.InterfaceC5020b
    public final Object create(Context context) {
        Object obj;
        r rVar = new r(new b(context, 6));
        rVar.f46112b = 1;
        if (j.f46085k == null) {
            synchronized (j.f46084j) {
                try {
                    if (j.f46085k == null) {
                        j.f46085k = new j(rVar);
                    }
                } finally {
                }
            }
        }
        C5019a c2 = C5019a.c(context);
        c2.getClass();
        synchronized (C5019a.f56623e) {
            try {
                obj = c2.f56624a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c2.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        androidx.lifecycle.r lifecycle = ((InterfaceC1349x) obj).getLifecycle();
        lifecycle.a(new k(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // v4.InterfaceC5020b
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
