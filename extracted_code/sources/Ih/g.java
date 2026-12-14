package Ih;

import F2.o;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.framework.common.ContainerUtils;
import de.C2957h;
import ge.k;
import ie.C3759b;
import java.util.HashMap;
import java.util.Map;
import le.l;
import le.r;

/* loaded from: classes4.dex */
public final class g implements ge.c {

    /* renamed from: c, reason: collision with root package name */
    public static volatile g f8118c;

    /* renamed from: d, reason: collision with root package name */
    public static g f8119d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8120a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8121b;

    public g(String str) {
        this.f8120a = 8;
        this.f8121b = new HashMap();
        e("&pa", str);
    }

    public static g c() {
        if (f8118c == null) {
            synchronized (g.class) {
                try {
                    if (f8118c == null) {
                        f8118c = new g(0);
                    }
                } finally {
                }
            }
        }
        return f8118c;
    }

    public static g d() {
        if (f8119d == null) {
            f8119d = new g(2);
        }
        return f8119d;
    }

    public c a(String str) {
        return (c) this.f8121b.get(str);
    }

    public f b(String str) {
        return (f) this.f8121b.get(str);
    }

    public void e(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.f8121b.put(str, str2);
    }

    @Override // ge.c
    public Object f(C2957h c2957h, Object obj, Object obj2) {
        this.f8121b.put(c2957h.B(), ((r) obj).e0(true));
        return null;
    }

    public void g(String str) {
        this.f8121b.remove(str);
    }

    public void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (this.f8121b) {
            this.f8121b.put(str, str2);
        }
    }

    public void i(C3759b c3759b) {
        int i10 = c3759b.f47138a;
        l lVar = c3759b.f47139b;
        le.c cVar = c3759b.f47141d;
        k.b("Only child changes supported for tracking", i10 == 2 || i10 == 4 || i10 == 1);
        k.c(!cVar.equals(le.c.f51391d));
        HashMap hashMap = this.f8121b;
        if (!hashMap.containsKey(cVar)) {
            hashMap.put(cVar, c3759b);
            return;
        }
        C3759b c3759b2 = (C3759b) hashMap.get(cVar);
        int i11 = c3759b2.f47138a;
        l lVar2 = c3759b2.f47140c;
        if (i10 == 2 && i11 == 1) {
            hashMap.put(cVar, new C3759b(4, lVar, cVar, null, c3759b2.f47139b));
            return;
        }
        if (i10 == 1 && i11 == 2) {
            hashMap.remove(cVar);
            return;
        }
        if (i10 == 1 && i11 == 4) {
            hashMap.put(cVar, new C3759b(1, lVar2, cVar, null, null));
            return;
        }
        if (i10 == 4 && i11 == 2) {
            hashMap.put(cVar, new C3759b(2, lVar, cVar, null, null));
            return;
        }
        if (i10 == 4 && i11 == 4) {
            hashMap.put(cVar, new C3759b(4, lVar, cVar, null, lVar2));
            return;
        }
        throw new IllegalStateException("Illegal combination of changes: " + c3759b + " occurred after " + c3759b2);
    }

    public String toString() {
        switch (this.f8120a) {
            case 8:
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : this.f8121b.entrySet()) {
                    if (((String) entry.getKey()).startsWith(ContainerUtils.FIELD_DELIMITER)) {
                        hashMap.put(((String) entry.getKey()).substring(1), (String) entry.getValue());
                    } else {
                        hashMap.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                return wb.f.a(1, hashMap);
            default:
                return super.toString();
        }
    }

    public g(A8.a aVar) {
        this.f8120a = 6;
        this.f8121b = new HashMap();
    }

    public g(int i10) {
        this.f8120a = i10;
        switch (i10) {
            case 1:
                this.f8121b = new HashMap();
                break;
            case 2:
                this.f8121b = new HashMap();
                break;
            case 3:
            case 5:
            case 6:
            default:
                this.f8121b = new HashMap();
                break;
            case 4:
                this.f8121b = new HashMap();
                break;
            case 7:
                this.f8121b = new HashMap();
                break;
        }
    }

    public g(String str, o oVar) {
        this.f8120a = 3;
        this.f8121b = new HashMap();
    }

    public g(HashMap hashMap) {
        this.f8120a = 5;
        this.f8121b = hashMap;
    }
}
