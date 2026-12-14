package yl;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: yl.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C5354A extends AbstractC5355a {

    /* renamed from: e, reason: collision with root package name */
    public final k f58563e;

    /* renamed from: f, reason: collision with root package name */
    public int f58564f = 128;

    /* renamed from: g, reason: collision with root package name */
    public final C5357c f58565g;

    public C5354A(k kVar, char[] cArr) {
        this.f58563e = kVar;
        this.f58565g = new C5357c(cArr);
        E(0);
    }

    @Override // yl.AbstractC5355a
    public final String A(int i10, int i11) {
        C5357c c5357c = this.f58565g;
        return kotlin.text.p.a1(c5357c.f58604a, i10, Math.min(i11, c5357c.f58605b));
    }

    public final void E(int i10) {
        C5357c c5357c = this.f58565g;
        char[] cArr = c5357c.f58604a;
        if (i10 != 0) {
            int i11 = this.f58595a;
            ArraysKt.w(cArr, cArr, 0, i11, i11 + i10);
        }
        int i12 = c5357c.f58605b;
        while (true) {
            if (i10 == i12) {
                break;
            }
            k kVar = this.f58563e;
            kVar.getClass();
            int a2 = ((h) kVar.f58618a).a(cArr, i10, i12 - i10);
            if (a2 == -1) {
                c5357c.f58605b = Math.min(c5357c.f58604a.length, i10);
                this.f58564f = -1;
                break;
            }
            i10 += a2;
        }
        this.f58595a = 0;
    }

    @Override // yl.AbstractC5355a
    public final void b(int i10, int i11) {
        this.f58598d.append(this.f58565g.f58604a, i10, i11 - i10);
    }

    @Override // yl.AbstractC5355a
    public boolean c() {
        o();
        int i10 = this.f58595a;
        while (true) {
            int y6 = y(i10);
            if (y6 == -1) {
                this.f58595a = y6;
                return false;
            }
            char c2 = this.f58565g.f58604a[y6];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.f58595a = y6;
                return AbstractC5355a.u(c2);
            }
            i10 = y6 + 1;
        }
    }

    @Override // yl.AbstractC5355a
    public final String e() {
        h('\"');
        int i10 = this.f58595a;
        C5357c c5357c = this.f58565g;
        int i11 = c5357c.f58605b;
        char[] cArr = c5357c.f58604a;
        int i12 = i10;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            }
            if (cArr[i12] == '\"') {
                break;
            }
            i12++;
        }
        if (i12 == -1) {
            int y6 = y(i10);
            if (y6 != -1) {
                return k(c5357c, this.f58595a, y6);
            }
            int i13 = this.f58595a;
            int i14 = i13 - 1;
            AbstractC5355a.r(this, A.B.m("Expected quotation mark '\"', but had '", (i13 == c5357c.f58605b || i14 < 0) ? "EOF" : String.valueOf(c5357c.f58604a[i14]), "' instead"), i14, null, 4);
            throw null;
        }
        for (int i15 = i10; i15 < i12; i15++) {
            if (cArr[i15] == '\\') {
                return k(c5357c, this.f58595a, i15);
            }
        }
        this.f58595a = i12 + 1;
        return kotlin.text.p.a1(cArr, i10, Math.min(i12, c5357c.f58605b));
    }

    @Override // yl.AbstractC5355a
    public byte f() {
        o();
        int i10 = this.f58595a;
        while (true) {
            int y6 = y(i10);
            if (y6 == -1) {
                this.f58595a = y6;
                return (byte) 10;
            }
            int i11 = y6 + 1;
            byte b7 = s.b(this.f58565g.f58604a[y6]);
            if (b7 != 3) {
                this.f58595a = i11;
                return b7;
            }
            i10 = i11;
        }
    }

    @Override // yl.AbstractC5355a
    public void h(char c2) {
        o();
        int i10 = this.f58595a;
        while (true) {
            int y6 = y(i10);
            if (y6 == -1) {
                this.f58595a = y6;
                D(c2);
                throw null;
            }
            int i11 = y6 + 1;
            char c4 = this.f58565g.f58604a[y6];
            if (c4 != ' ' && c4 != '\n' && c4 != '\r' && c4 != '\t') {
                this.f58595a = i11;
                if (c4 == c2) {
                    return;
                }
                D(c2);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // yl.AbstractC5355a
    public final void o() {
        int i10 = this.f58565g.f58605b - this.f58595a;
        if (i10 > this.f58564f) {
            return;
        }
        E(i10);
    }

    @Override // yl.AbstractC5355a
    public final CharSequence t() {
        return this.f58565g;
    }

    @Override // yl.AbstractC5355a
    public final String v(String keyToMatch, boolean z5) {
        Intrinsics.d(keyToMatch, "keyToMatch");
        return null;
    }

    @Override // yl.AbstractC5355a
    public final int y(int i10) {
        C5357c c5357c = this.f58565g;
        if (i10 < c5357c.f58605b) {
            return i10;
        }
        this.f58595a = i10;
        o();
        return (this.f58595a != 0 || c5357c.length() == 0) ? -1 : 0;
    }

    @Override // yl.AbstractC5355a
    public int z() {
        int y6;
        char c2;
        int i10 = this.f58595a;
        while (true) {
            y6 = y(i10);
            if (y6 == -1 || !((c2 = this.f58565g.f58604a[y6]) == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t')) {
                break;
            }
            i10 = y6 + 1;
        }
        this.f58595a = y6;
        return y6;
    }
}
