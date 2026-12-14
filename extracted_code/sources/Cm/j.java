package Cm;

import A.s0;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class j implements Dm.b {

    /* renamed from: a, reason: collision with root package name */
    public final i f2800a = new i();

    /* renamed from: b, reason: collision with root package name */
    public final s0 f2801b;

    public j() {
        new ConcurrentHashMap();
        this.f2801b = new s0(16);
    }

    @Override // Dm.b
    public final Am.a a() {
        return this.f2800a;
    }

    @Override // Dm.b
    public final String b() {
        throw new UnsupportedOperationException();
    }

    @Override // Dm.b
    public final Dm.a c() {
        return this.f2801b;
    }
}
