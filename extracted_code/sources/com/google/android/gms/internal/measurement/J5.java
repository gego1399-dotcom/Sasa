package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import y.C5261d;
import y.C5263f;

/* loaded from: classes3.dex */
public abstract class J5 {

    /* renamed from: a, reason: collision with root package name */
    public static final C5263f f29758a = new C5263f(0);

    public static synchronized void a() {
        synchronized (J5.class) {
            C5263f c5263f = f29758a;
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
