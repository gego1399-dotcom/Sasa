package r;

import Rd.A0;
import V2.w;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4674a extends A0 {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C4674a f54417c;

    /* renamed from: d, reason: collision with root package name */
    public static final w f54418d = new w(1);

    /* renamed from: b, reason: collision with root package name */
    public final c f54419b = new c();

    public static C4674a Z() {
        if (f54417c != null) {
            return f54417c;
        }
        synchronized (C4674a.class) {
            try {
                if (f54417c == null) {
                    f54417c = new C4674a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f54417c;
    }
}
