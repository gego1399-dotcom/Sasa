package H0;

import Y.i;
import android.content.res.TypedArray;
import j0.f;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f6038a;

    /* renamed from: b, reason: collision with root package name */
    public int f6039b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final i f6040c = new i(9);

    public a(XmlPullParser xmlPullParser) {
        this.f6038a = xmlPullParser;
    }

    public final float a(TypedArray typedArray, String str, int i10, float f6) {
        if (H1.b.g(this.f6038a, str)) {
            f6 = typedArray.getFloat(i10, f6);
        }
        b(typedArray.getChangingConfigurations());
        return f6;
    }

    public final void b(int i10) {
        this.f6039b = i10 | this.f6039b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f6038a, aVar.f6038a) && this.f6039b == aVar.f6039b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6039b) + (this.f6038a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb2.append(this.f6038a);
        sb2.append(", config=");
        return f.j(sb2, this.f6039b, ')');
    }
}
