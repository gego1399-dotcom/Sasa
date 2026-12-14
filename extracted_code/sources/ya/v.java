package ya;

import Rd.A0;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: j, reason: collision with root package name */
    public static final String f58450j;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f58451k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile String f58452l;

    /* renamed from: a, reason: collision with root package name */
    public final AccessToken f58453a;

    /* renamed from: b, reason: collision with root package name */
    public final String f58454b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f58455c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f58456d;

    /* renamed from: e, reason: collision with root package name */
    public String f58457e;

    /* renamed from: f, reason: collision with root package name */
    public final String f58458f;

    /* renamed from: g, reason: collision with root package name */
    public s f58459g;

    /* renamed from: h, reason: collision with root package name */
    public z f58460h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f58461i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.c(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        if (nextInt > 0) {
            int i10 = 0;
            do {
                i10++;
                sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i10 < nextInt);
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "buffer.toString()");
        f58450j = sb3;
        f58451k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public v(AccessToken accessToken, String str, Bundle bundle, z zVar, s sVar) {
        this.f58453a = accessToken;
        this.f58454b = str;
        this.f58458f = null;
        j(sVar);
        this.f58460h = zVar == null ? z.f58474a : zVar;
        if (bundle != null) {
            this.f58456d = new Bundle(bundle);
        } else {
            this.f58456d = new Bundle();
        }
        this.f58458f = o.d();
    }

    public static String f() {
        String b7 = o.b();
        A0.R();
        String str = o.f58435e;
        if (str == null) {
            throw new i("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        if (b7.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return b7 + '|' + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r6 = this;
            java.lang.String r0 = "access_token"
            android.os.Bundle r1 = r6.f58456d
            java.lang.String r2 = r6.e()
            r3 = 0
            if (r2 != 0) goto Ld
            r4 = r3
            goto L13
        Ld:
            java.lang.String r4 = "|"
            boolean r4 = kotlin.text.StringsKt.w1(r2, r4, r3)
        L13:
            if (r2 == 0) goto L26
            java.lang.String r5 = "IG"
            boolean r2 = kotlin.text.p.m1(r2, r5, r3)
            if (r2 == 0) goto L26
            if (r4 != 0) goto L26
            boolean r2 = r6.i()
            if (r2 == 0) goto L26
            goto L3d
        L26:
            java.lang.String r2 = ya.o.e()
            java.lang.String r3 = "instagram.com"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r3 = 1
            if (r2 != 0) goto L34
            goto L39
        L34:
            boolean r2 = r6.i()
            r3 = r3 ^ r2
        L39:
            if (r3 != 0) goto L45
            if (r4 != 0) goto L45
        L3d:
            java.lang.String r2 = f()
            r1.putString(r0, r2)
            goto L4e
        L45:
            java.lang.String r2 = r6.e()
            if (r2 == 0) goto L4e
            r1.putString(r0, r2)
        L4e:
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto L73
            java.util.HashSet r0 = ya.o.f58431a
            Rd.A0.R()
            java.lang.String r0 = ya.o.f58435e
            if (r0 == 0) goto L6b
            boolean r0 = P4.y.l0(r0)
            if (r0 == 0) goto L73
            java.lang.String r0 = "v"
            java.lang.String r2 = "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change."
            android.util.Log.w(r0, r2)
            goto L73
        L6b:
            ya.i r0 = new ya.i
            java.lang.String r1 = "A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information."
            r0.<init>(r1)
            throw r0
        L73:
            java.lang.String r0 = "sdk"
            java.lang.String r2 = "android"
            r1.putString(r0, r2)
            java.lang.String r0 = "format"
            java.lang.String r2 = "json"
            r1.putString(r0, r2)
            java.util.HashSet r0 = ya.o.f58431a
            java.util.HashSet r0 = ya.o.f58431a
            monitor-enter(r0)
            monitor-exit(r0)
            monitor-enter(r0)
            monitor-exit(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ya.v.a():void");
    }

    public final String b(String str, boolean z5) {
        if (!z5 && this.f58460h == z.f58475b) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f58456d.keySet()) {
            Object obj = this.f58456d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (C4415t.j(obj)) {
                buildUpon.appendQueryParameter(str2, C4415t.d(obj).toString());
            } else if (this.f58460h != z.f58474a) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String builder = buildUpon.toString();
        Intrinsics.c(builder, "uriBuilder.toString()");
        return builder;
    }

    public final y c() {
        List requests = ArraysKt.k0(new v[]{this});
        Intrinsics.d(requests, "requests");
        ArrayList f6 = C4415t.f(new x(requests));
        if (f6.size() == 1) {
            return (y) f6.get(0);
        }
        throw new i("invalid state: expected a single response");
    }

    public final w d() {
        List requests = ArraysKt.k0(new v[]{this});
        Intrinsics.d(requests, "requests");
        x xVar = new x(requests);
        A0.I(xVar);
        w wVar = new w(xVar);
        wVar.executeOnExecutor(o.c(), new Void[0]);
        return wVar;
    }

    public final String e() {
        AccessToken accessToken = this.f58453a;
        if (accessToken != null) {
            if (!this.f58456d.containsKey("access_token")) {
                String str = accessToken.f26716e;
                Na.D.f10601c.p(str);
                return str;
            }
        } else if (!this.f58456d.containsKey("access_token")) {
            return f();
        }
        return this.f58456d.getString("access_token");
    }

    public final String g() {
        String format;
        String str;
        if (this.f58460h == z.f58475b && (str = this.f58454b) != null && kotlin.text.p.d1(str, "/videos", false)) {
            format = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{o.e()}, 1));
        } else {
            String subdomain = o.e();
            Intrinsics.d(subdomain, "subdomain");
            format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        }
        String h6 = h(format);
        a();
        return b(h6, false);
    }

    public final String h(String str) {
        if (!(!Intrinsics.areEqual(o.e(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{o.f58444p}, 1));
        }
        Pattern pattern = f58451k;
        String str2 = this.f58454b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f58458f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.f58454b;
        if (str == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("^/?");
        sb2.append(o.b());
        sb2.append("/?.*");
        return this.f58461i || Pattern.matches(sb2.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(s sVar) {
        HashSet hashSet = o.f58431a;
        HashSet hashSet2 = o.f58431a;
        synchronized (hashSet2) {
        }
        synchronized (hashSet2) {
        }
        this.f58459g = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f58453a;
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append(", graphPath: ");
        sb2.append(this.f58454b);
        sb2.append(", graphObject: ");
        sb2.append(this.f58455c);
        sb2.append(", httpMethod: ");
        sb2.append(this.f58460h);
        sb2.append(", parameters: ");
        sb2.append(this.f58456d);
        sb2.append("}");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return sb3;
    }
}
