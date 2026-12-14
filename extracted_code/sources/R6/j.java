package R6;

import androidx.lifecycle.r;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f13764a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y.i f13765b;

    public j(Y.i iVar, r rVar) {
        this.f13765b = iVar;
        this.f13764a = rVar;
    }

    @Override // R6.i
    public final void onDestroy() {
        ((HashMap) this.f13765b.f18534a).remove(this.f13764a);
    }

    @Override // R6.i
    public final void onStart() {
    }

    @Override // R6.i
    public final void onStop() {
    }
}
