package ue;

import java.util.Date;
import java.util.HashMap;
import se.g;
import te.InterfaceC4882a;

/* loaded from: classes.dex */
public final class d implements InterfaceC4882a {

    /* renamed from: f, reason: collision with root package name */
    public static final C4924b f55481f;

    /* renamed from: g, reason: collision with root package name */
    public static final C4924b f55482g;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f55484a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f55485b;

    /* renamed from: c, reason: collision with root package name */
    public final C4923a f55486c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f55487d;

    /* renamed from: e, reason: collision with root package name */
    public static final C4923a f55480e = new C4923a();

    /* renamed from: h, reason: collision with root package name */
    public static final c f55483h = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [ue.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ue.b] */
    static {
        final int i10 = 0;
        f55481f = new se.f() { // from class: ue.b
            @Override // se.InterfaceC4801a
            public final void a(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        ((g) obj2).a((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i11 = 1;
        f55482g = new se.f() { // from class: ue.b
            @Override // se.InterfaceC4801a
            public final void a(Object obj, Object obj2) {
                switch (i11) {
                    case 0:
                        ((g) obj2).a((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public d() {
        HashMap hashMap = new HashMap();
        this.f55484a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f55485b = hashMap2;
        this.f55486c = f55480e;
        this.f55487d = false;
        hashMap2.put(String.class, f55481f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, f55482g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, f55483h);
        hashMap.remove(Date.class);
    }

    public final InterfaceC4882a a(Class cls, se.d dVar) {
        this.f55484a.put(cls, dVar);
        this.f55485b.remove(cls);
        return this;
    }
}
