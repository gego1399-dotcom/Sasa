package Nl;

import Vl.C1022m;
import com.adjust.sdk.Constants;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final C0631c[] f10901a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f10902b;

    static {
        C0631c c0631c = new C0631c(C0631c.f10882i, "");
        C1022m c1022m = C0631c.f10879f;
        C0631c c0631c2 = new C0631c(c1022m, "GET");
        C0631c c0631c3 = new C0631c(c1022m, "POST");
        C1022m c1022m2 = C0631c.f10880g;
        C0631c c0631c4 = new C0631c(c1022m2, "/");
        C0631c c0631c5 = new C0631c(c1022m2, "/index.html");
        C1022m c1022m3 = C0631c.f10881h;
        C0631c c0631c6 = new C0631c(c1022m3, "http");
        C0631c c0631c7 = new C0631c(c1022m3, Constants.SCHEME);
        C1022m c1022m4 = C0631c.f10878e;
        C0631c[] c0631cArr = {c0631c, c0631c2, c0631c3, c0631c4, c0631c5, c0631c6, c0631c7, new C0631c(c1022m4, "200"), new C0631c(c1022m4, "204"), new C0631c(c1022m4, "206"), new C0631c(c1022m4, "304"), new C0631c(c1022m4, "400"), new C0631c(c1022m4, "404"), new C0631c(c1022m4, "500"), new C0631c("accept-charset", ""), new C0631c("accept-encoding", "gzip, deflate"), new C0631c("accept-language", ""), new C0631c("accept-ranges", ""), new C0631c("accept", ""), new C0631c("access-control-allow-origin", ""), new C0631c("age", ""), new C0631c("allow", ""), new C0631c("authorization", ""), new C0631c("cache-control", ""), new C0631c("content-disposition", ""), new C0631c("content-encoding", ""), new C0631c("content-language", ""), new C0631c("content-length", ""), new C0631c("content-location", ""), new C0631c("content-range", ""), new C0631c("content-type", ""), new C0631c("cookie", ""), new C0631c("date", ""), new C0631c("etag", ""), new C0631c("expect", ""), new C0631c("expires", ""), new C0631c(RemoteMessageConst.FROM, ""), new C0631c(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new C0631c("if-match", ""), new C0631c("if-modified-since", ""), new C0631c("if-none-match", ""), new C0631c("if-range", ""), new C0631c("if-unmodified-since", ""), new C0631c("last-modified", ""), new C0631c("link", ""), new C0631c(Param.LOCATION, ""), new C0631c("max-forwards", ""), new C0631c("proxy-authenticate", ""), new C0631c("proxy-authorization", ""), new C0631c("range", ""), new C0631c("referer", ""), new C0631c("refresh", ""), new C0631c("retry-after", ""), new C0631c("server", ""), new C0631c("set-cookie", ""), new C0631c("strict-transport-security", ""), new C0631c("transfer-encoding", ""), new C0631c("user-agent", ""), new C0631c("vary", ""), new C0631c("via", ""), new C0631c("www-authenticate", "")};
        f10901a = c0631cArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i10 = 0; i10 < 61; i10++) {
            if (!linkedHashMap.containsKey(c0631cArr[i10].f10883a)) {
                linkedHashMap.put(c0631cArr[i10].f10883a, Integer.valueOf(i10));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.c(unmodifiableMap, "unmodifiableMap(result)");
        f10902b = unmodifiableMap;
    }

    public static void a(C1022m name) {
        Intrinsics.d(name, "name");
        int c2 = name.c();
        for (int i10 = 0; i10 < c2; i10++) {
            byte h6 = name.h(i10);
            if (65 <= h6 && h6 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.s()));
            }
        }
    }
}
