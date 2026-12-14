package Gl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final t f5829a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5830b;

    /* renamed from: c, reason: collision with root package name */
    public final r f5831c;

    /* renamed from: d, reason: collision with root package name */
    public final G f5832d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f5833e;

    /* renamed from: f, reason: collision with root package name */
    public C0406c f5834f;

    public D(t url, String method, r rVar, G g8, Map map) {
        Intrinsics.d(url, "url");
        Intrinsics.d(method, "method");
        this.f5829a = url;
        this.f5830b = method;
        this.f5831c = rVar;
        this.f5832d = g8;
        this.f5833e = map;
    }

    public final C0406c a() {
        C0406c c0406c = this.f5834f;
        if (c0406c != null) {
            return c0406c;
        }
        C0406c c0406c2 = C0406c.n;
        C0406c N4 = A2.k.N(this.f5831c);
        this.f5834f = N4;
        return N4;
    }

    public final C b() {
        C c2 = new C(false);
        c2.f5828f = new LinkedHashMap();
        c2.f5824b = this.f5829a;
        c2.f5825c = this.f5830b;
        c2.f5827e = this.f5832d;
        Map map = this.f5833e;
        c2.f5828f = map.isEmpty() ? new LinkedHashMap() : kotlin.collections.y.A(map);
        c2.f5826d = this.f5831c.r();
        return c2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f5830b);
        sb2.append(", url=");
        sb2.append(this.f5829a);
        r rVar = this.f5831c;
        if (rVar.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Object obj : rVar) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.f50799a;
                String str2 = (String) pair.f50800b;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i10 = i11;
            }
            sb2.append(']');
        }
        Map map = this.f5833e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
