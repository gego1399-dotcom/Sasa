package Yd;

import V2.r;
import com.google.firebase.FirebaseApp;
import de.C2954e;
import de.q;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f18731a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final FirebaseApp f18732b;

    /* renamed from: c, reason: collision with root package name */
    public final Ve.a f18733c;

    /* renamed from: d, reason: collision with root package name */
    public final r f18734d;

    public i(FirebaseApp firebaseApp, Id.r rVar, Id.r rVar2) {
        this.f18732b = firebaseApp;
        this.f18733c = new Ve.a(rVar);
        this.f18734d = new r(rVar2);
    }

    public final synchronized h a(q qVar) {
        h hVar;
        try {
            hVar = (h) this.f18731a.get(qVar);
            if (hVar == null) {
                C2954e c2954e = new C2954e();
                if (!this.f18732b.isDefaultApp()) {
                    FirebaseApp firebaseApp = this.f18732b;
                    firebaseApp.a();
                    c2954e.i(firebaseApp.f32991b);
                }
                c2954e.g(this.f18732b);
                c2954e.f(this.f18733c);
                c2954e.e(this.f18734d);
                h hVar2 = new h(c2954e, qVar);
                this.f18731a.put(qVar, hVar2);
                hVar = hVar2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return hVar;
    }
}
