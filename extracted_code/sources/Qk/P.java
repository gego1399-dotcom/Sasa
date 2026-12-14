package Qk;

import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class P {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13001a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13002b;

    /* renamed from: c, reason: collision with root package name */
    public final Rk.b f13003c;

    /* renamed from: d, reason: collision with root package name */
    public final Rk.e f13004d;

    /* renamed from: e, reason: collision with root package name */
    public final Rk.f f13005e;

    /* renamed from: f, reason: collision with root package name */
    public int f13006f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayDeque f13007g;

    /* renamed from: h, reason: collision with root package name */
    public Zk.n f13008h;

    public P(boolean z5, boolean z6, Rk.b typeSystemContext, Rk.e kotlinTypePreparator, Rk.f kotlinTypeRefiner) {
        Intrinsics.d(typeSystemContext, "typeSystemContext");
        Intrinsics.d(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f13001a = z5;
        this.f13002b = z6;
        this.f13003c = typeSystemContext;
        this.f13004d = kotlinTypePreparator;
        this.f13005e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f13007g;
        Intrinsics.checkNotNull(arrayDeque);
        arrayDeque.clear();
        Zk.n nVar = this.f13008h;
        Intrinsics.checkNotNull(nVar);
        nVar.clear();
    }

    public final void b() {
        if (this.f13007g == null) {
            this.f13007g = new ArrayDeque(4);
        }
        if (this.f13008h == null) {
            this.f13008h = new Zk.n();
        }
    }

    public final e0 c(Tk.c type) {
        Intrinsics.d(type, "type");
        return this.f13004d.a(type);
    }

    public final AbstractC0744z d(Tk.c type) {
        Intrinsics.d(type, "type");
        this.f13005e.getClass();
        return (AbstractC0744z) type;
    }
}
