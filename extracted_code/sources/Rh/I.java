package Rh;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public final String f14485a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14486b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14487c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14488d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14489e;

    public I(String str, int i10, int i11, int i12, int i13) {
        if (!(i10 == -1 && i11 == -1) && (i10 < 0 || i11 < 0)) {
            throw new IndexOutOfBoundsException(j0.f.e(i10, i11, "invalid selection: (", ", ", ")"));
        }
        if (!(i12 == -1 && i13 == -1) && (i12 < 0 || i12 > i13)) {
            throw new IndexOutOfBoundsException(j0.f.e(i12, i13, "invalid composing range: (", ", ", ")"));
        }
        if (i13 > str.length()) {
            throw new IndexOutOfBoundsException(j0.f.f(i12, "invalid composing start: "));
        }
        if (i10 > str.length()) {
            throw new IndexOutOfBoundsException(j0.f.f(i10, "invalid selection start: "));
        }
        if (i11 > str.length()) {
            throw new IndexOutOfBoundsException(j0.f.f(i11, "invalid selection end: "));
        }
        this.f14485a = str;
        this.f14486b = i10;
        this.f14487c = i11;
        this.f14488d = i12;
        this.f14489e = i13;
    }

    public static I a(JSONObject jSONObject) {
        return new I(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }

    public final boolean b() {
        int i10 = this.f14488d;
        return i10 >= 0 && this.f14489e > i10;
    }

    public final boolean c() {
        return this.f14486b >= 0;
    }
}
