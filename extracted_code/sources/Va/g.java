package Va;

import android.app.Dialog;
import androidx.fragment.app.N;
import com.facebook.login.DeviceAuthDialog;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class g extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DeviceAuthDialog f16939a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(DeviceAuthDialog deviceAuthDialog, N n) {
        super(n, R.style.com_facebook_auth_dialog);
        this.f16939a = deviceAuthDialog;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f16939a.getClass();
        super.onBackPressed();
    }
}
