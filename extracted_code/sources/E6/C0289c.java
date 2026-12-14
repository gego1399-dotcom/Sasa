package E6;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: E6.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0289c extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    public final C6.f f4003a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4004b;

    /* renamed from: c, reason: collision with root package name */
    public E f4005c;

    public C0289c(C6.f fVar, x xVar, ReferenceQueue referenceQueue) {
        super(xVar, referenceQueue);
        Y6.g.c(fVar, "Argument must not be null");
        this.f4003a = fVar;
        boolean z5 = xVar.f4120a;
        this.f4005c = null;
        this.f4004b = z5;
    }
}
