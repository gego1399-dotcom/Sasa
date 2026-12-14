package Of;

import Kf.l;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class a implements d {

    /* renamed from: f, reason: collision with root package name */
    public static final a f11398f;

    /* renamed from: a, reason: collision with root package name */
    public V2.f f11399a;

    /* renamed from: b, reason: collision with root package name */
    public Date f11400b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11401c;

    /* renamed from: d, reason: collision with root package name */
    public e f11402d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11403e;

    static {
        e eVar = new e();
        a aVar = new a();
        aVar.f11399a = new V2.f(9);
        aVar.f11402d = eVar;
        f11398f = aVar;
    }

    @Override // Of.d
    public final void a(boolean z5) {
        if (!this.f11403e && z5) {
            this.f11399a.getClass();
            Date date = new Date();
            Date date2 = this.f11400b;
            if (date2 == null || date.after(date2)) {
                this.f11400b = date;
                if (this.f11401c) {
                    Iterator it = Collections.unmodifiableCollection(c.f11405c.f11407b).iterator();
                    while (it.hasNext()) {
                        Vf.a aVar = ((l) it.next()).f9224e;
                        Date date3 = this.f11400b;
                        aVar.e(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f11403e = z5;
    }
}
