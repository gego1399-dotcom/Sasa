package dl;

import kotlin.Unit;

/* renamed from: dl.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3033b0 extends AbstractRunnableC3037d0 {

    /* renamed from: c, reason: collision with root package name */
    public final C3056n f42977c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC3041f0 f42978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3033b0(AbstractC3041f0 abstractC3041f0, long j10, C3056n c3056n) {
        super(j10);
        this.f42978d = abstractC3041f0;
        this.f42977c = c3056n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42977c.C(this.f42978d, Unit.INSTANCE);
    }

    @Override // dl.AbstractRunnableC3037d0
    public final String toString() {
        return super.toString() + this.f42977c;
    }
}
