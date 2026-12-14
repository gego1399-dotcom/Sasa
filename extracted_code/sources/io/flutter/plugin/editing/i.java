package io.flutter.plugin.editing;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f47381a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f47382b;

    /* renamed from: c, reason: collision with root package name */
    public final int f47383c;

    /* renamed from: d, reason: collision with root package name */
    public final int f47384d;

    /* renamed from: e, reason: collision with root package name */
    public final int f47385e;

    /* renamed from: f, reason: collision with root package name */
    public final int f47386f;

    /* renamed from: g, reason: collision with root package name */
    public final int f47387g;

    /* renamed from: h, reason: collision with root package name */
    public final int f47388h;

    public i(String str, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, int i15) {
        this.f47385e = i12;
        this.f47386f = i13;
        this.f47387g = i14;
        this.f47388h = i15;
        String charSequence2 = charSequence.toString();
        this.f47381a = str;
        this.f47382b = charSequence2;
        this.f47383c = i10;
        this.f47384d = i11;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oldText", this.f47381a.toString());
            jSONObject.put("deltaText", this.f47382b.toString());
            jSONObject.put("deltaStart", this.f47383c);
            jSONObject.put("deltaEnd", this.f47384d);
            jSONObject.put("selectionBase", this.f47385e);
            jSONObject.put("selectionExtent", this.f47386f);
            jSONObject.put("composingBase", this.f47387g);
            jSONObject.put("composingExtent", this.f47388h);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("TextEditingDelta", "unable to create JSONObject: " + e10);
            return jSONObject;
        }
    }

    public i(String str, int i10, int i11, int i12, int i13) {
        this.f47385e = i10;
        this.f47386f = i11;
        this.f47387g = i12;
        this.f47388h = i13;
        this.f47381a = str;
        this.f47382b = "";
        this.f47383c = -1;
        this.f47384d = -1;
    }
}
