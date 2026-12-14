package A2;

import android.content.Context;
import c3.C1572p;
import hd.l0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f532a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f533b;

    public /* synthetic */ f(Context context, int i10) {
        this.f532a = i10;
        this.f533b = context;
    }

    @Override // gd.s
    public final Object get() {
        g3.g gVar;
        switch (this.f532a) {
            case 0:
                return k.t(this.f533b);
            case 1:
                return new Ae.d(this.f533b, 11);
            case 2:
                return new C1572p(new F2.m(this.f533b), new k3.l());
            case 3:
                return new f3.q(this.f533b);
            default:
                Context context = this.f533b;
                l0 l0Var = g3.g.f45146p;
                synchronized (g3.g.class) {
                    try {
                        if (g3.g.f45151v == null) {
                            Context applicationContext = context == null ? null : context.getApplicationContext();
                            HashMap hashMap = new HashMap(8);
                            hashMap.put(0, 1000000L);
                            hashMap.put(2, -9223372036854775807L);
                            hashMap.put(3, -9223372036854775807L);
                            hashMap.put(4, -9223372036854775807L);
                            hashMap.put(5, -9223372036854775807L);
                            hashMap.put(10, -9223372036854775807L);
                            hashMap.put(9, -9223372036854775807L);
                            hashMap.put(7, -9223372036854775807L);
                            g3.g.f45151v = new g3.g(applicationContext, hashMap);
                        }
                        gVar = g3.g.f45151v;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return gVar;
        }
    }
}
