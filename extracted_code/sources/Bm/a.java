package Bm;

import Cm.h;
import java.util.Queue;

/* loaded from: classes4.dex */
public final class a extends Cm.a {

    /* renamed from: a, reason: collision with root package name */
    public String f2189a;

    /* renamed from: b, reason: collision with root package name */
    public h f2190b;

    /* renamed from: c, reason: collision with root package name */
    public Queue f2191c;

    @Override // Am.b
    public final boolean c() {
        return true;
    }

    @Override // Am.b
    public final boolean d() {
        return true;
    }

    @Override // Am.b
    public final boolean e() {
        return true;
    }

    @Override // Am.b
    public final boolean f() {
        return true;
    }

    @Override // Am.b
    public final String getName() {
        return this.f2189a;
    }

    @Override // Am.b
    public final boolean k() {
        return true;
    }

    @Override // Cm.a
    public final void u(int i10, Object[] objArr) {
        b bVar = new b();
        System.currentTimeMillis();
        bVar.f2192a = i10;
        bVar.f2193b = this.f2190b;
        Thread.currentThread().getName();
        bVar.f2194c = objArr;
        this.f2191c.add(bVar);
    }
}
