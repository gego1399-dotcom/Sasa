package Af;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class e implements InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f823a;

    public e() {
        this.f823a = new CountDownLatch(1);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        this.f823a.countDown();
    }
}
