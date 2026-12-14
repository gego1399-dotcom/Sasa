package Na;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Na.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogC0619o extends Y {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f10676o = 0;
    public boolean n;

    public static void g(DialogC0619o dialogC0619o) {
        super.cancel();
    }

    @Override // Na.Y
    public final Bundle c(String str) {
        Bundle v02 = P4.y.v0(Uri.parse(str).getQuery());
        String string = v02.getString("bridge_args");
        v02.remove("bridge_args");
        if (!P4.y.l0(string)) {
            try {
                v02.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", AbstractC0609e.a(new JSONObject(string)));
            } catch (JSONException unused) {
                HashSet hashSet = ya.o.f58431a;
            }
        }
        String string2 = v02.getString("method_results");
        v02.remove("method_results");
        if (!P4.y.l0(string2)) {
            try {
                v02.putBundle("com.facebook.platform.protocol.RESULT_ARGS", AbstractC0609e.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                HashSet hashSet2 = ya.o.f58431a;
            }
        }
        v02.remove("version");
        v02.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", H.f10609c[0].intValue());
        return v02;
    }

    @Override // Na.Y, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        X x10 = this.f10638d;
        if (!this.f10645k || this.f10643i || x10 == null || !x10.isShown()) {
            super.cancel();
        } else {
            if (this.n) {
                return;
            }
            this.n = true;
            x10.loadUrl(Intrinsics.j("(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();", "javascript:"));
            new Handler(Looper.getMainLooper()).postDelayed(new A2.b(12, this), 1500L);
        }
    }
}
