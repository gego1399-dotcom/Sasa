package g;

import Y3.c;
import e.C3077C;

/* renamed from: g.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3325b {

    /* renamed from: a, reason: collision with root package name */
    public final c f44861a;

    /* renamed from: b, reason: collision with root package name */
    public final C3077C f44862b;

    /* JADX WARN: Multi-variable type inference failed */
    public C3325b(c cVar, C3077C c3077c) {
        this.f44861a = cVar;
        this.f44862b = c3077c;
        if ((cVar == null ? c3077c : cVar) == null) {
            throw new IllegalArgumentException("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        }
    }
}
