package W2;

import C2.P;
import android.net.Uri;
import hd.AbstractC3588u;
import hd.N;
import hd.l0;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final N f17285a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f17286b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17287c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17288d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17289e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17290f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f17291g;

    /* renamed from: h, reason: collision with root package name */
    public final String f17292h;

    /* renamed from: i, reason: collision with root package name */
    public final String f17293i;

    /* renamed from: j, reason: collision with root package name */
    public final String f17294j;

    /* renamed from: k, reason: collision with root package name */
    public final String f17295k;

    /* renamed from: l, reason: collision with root package name */
    public final String f17296l;

    public G(F f6) {
        this.f17285a = N.b(f6.f17273a);
        this.f17286b = f6.f17274b.g();
        String str = f6.f17276d;
        String str2 = P.f2293a;
        this.f17287c = str;
        this.f17288d = f6.f17277e;
        this.f17289e = f6.f17278f;
        this.f17291g = f6.f17279g;
        this.f17292h = f6.f17280h;
        this.f17290f = f6.f17275c;
        this.f17293i = f6.f17281i;
        this.f17294j = f6.f17283k;
        this.f17295k = f6.f17284l;
        this.f17296l = f6.f17282j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || G.class != obj.getClass()) {
            return false;
        }
        G g8 = (G) obj;
        if (this.f17290f != g8.f17290f) {
            return false;
        }
        N n = g8.f17285a;
        N n3 = this.f17285a;
        n3.getClass();
        return AbstractC3588u.f(n, n3) && this.f17286b.equals(g8.f17286b) && Objects.equals(this.f17288d, g8.f17288d) && Objects.equals(this.f17287c, g8.f17287c) && Objects.equals(this.f17289e, g8.f17289e) && Objects.equals(this.f17296l, g8.f17296l) && Objects.equals(this.f17291g, g8.f17291g) && Objects.equals(this.f17294j, g8.f17294j) && Objects.equals(this.f17295k, g8.f17295k) && Objects.equals(this.f17292h, g8.f17292h) && Objects.equals(this.f17293i, g8.f17293i);
    }

    public final int hashCode() {
        int hashCode = (this.f17286b.hashCode() + ((this.f17285a.hashCode() + 217) * 31)) * 31;
        String str = this.f17288d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f17287c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17289e;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f17290f) * 31;
        String str4 = this.f17296l;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.f17291g;
        int hashCode6 = (hashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f17294j;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f17295k;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f17292h;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f17293i;
        return hashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}
