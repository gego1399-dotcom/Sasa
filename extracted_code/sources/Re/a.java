package Re;

import P2.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: t, reason: collision with root package name */
    public static final g f14316t;
    public static final Pattern u;

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f14317v;

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f14318w;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f14319a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public String f14320b = "";

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f14321c = new StringBuilder();

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f14322d = new StringBuilder();

    /* renamed from: e, reason: collision with root package name */
    public boolean f14323e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14324f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14325g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14326h = false;

    /* renamed from: i, reason: collision with root package name */
    public final e f14327i;

    /* renamed from: j, reason: collision with root package name */
    public final String f14328j;

    /* renamed from: k, reason: collision with root package name */
    public final h f14329k;

    /* renamed from: l, reason: collision with root package name */
    public h f14330l;
    public int m;
    public final StringBuilder n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f14331o;

    /* renamed from: p, reason: collision with root package name */
    public String f14332p;

    /* renamed from: q, reason: collision with root package name */
    public final StringBuilder f14333q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f14334r;

    /* renamed from: s, reason: collision with root package name */
    public final u f14335s;

    static {
        g gVar = new g();
        gVar.f14376I = "<ignored>";
        gVar.f14378K = "NA";
        f14316t = gVar;
        u = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*\\$1[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*(\\$\\d[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*)*");
        f14317v = Pattern.compile("[- ]");
        f14318w = Pattern.compile("\u2008");
    }

    public a(String str) {
        e g8 = e.g();
        this.f14327i = g8;
        this.m = 0;
        this.n = new StringBuilder();
        this.f14331o = false;
        this.f14332p = "";
        this.f14333q = new StringBuilder();
        this.f14334r = new ArrayList();
        this.f14335s = new u(64);
        this.f14328j = str;
        h i10 = g8.i(g8.n(g8.f(str)));
        i10 = i10 == null ? f14316t : i10;
        this.f14330l = i10;
        this.f14329k = i10;
    }

    public final String a(String str) {
        StringBuilder sb2 = this.n;
        int length = sb2.length();
        if (!this.f14331o || length <= 0 || sb2.charAt(length - 1) == ' ') {
            return ((Object) sb2) + str;
        }
        return new String(sb2) + ' ' + str;
    }

    public final String b() {
        StringBuilder sb2 = this.f14333q;
        if (sb2.length() < 3) {
            return a(sb2.toString());
        }
        String sb3 = sb2.toString();
        for (f fVar : (this.f14325g && this.f14332p.length() == 0 && this.f14330l.f14394Y.size() > 0) ? this.f14330l.f14394Y : this.f14330l.f14393X) {
            if (this.f14332p.length() > 0) {
                String str = fVar.f14364e;
                if ((str.length() == 0 || e.f14351x.matcher(str).matches()) && !fVar.f14365f && !fVar.f14366g) {
                }
            }
            if (this.f14332p.length() == 0 && !this.f14325g) {
                String str2 = fVar.f14364e;
                if (str2.length() != 0 && !e.f14351x.matcher(str2).matches() && !fVar.f14365f) {
                }
            }
            if (u.matcher(fVar.f14361b).matches()) {
                this.f14334r.add(fVar);
            }
        }
        k(sb3);
        String e10 = e();
        return e10.length() > 0 ? e10 : j() ? g() : this.f14321c.toString();
    }

    public final boolean c() {
        StringBuilder sb2;
        e eVar;
        int c2;
        StringBuilder sb3 = this.f14333q;
        if (sb3.length() == 0 || (c2 = (eVar = this.f14327i).c(sb3, (sb2 = new StringBuilder()))) == 0) {
            return false;
        }
        sb3.setLength(0);
        sb3.append((CharSequence) sb2);
        String n = eVar.n(c2);
        if ("001".equals(n)) {
            this.f14330l = eVar.h(c2);
        } else if (!n.equals(this.f14328j)) {
            h i10 = eVar.i(eVar.n(eVar.f(n)));
            if (i10 == null) {
                i10 = f14316t;
            }
            this.f14330l = i10;
        }
        String num = Integer.toString(c2);
        StringBuilder sb4 = this.n;
        sb4.append(num);
        sb4.append(' ');
        this.f14332p = "";
        return true;
    }

    public final boolean d() {
        Pattern T7 = this.f14335s.T("\\+|" + this.f14330l.f14378K);
        StringBuilder sb2 = this.f14322d;
        Matcher matcher = T7.matcher(sb2);
        if (!matcher.lookingAt()) {
            return false;
        }
        this.f14325g = true;
        int end = matcher.end();
        StringBuilder sb3 = this.f14333q;
        sb3.setLength(0);
        sb3.append(sb2.substring(end));
        StringBuilder sb4 = this.n;
        sb4.setLength(0);
        sb4.append(sb2.substring(0, end));
        if (sb2.charAt(0) != '+') {
            sb4.append(' ');
        }
        return true;
    }

    public final String e() {
        Iterator it = this.f14334r.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Matcher matcher = this.f14335s.T(fVar.f14360a).matcher(this.f14333q);
            if (matcher.matches()) {
                this.f14331o = f14317v.matcher(fVar.f14364e).find();
                String a2 = a(matcher.replaceAll(fVar.f14361b));
                if (e.x(a2, e.f14339i).contentEquals(this.f14322d)) {
                    return a2;
                }
            }
        }
        return "";
    }

    public final void f() {
        this.f14321c.setLength(0);
        this.f14322d.setLength(0);
        this.f14319a.setLength(0);
        this.m = 0;
        this.f14320b = "";
        this.n.setLength(0);
        this.f14332p = "";
        this.f14333q.setLength(0);
        this.f14323e = true;
        this.f14324f = false;
        this.f14325g = false;
        this.f14326h = false;
        this.f14334r.clear();
        this.f14331o = false;
        if (this.f14330l.equals(this.f14329k)) {
            return;
        }
        e eVar = this.f14327i;
        h i10 = eVar.i(eVar.n(eVar.f(this.f14328j)));
        if (i10 == null) {
            i10 = f14316t;
        }
        this.f14330l = i10;
    }

    public final String g() {
        StringBuilder sb2 = this.f14333q;
        int length = sb2.length();
        if (length <= 0) {
            return this.n.toString();
        }
        String str = "";
        for (int i10 = 0; i10 < length; i10++) {
            str = i(sb2.charAt(i10));
        }
        return this.f14323e ? a(str) : this.f14321c.toString();
    }

    public final String h(char c2) {
        StringBuilder sb2 = this.f14321c;
        sb2.append(c2);
        boolean isDigit = Character.isDigit(c2);
        StringBuilder sb3 = this.f14322d;
        StringBuilder sb4 = this.f14333q;
        if (!isDigit && (sb2.length() != 1 || !e.f14342l.matcher(Character.toString(c2)).matches())) {
            this.f14323e = false;
            this.f14324f = true;
        } else if (c2 == '+') {
            sb3.append(c2);
        } else {
            c2 = Character.forDigit(Character.digit(c2, 10), 10);
            sb3.append(c2);
            sb4.append(c2);
        }
        boolean z5 = this.f14323e;
        ArrayList arrayList = this.f14334r;
        StringBuilder sb5 = this.n;
        if (z5) {
            int length = sb3.length();
            if (length == 0 || length == 1 || length == 2) {
                return sb2.toString();
            }
            if (length == 3) {
                if (!d()) {
                    this.f14332p = l();
                    return b();
                }
                this.f14326h = true;
            }
            if (this.f14326h) {
                if (c()) {
                    this.f14326h = false;
                }
                return ((Object) sb5) + sb4.toString();
            }
            if (arrayList.size() <= 0) {
                return b();
            }
            String i10 = i(c2);
            String e10 = e();
            if (e10.length() > 0) {
                return e10;
            }
            k(sb4.toString());
            return j() ? g() : this.f14323e ? a(i10) : sb2.toString();
        }
        if (this.f14324f) {
            return sb2.toString();
        }
        boolean d7 = d();
        StringBuilder sb6 = this.f14319a;
        if (!d7) {
            if (this.f14332p.length() > 0) {
                sb4.insert(0, this.f14332p);
                sb5.setLength(sb5.lastIndexOf(this.f14332p));
            }
            if (!this.f14332p.equals(l())) {
                sb5.append(' ');
                this.f14323e = true;
                this.f14326h = false;
                arrayList.clear();
                this.m = 0;
                sb6.setLength(0);
                this.f14320b = "";
                return b();
            }
        } else if (c()) {
            this.f14323e = true;
            this.f14326h = false;
            arrayList.clear();
            this.m = 0;
            sb6.setLength(0);
            this.f14320b = "";
            return b();
        }
        return sb2.toString();
    }

    public final String i(char c2) {
        Pattern pattern = f14318w;
        StringBuilder sb2 = this.f14319a;
        Matcher matcher = pattern.matcher(sb2);
        if (!matcher.find(this.m)) {
            if (this.f14334r.size() == 1) {
                this.f14323e = false;
            }
            this.f14320b = "";
            return this.f14321c.toString();
        }
        String replaceFirst = matcher.replaceFirst(Character.toString(c2));
        sb2.replace(0, replaceFirst.length(), replaceFirst);
        int start = matcher.start();
        this.m = start;
        return sb2.substring(0, start + 1);
    }

    public final boolean j() {
        Iterator it = this.f14334r.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            String str = fVar.f14360a;
            if (this.f14320b.equals(str)) {
                return false;
            }
            String str2 = fVar.f14360a;
            StringBuilder sb2 = this.f14319a;
            sb2.setLength(0);
            String str3 = fVar.f14361b;
            Matcher matcher = this.f14335s.T(str2).matcher("999999999999999");
            matcher.find();
            String group = matcher.group();
            String replaceAll = group.length() < this.f14333q.length() ? "" : group.replaceAll(str2, str3).replaceAll("9", "\u2008");
            if (replaceAll.length() > 0) {
                sb2.append(replaceAll);
                this.f14320b = str;
                this.f14331o = f14317v.matcher(fVar.f14364e).find();
                this.m = 0;
                return true;
            }
            it.remove();
        }
        this.f14323e = false;
        return false;
    }

    public final void k(String str) {
        int length = str.length() - 3;
        Iterator it = this.f14334r.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            ArrayList arrayList = fVar.f14362c;
            ArrayList arrayList2 = fVar.f14362c;
            if (arrayList.size() != 0) {
                if (!this.f14335s.T((String) arrayList2.get(Math.min(length, arrayList2.size() - 1))).matcher(str).lookingAt()) {
                    it.remove();
                }
            }
        }
    }

    public final String l() {
        int i10 = this.f14330l.f14377J;
        StringBuilder sb2 = this.n;
        StringBuilder sb3 = this.f14333q;
        int i11 = 1;
        if (i10 != 1 || sb3.charAt(0) != '1' || sb3.charAt(1) == '0' || sb3.charAt(1) == '1') {
            h hVar = this.f14330l;
            if (hVar.f14388R) {
                Matcher matcher = this.f14335s.T(hVar.f14389S).matcher(sb3);
                if (matcher.lookingAt() && matcher.end() > 0) {
                    this.f14325g = true;
                    i11 = matcher.end();
                    sb2.append(sb3.substring(0, i11));
                }
            }
            i11 = 0;
        } else {
            sb2.append('1');
            sb2.append(' ');
            this.f14325g = true;
        }
        String substring = sb3.substring(0, i11);
        sb3.delete(0, i11);
        return substring;
    }
}
