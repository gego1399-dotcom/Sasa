package be;

import android.location.Location;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.identity.C2104j;
import com.google.android.gms.tasks.Task;
import java.util.Objects;
import tc.C4874j;
import tc.InterfaceC4867c;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class f implements InterfaceC4867c, InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f23007b;

    public /* synthetic */ f(int i10, C4874j c4874j) {
        this.f23006a = i10;
        this.f23007b = c4874j;
    }

    @Override // tc.InterfaceC4867c
    public /* synthetic */ Object e(Task task) {
        Api api = C2104j.m;
        boolean m = task.m();
        C4874j c4874j = this.f23007b;
        if (m) {
            c4874j.d((Location) task.j());
            return null;
        }
        Exception i10 = task.i();
        Objects.requireNonNull(i10);
        c4874j.c(i10);
        return null;
    }

    @Override // tc.InterfaceC4870f
    public /* synthetic */ void onComplete(Task task) {
        if (task.m()) {
            return;
        }
        Exception i10 = task.i();
        Objects.requireNonNull(i10);
        this.f23007b.c(i10);
    }
}
