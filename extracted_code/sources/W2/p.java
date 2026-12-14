package W2;

import com.google.android.gms.internal.identity.C2111q;
import hd.AbstractC3588u;
import hd.C3565A;
import hd.C3587t;
import hd.l0;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final hd.K f17408a;

    static {
        new p(new o(0));
    }

    public p(o oVar) {
        hd.K k10;
        C3587t c3587t = (C3587t) ((C2111q) oVar.f17407b).f29522b;
        if (c3587t == null) {
            k10 = C3565A.f46211f;
        } else {
            Collection entrySet = c3587t.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                k10 = C3565A.f46211f;
            } else {
                hd.r rVar = (hd.r) entrySet;
                Ll.g gVar = new Ll.g(rVar.f46326b.size(), 2);
                Iterator it = rVar.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    l0 g8 = ((hd.E) entry.getValue()).g();
                    gVar.g(key, g8);
                    i10 += g8.f46304d;
                }
                k10 = new hd.K(gVar.d(true), i10);
            }
        }
        this.f17408a = k10;
    }

    public static String a(String str) {
        return za.f.O(str, "Accept") ? "Accept" : za.f.O(str, "Allow") ? "Allow" : za.f.O(str, "Authorization") ? "Authorization" : za.f.O(str, "Bandwidth") ? "Bandwidth" : za.f.O(str, "Blocksize") ? "Blocksize" : za.f.O(str, "Cache-Control") ? "Cache-Control" : za.f.O(str, "Connection") ? "Connection" : za.f.O(str, "Content-Base") ? "Content-Base" : za.f.O(str, "Content-Encoding") ? "Content-Encoding" : za.f.O(str, "Content-Language") ? "Content-Language" : za.f.O(str, "Content-Length") ? "Content-Length" : za.f.O(str, "Content-Location") ? "Content-Location" : za.f.O(str, "Content-Type") ? "Content-Type" : za.f.O(str, "CSeq") ? "CSeq" : za.f.O(str, "Date") ? "Date" : za.f.O(str, "Expires") ? "Expires" : za.f.O(str, "Location") ? "Location" : za.f.O(str, "Proxy-Authenticate") ? "Proxy-Authenticate" : za.f.O(str, "Proxy-Require") ? "Proxy-Require" : za.f.O(str, "Public") ? "Public" : za.f.O(str, "Range") ? "Range" : za.f.O(str, "RTP-Info") ? "RTP-Info" : za.f.O(str, "RTCP-Interval") ? "RTCP-Interval" : za.f.O(str, "Scale") ? "Scale" : za.f.O(str, "Session") ? "Session" : za.f.O(str, "Speed") ? "Speed" : za.f.O(str, "Supported") ? "Supported" : za.f.O(str, "Timestamp") ? "Timestamp" : za.f.O(str, "Transport") ? "Transport" : za.f.O(str, "User-Agent") ? "User-Agent" : za.f.O(str, "Via") ? "Via" : za.f.O(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public final String b(String str) {
        hd.J g8 = this.f17408a.g(a(str));
        if (g8.isEmpty()) {
            return null;
        }
        return (String) AbstractC3588u.i(g8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return this.f17408a.equals(((p) obj).f17408a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17408a.hashCode();
    }
}
