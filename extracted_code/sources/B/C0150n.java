package B;

import h0.InterfaceC3475b0;

/* renamed from: B.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0150n implements h0.O0 {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f1234a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f1235b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC0159s f1236c;

    /* renamed from: d, reason: collision with root package name */
    public long f1237d;

    /* renamed from: e, reason: collision with root package name */
    public long f1238e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1239f;

    public /* synthetic */ C0150n(Q0 q02, Object obj, AbstractC0159s abstractC0159s, int i10) {
        this(q02, obj, (i10 & 4) != 0 ? null : abstractC0159s, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // h0.O0
    public final Object getValue() {
        return ((h0.H0) this.f1235b).getValue();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationState(value=");
        sb2.append(((h0.H0) this.f1235b).getValue());
        sb2.append(", velocity=");
        sb2.append(this.f1234a.f1067b.invoke(this.f1236c));
        sb2.append(", isRunning=");
        sb2.append(this.f1239f);
        sb2.append(", lastFrameTimeNanos=");
        sb2.append(this.f1237d);
        sb2.append(", finishedTimeNanos=");
        return Rh.C.r(sb2, this.f1238e, ')');
    }

    public C0150n(Q0 q02, Object obj, AbstractC0159s abstractC0159s, long j10, long j11, boolean z5) {
        AbstractC0159s abstractC0159s2;
        this.f1234a = q02;
        this.f1235b = androidx.compose.runtime.d.j(obj);
        if (abstractC0159s != null) {
            abstractC0159s2 = AbstractC0130d.e(abstractC0159s);
        } else {
            abstractC0159s2 = (AbstractC0159s) q02.f1066a.invoke(obj);
            abstractC0159s2.d();
        }
        this.f1236c = abstractC0159s2;
        this.f1237d = j10;
        this.f1238e = j11;
        this.f1239f = z5;
    }
}
