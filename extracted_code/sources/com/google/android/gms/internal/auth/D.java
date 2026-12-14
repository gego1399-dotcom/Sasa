package com.google.android.gms.internal.auth;

import java.util.Iterator;
import y.C5261d;
import y.C5263f;

/* loaded from: classes3.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final C5263f f29349a = new C5263f(0);

    public static synchronized void a() {
        synchronized (D.class) {
            C5263f c5263f = f29349a;
            Iterator it = ((C5261d) c5263f.values()).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            c5263f.clear();
        }
    }
}
