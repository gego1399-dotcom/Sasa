package O2;

import Fi.N;
import android.os.Looper;
import com.huawei.hms.support.api.entity.auth.AuthCode;

/* loaded from: classes.dex */
public final class g implements i {
    @Override // O2.i
    public final void b(Looper looper, J2.i iVar) {
    }

    @Override // O2.i
    public final N c(e eVar, androidx.media3.common.b bVar) {
        if (bVar.f21812r == null) {
            return null;
        }
        return new N(24, new c(AuthCode.StatusCode.WAITING_CONNECT, new l()));
    }

    @Override // O2.i
    public final int d(androidx.media3.common.b bVar) {
        return bVar.f21812r != null ? 1 : 0;
    }
}
