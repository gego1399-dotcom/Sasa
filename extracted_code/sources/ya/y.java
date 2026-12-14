package ya;

import com.facebook.FacebookRequestError;
import com.huawei.hms.android.SystemUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f58469e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f58470a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f58471b;

    /* renamed from: c, reason: collision with root package name */
    public final FacebookRequestError f58472c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f58473d;

    public y(v request, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        Intrinsics.d(request, "request");
        this.f58470a = httpURLConnection;
        this.f58471b = jSONObject;
        this.f58472c = facebookRequestError;
        this.f58473d = jSONObject;
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f58470a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode())}, 1));
        } catch (IOException unused) {
            str = SystemUtils.UNKNOWN;
        }
        StringBuilder v10 = Rh.C.v("{Response:  responseCode: ", str, ", graphObject: ");
        v10.append(this.f58471b);
        v10.append(", error: ");
        v10.append(this.f58472c);
        v10.append("}");
        String sb2 = v10.toString();
        Intrinsics.c(sb2, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return sb2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(v request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, jSONObject, null, null);
        Intrinsics.d(request, "request");
        Intrinsics.d(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(v request, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(request, httpURLConnection, null, null, facebookRequestError);
        Intrinsics.d(request, "request");
    }
}
