package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1339m implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21735a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21736b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f21737c;

    public C1339m(InterfaceC1348w interfaceC1348w) {
        this.f21736b = interfaceC1348w;
        C1331e c1331e = C1331e.f21717c;
        Class<?> cls = interfaceC1348w.getClass();
        C1329c c1329c = (C1329c) c1331e.f21718a.get(cls);
        this.f21737c = c1329c == null ? c1331e.a(cls, null) : c1329c;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        switch (this.f21735a) {
            case 0:
                if (enumC1342p == EnumC1342p.ON_START) {
                    ((r) this.f21736b).c(this);
                    ((m4.d) this.f21737c).d();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((C1329c) this.f21737c).f21706a;
                List list = (List) hashMap.get(enumC1342p);
                Object obj = this.f21736b;
                C1329c.a(list, interfaceC1349x, enumC1342p, obj);
                C1329c.a((List) hashMap.get(EnumC1342p.ON_ANY), interfaceC1349x, enumC1342p, obj);
                break;
        }
    }

    public C1339m(r rVar, m4.d dVar) {
        this.f21736b = rVar;
        this.f21737c = dVar;
    }
}
