package com.braze.models.theme;

import com.braze.support.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f24955a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f24956b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f24957c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f24958d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f24959e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f24960f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f24961g;

    public a(JSONObject messageThemeJson) {
        Intrinsics.d(messageThemeJson, "messageThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(messageThemeJson, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "close_btn_color");
        Integer colorIntegerOrNull4 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "icon_color");
        Integer colorIntegerOrNull5 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "icon_bg_color");
        Integer colorIntegerOrNull6 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "header_text_color");
        Integer colorIntegerOrNull7 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "frame_color");
        this.f24955a = colorIntegerOrNull;
        this.f24956b = colorIntegerOrNull2;
        this.f24957c = colorIntegerOrNull3;
        this.f24958d = colorIntegerOrNull4;
        this.f24959e = colorIntegerOrNull5;
        this.f24960f = colorIntegerOrNull6;
        this.f24961g = colorIntegerOrNull7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f24955a, aVar.f24955a) && Intrinsics.areEqual(this.f24956b, aVar.f24956b) && Intrinsics.areEqual(this.f24957c, aVar.f24957c) && Intrinsics.areEqual(this.f24958d, aVar.f24958d) && Intrinsics.areEqual(this.f24959e, aVar.f24959e) && Intrinsics.areEqual(this.f24960f, aVar.f24960f) && Intrinsics.areEqual(this.f24961g, aVar.f24961g);
    }

    public final int hashCode() {
        Integer num = this.f24955a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f24956b;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24957c;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f24958d;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f24959e;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f24960f;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.f24961g;
        return hashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        return "InAppMessageTheme(backgroundColor=" + this.f24955a + ", textColor=" + this.f24956b + ", closeButtonColor=" + this.f24957c + ", iconColor=" + this.f24958d + ", iconBackgroundColor=" + this.f24959e + ", headerTextColor=" + this.f24960f + ", frameColor=" + this.f24961g + ")";
    }
}
