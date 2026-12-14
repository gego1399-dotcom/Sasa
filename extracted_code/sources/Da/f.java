package Da;

import io.sentry.protocol.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f3478a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3479b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3480c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3481d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3482e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3483f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3484g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3485h;

    public f(JSONObject jSONObject) {
        String string = jSONObject.getString("class_name");
        Intrinsics.c(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f3478a = string;
        this.f3479b = jSONObject.optInt("index", -1);
        this.f3480c = jSONObject.optInt(User.JsonKeys.ID);
        String optString = jSONObject.optString("text");
        Intrinsics.c(optString, "component.optString(PATH_TEXT_KEY)");
        this.f3481d = optString;
        String optString2 = jSONObject.optString("tag");
        Intrinsics.c(optString2, "component.optString(PATH_TAG_KEY)");
        this.f3482e = optString2;
        String optString3 = jSONObject.optString("description");
        Intrinsics.c(optString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f3483f = optString3;
        String optString4 = jSONObject.optString("hint");
        Intrinsics.c(optString4, "component.optString(PATH_HINT_KEY)");
        this.f3484g = optString4;
        this.f3485h = jSONObject.optInt("match_bitmask");
    }

    public final String a() {
        return this.f3478a;
    }

    public final String b() {
        return this.f3483f;
    }

    public final String c() {
        return this.f3484g;
    }

    public final int d() {
        return this.f3480c;
    }

    public final int e() {
        return this.f3479b;
    }

    public final int f() {
        return this.f3485h;
    }

    public final String g() {
        return this.f3482e;
    }

    public final String h() {
        return this.f3481d;
    }
}
