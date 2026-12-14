package qj;

import Hk.b;
import Hk.c;
import P4.y;
import android.content.Intent;
import android.content.SharedPreferences;
import com.adjust.sdk.Constants;
import com.facebook.AuthenticationToken;
import com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver;
import dc.AbstractC2931r0;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import o2.C4479d;
import org.json.JSONException;
import sk.C4810f;
import sk.C4814j;
import sk.k;
import ug.O;
import y2.C5290c;
import ya.C5331e;
import ya.o;

/* renamed from: qj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4667a {
    public static final Object a(Object possiblyPrimitiveType, boolean z5) {
        c cVar;
        Intrinsics.d(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!z5) {
            return possiblyPrimitiveType;
        }
        k kVar = (k) possiblyPrimitiveType;
        if (!(kVar instanceof C4814j) || (cVar = ((C4814j) kVar).f54927i) == null) {
            return kVar;
        }
        String e10 = b.c(cVar.e()).e();
        Intrinsics.c(e10, "byFqNameWithoutInnerClas…apperFqName).internalName");
        return C4810f.d(e10);
    }

    public static String b(String str) {
        try {
            return URLEncoder.encode(str, Constants.ENCODING).replace("+", "%20").replace("%21", "!").replace("%27", "'").replace("%28", "(").replace("%29", ")").replace("%7E", "~");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static O c(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.CharacteristicProperty>");
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.UniversalBleDescriptor>");
        return new O((String) obj, (List) obj2, (List) obj3);
    }

    public static void d(AuthenticationToken authenticationToken) {
        tj.c cVar = C5331e.f58415d;
        C5331e c5331e = C5331e.f58416e;
        if (c5331e == null) {
            synchronized (cVar) {
                c5331e = C5331e.f58416e;
                if (c5331e == null) {
                    C5290c a2 = C5290c.a(o.a());
                    Intrinsics.c(a2, "getInstance(applicationContext)");
                    C5331e c5331e2 = new C5331e(a2, new C4479d(29));
                    C5331e.f58416e = c5331e2;
                    c5331e = c5331e2;
                }
            }
        }
        C4479d c4479d = c5331e.f58418b;
        AuthenticationToken authenticationToken2 = c5331e.f58419c;
        c5331e.f58419c = authenticationToken;
        if (authenticationToken != null) {
            try {
                ((SharedPreferences) c4479d.f53358b).edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", authenticationToken.a().toString()).apply();
            } catch (JSONException unused) {
            }
        } else {
            ((SharedPreferences) c4479d.f53358b).edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
            y.z(o.a());
        }
        if (authenticationToken2 == null ? authenticationToken == null : Intrinsics.areEqual(authenticationToken2, authenticationToken)) {
            return;
        }
        Intent intent = new Intent(o.a(), (Class<?>) AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", authenticationToken2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", authenticationToken);
        c5331e.f58417a.c(intent);
    }

    public static String e(int i10, String str) {
        if (i10 > 0) {
            return AbstractC4307q.e(str.length() + 11, i10, str);
        }
        AbstractC2931r0.I("index out of range for prefix", str);
        return "";
    }
}
