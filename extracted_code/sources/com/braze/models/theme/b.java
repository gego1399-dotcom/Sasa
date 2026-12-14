package com.braze.models.theme;

import com.braze.support.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f24962a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f24963b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f24964c;

    public b(JSONObject buttonThemeJson) {
        Intrinsics.d(buttonThemeJson, "buttonThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "border_color");
        this.f24962a = colorIntegerOrNull;
        this.f24963b = colorIntegerOrNull2;
        this.f24964c = colorIntegerOrNull3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f24962a, bVar.f24962a) && Intrinsics.areEqual(this.f24963b, bVar.f24963b) && Intrinsics.areEqual(this.f24964c, bVar.f24964c);
    }

    public final int hashCode() {
        Integer num = this.f24962a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f24963b;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24964c;
        return hashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "MessageButtonTheme(backgroundColor=" + this.f24962a + ", textColor=" + this.f24963b + ", borderColor=" + this.f24964c + ")";
    }
}
