package Mi;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f10328a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10329b;

    public e(String content) {
        Intrinsics.d(content, "content");
        this.f10328a = content;
        int length = content.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * 31) + Character.toLowerCase(content.charAt(i11));
        }
        this.f10329b = i10;
    }

    public final boolean equals(Object obj) {
        String str;
        e eVar = obj instanceof e ? (e) obj : null;
        return (eVar == null || (str = eVar.f10328a) == null || !str.equalsIgnoreCase(this.f10328a)) ? false : true;
    }

    public final int hashCode() {
        return this.f10329b;
    }

    public final String toString() {
        return this.f10328a;
    }
}
