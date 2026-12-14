package hd;

import java.util.Map;

/* renamed from: hd.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3586s extends AbstractC3581m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46327a;

    /* renamed from: b, reason: collision with root package name */
    public int f46328b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3587t f46329c;

    public C3586s(C3587t c3587t, int i10) {
        this.f46329c = c3587t;
        Object obj = C3587t.f46337j;
        this.f46327a = c3587t.k()[i10];
        this.f46328b = i10;
    }

    public final void a() {
        int i10 = this.f46328b;
        Object obj = this.f46327a;
        C3587t c3587t = this.f46329c;
        if (i10 != -1 && i10 < c3587t.size()) {
            if (Ol.l.w(obj, c3587t.k()[this.f46328b])) {
                return;
            }
        }
        Object obj2 = C3587t.f46337j;
        this.f46328b = c3587t.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f46327a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C3587t c3587t = this.f46329c;
        Map c2 = c3587t.c();
        if (c2 != null) {
            return c2.get(this.f46327a);
        }
        a();
        int i10 = this.f46328b;
        if (i10 == -1) {
            return null;
        }
        return c3587t.l()[i10];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C3587t c3587t = this.f46329c;
        Map c2 = c3587t.c();
        Object obj2 = this.f46327a;
        if (c2 != null) {
            return c2.put(obj2, obj);
        }
        a();
        int i10 = this.f46328b;
        if (i10 == -1) {
            c3587t.put(obj2, obj);
            return null;
        }
        Object obj3 = c3587t.l()[i10];
        c3587t.l()[this.f46328b] = obj;
        return obj3;
    }
}
