package dl;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* renamed from: dl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3034c extends AbstractC3066s0 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f42979h = AtomicReferenceFieldUpdater.newUpdater(C3034c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final C3056n f42980e;

    /* renamed from: f, reason: collision with root package name */
    public Y f42981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3038e f42982g;

    public C3034c(C3038e c3038e, C3056n c3056n) {
        this.f42982g = c3038e;
        this.f42980e = c3056n;
    }

    @Override // dl.AbstractC3066s0
    public final boolean j() {
        return false;
    }

    @Override // dl.AbstractC3066s0
    public final void k(Throwable th2) {
        C3056n c3056n = this.f42980e;
        if (th2 != null) {
            c3056n.getClass();
            Od.w E10 = c3056n.E(new C3070w(th2, false), null);
            if (E10 != null) {
                c3056n.x(E10);
                C3036d c3036d = (C3036d) f42979h.get(this);
                if (c3036d != null) {
                    c3036d.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C3038e.f42987b;
        C3038e c3038e = this.f42982g;
        if (atomicIntegerFieldUpdater.decrementAndGet(c3038e) == 0) {
            M[] mArr = c3038e.f42988a;
            ArrayList arrayList = new ArrayList(mArr.length);
            for (M m : mArr) {
                arrayList.add(m.c());
            }
            c3056n.resumeWith(Result.m66constructorimpl(arrayList));
        }
    }
}
