package androidx.fragment.app;

import i.AbstractC3615b;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1324x extends AbstractC3615b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f21640a;

    public C1324x(AtomicReference atomicReference) {
        this.f21640a = atomicReference;
    }

    @Override // i.AbstractC3615b
    public final void a(Object obj) {
        AbstractC3615b abstractC3615b = (AbstractC3615b) this.f21640a.get();
        if (abstractC3615b == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC3615b.a(obj);
    }
}
