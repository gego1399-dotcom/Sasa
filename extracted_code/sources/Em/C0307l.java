package Em;

import java.util.concurrent.CompletableFuture;

/* renamed from: Em.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0307l extends CompletableFuture {

    /* renamed from: a, reason: collision with root package name */
    public final C f4452a;

    public C0307l(C c2) {
        this.f4452a = c2;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        if (z5) {
            this.f4452a.cancel();
        }
        return super.cancel(z5);
    }
}
