package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes3.dex */
public final /* synthetic */ class D6 implements gd.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29628b;

    public /* synthetic */ D6(int i10, Object obj) {
        this.f29627a = i10;
        this.f29628b = obj;
    }

    @Override // gd.e
    public final Object apply(Object obj) {
        switch (this.f29627a) {
            case 0:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((G6) this.f29628b).f29693c)), (Throwable) obj);
                return null;
            case 1:
                C2261o6 c2261o6 = (C2261o6) obj;
                R7 r7 = M6.f29832a;
                String str = (String) this.f29628b;
                C2221k6 c2221k6 = (C2221k6) c2261o6.s(str, C2231l6.t()).j();
                if (!Collections.unmodifiableList(((C2231l6) c2221k6.f30299b).s()).contains("")) {
                    c2221k6.c();
                    ((C2231l6) c2221k6.f30299b).u("");
                }
                C2251n6 c2251n6 = (C2251n6) c2261o6.j();
                c2221k6.c();
                ((C2231l6) c2221k6.f30299b).v("");
                C2231l6 c2231l6 = (C2231l6) c2221k6.f();
                c2251n6.c();
                ((C2261o6) c2251n6.f30299b).u().put(str, c2231l6);
                return (C2261o6) c2251n6.f();
            default:
                C2212j7 c2212j7 = (C2212j7) this.f29628b;
                C2211j6 c2211j6 = (C2211j6) obj;
                M2 m22 = new M2(2);
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                try {
                    try {
                        synchronized (C2212j7.f30270j) {
                            C2282q7 c2282q7 = (C2282q7) c2212j7.f30275d.get();
                            Uri uri = c2212j7.f30278g;
                            M2 m23 = new M2(c2211j6.s());
                            m23.f29821c = new M2[]{m22};
                            c2282q7.a(uri, m23);
                            c2212j7.f30279h = c2211j6.s();
                        }
                        synchronized (C2212j7.f30271k) {
                            C2282q7 c2282q72 = (C2282q7) c2212j7.f30275d.get();
                            Uri uri2 = c2212j7.f30280i;
                            M2 m24 = new M2(c2211j6.t());
                            m24.f29821c = new M2[]{m22};
                            c2282q72.a(uri2, m24);
                            c2211j6.t();
                        }
                        return null;
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                } finally {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
        }
    }
}
