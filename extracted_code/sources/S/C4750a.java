package s;

import java.util.HashMap;

/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4750a extends C4757h {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f54702e = new HashMap();

    @Override // s.C4757h
    public final C4753d f(Object obj) {
        return (C4753d) this.f54702e.get(obj);
    }

    @Override // s.C4757h
    public final Object n(Object obj, Object obj2) {
        C4753d f6 = f(obj);
        if (f6 != null) {
            return f6.f54704b;
        }
        C4753d c4753d = new C4753d(obj, obj2);
        this.f54715d++;
        C4753d c4753d2 = this.f54713b;
        if (c4753d2 == null) {
            this.f54712a = c4753d;
            this.f54713b = c4753d;
        } else {
            c4753d2.f54705c = c4753d;
            c4753d.f54706d = c4753d2;
            this.f54713b = c4753d;
        }
        this.f54702e.put(obj, c4753d);
        return null;
    }

    @Override // s.C4757h
    public final Object r(Object obj) {
        Object r5 = super.r(obj);
        this.f54702e.remove(obj);
        return r5;
    }
}
