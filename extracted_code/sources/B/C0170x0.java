package B;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.x0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0170x0 implements InterfaceC0140i {

    /* renamed from: a, reason: collision with root package name */
    public final R0 f1308a;

    /* renamed from: b, reason: collision with root package name */
    public final Q0 f1309b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1310c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1311d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC0159s f1312e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC0159s f1313f;

    /* renamed from: g, reason: collision with root package name */
    public final AbstractC0159s f1314g;

    /* renamed from: h, reason: collision with root package name */
    public long f1315h;

    /* renamed from: i, reason: collision with root package name */
    public AbstractC0159s f1316i;

    public C0170x0(InterfaceC0148m interfaceC0148m, Q0 q02, Object obj, Object obj2, AbstractC0159s abstractC0159s) {
        this.f1308a = interfaceC0148m.a(q02);
        this.f1309b = q02;
        this.f1310c = obj2;
        this.f1311d = obj;
        this.f1312e = (AbstractC0159s) q02.f1066a.invoke(obj);
        Function1 function1 = q02.f1066a;
        this.f1313f = (AbstractC0159s) function1.invoke(obj2);
        this.f1314g = abstractC0159s != null ? AbstractC0130d.e(abstractC0159s) : ((AbstractC0159s) function1.invoke(obj)).c();
        this.f1315h = -1L;
    }

    @Override // B.InterfaceC0140i
    public final boolean a() {
        return this.f1308a.a();
    }

    @Override // B.InterfaceC0140i
    public final AbstractC0159s b(long j10) {
        if (!c(j10)) {
            return this.f1308a.p(j10, this.f1312e, this.f1313f, this.f1314g);
        }
        AbstractC0159s abstractC0159s = this.f1316i;
        if (abstractC0159s != null) {
            return abstractC0159s;
        }
        AbstractC0159s j11 = this.f1308a.j(this.f1312e, this.f1313f, this.f1314g);
        this.f1316i = j11;
        return j11;
    }

    @Override // B.InterfaceC0140i
    public final long d() {
        if (this.f1315h < 0) {
            this.f1315h = this.f1308a.b(this.f1312e, this.f1313f, this.f1314g);
        }
        return this.f1315h;
    }

    @Override // B.InterfaceC0140i
    public final Q0 e() {
        return this.f1309b;
    }

    @Override // B.InterfaceC0140i
    public final Object f(long j10) {
        if (c(j10)) {
            return this.f1310c;
        }
        AbstractC0159s s6 = this.f1308a.s(j10, this.f1312e, this.f1313f, this.f1314g);
        int b7 = s6.b();
        for (int i10 = 0; i10 < b7; i10++) {
            if (Float.isNaN(s6.a(i10))) {
                X.b("AnimationVector cannot contain a NaN. " + s6 + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return this.f1309b.f1067b.invoke(s6);
    }

    @Override // B.InterfaceC0140i
    public final Object g() {
        return this.f1310c;
    }

    public final void h(Object obj) {
        if (Intrinsics.areEqual(obj, this.f1311d)) {
            return;
        }
        this.f1311d = obj;
        this.f1312e = (AbstractC0159s) this.f1309b.f1066a.invoke(obj);
        this.f1316i = null;
        this.f1315h = -1L;
    }

    public final void i(Object obj) {
        if (Intrinsics.areEqual(this.f1310c, obj)) {
            return;
        }
        this.f1310c = obj;
        this.f1313f = (AbstractC0159s) this.f1309b.f1066a.invoke(obj);
        this.f1316i = null;
        this.f1315h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f1311d + " -> " + this.f1310c + ",initial velocity: " + this.f1314g + ", duration: " + (d() / 1000000) + " ms,animationSpec: " + this.f1308a;
    }
}
