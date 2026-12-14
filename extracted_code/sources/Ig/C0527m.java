package Ig;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: Ig.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0527m extends r {

    /* renamed from: p, reason: collision with root package name */
    public static final C0520f f8054p = new C0520f(2);
    public final r n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f8055o;

    public C0527m(r rVar, int i10) {
        this.f8055o = i10;
        this.n = rVar;
    }

    public final Collection a() {
        switch (this.f8055o) {
            case 0:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        switch (this.f8055o) {
            case 0:
                Collection a2 = a();
                yVar.N0();
                while (yVar.hasNext()) {
                    ((ArrayList) a2).add(this.n.fromJson(yVar));
                }
                yVar.I0();
                return a2;
            default:
                Collection a10 = a();
                yVar.N0();
                while (yVar.hasNext()) {
                    a10.add(this.n.fromJson(yVar));
                }
                yVar.I0();
                return a10;
        }
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        switch (this.f8055o) {
            case 0:
                e10.a();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    this.n.toJson(e10, it.next());
                }
                e10.d();
                break;
            default:
                e10.a();
                Iterator it2 = ((Collection) obj).iterator();
                while (it2.hasNext()) {
                    this.n.toJson(e10, it2.next());
                }
                e10.d();
                break;
        }
    }

    public final String toString() {
        return this.n + ".collection()";
    }
}
