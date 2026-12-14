package Eb;

import android.os.Bundle;
import androidx.room.I;
import com.google.android.gms.tasks.Task;
import tc.InterfaceC4873i;

/* loaded from: classes3.dex */
public final /* synthetic */ class o implements InterfaceC4873i {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ o f4203a = new o();

    @Override // tc.InterfaceC4873i
    public final Task r(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i10 = a.f4159h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? I.Y0(bundle) : I.Y0(null);
    }
}
