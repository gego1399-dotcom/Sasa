package tj;

import Na.N;
import android.graphics.Path;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.Profile;
import io.sentry.protocol.User;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import w.InterfaceC5075b;
import ya.B;
import ya.i;

/* loaded from: classes.dex */
public final class c implements InterfaceC5075b, N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55240a;

    public /* synthetic */ c(int i10) {
        this.f55240a = i10;
    }

    public static String a(e eVar) {
        StringBuilder sb2 = new StringBuilder("" + eVar.f55242a);
        int i10 = eVar.f55242a;
        if (5 == i10 || 6 == i10) {
            sb2.append(eVar.f55246e);
            sb2.append("-");
        }
        String str = eVar.f55244c;
        if (str != null && str.length() != 0 && !"/".equals(eVar.f55244c)) {
            sb2.append(eVar.f55244c);
            sb2.append(",");
        }
        int i11 = eVar.f55243b;
        if (i11 >= 0) {
            sb2.append(i11);
        }
        Object obj = eVar.f55245d;
        if (obj != null) {
            sb2.append(obj);
        }
        Logger logger = d.f55241a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("encoded " + eVar + " as " + ((Object) sb2));
        }
        return sb2.toString();
    }

    public static Path b(float f6, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f6, f10);
        path.lineTo(f11, f12);
        return path;
    }

    @Override // Na.N
    public void d(i iVar) {
        Log.e("Profile", Intrinsics.j(iVar, "Got unexpected exception: "));
    }

    @Override // Na.N
    public void k(JSONObject jSONObject) {
        String optString = jSONObject == null ? null : jSONObject.optString(User.JsonKeys.ID);
        if (optString == null) {
            Log.w("Profile", "No user ID returned on Me request");
            return;
        }
        String optString2 = jSONObject.optString("link");
        String optString3 = jSONObject.optString("profile_picture", null);
        B.f58369d.d().a(new Profile(optString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), optString2 != null ? Uri.parse(optString2) : null, optString3 != null ? Uri.parse(optString3) : null), true);
    }

    @Override // w.InterfaceC5075b
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
        return bundle;
    }
}
