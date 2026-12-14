package yl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public class E extends AbstractC5355a {

    /* renamed from: e, reason: collision with root package name */
    public final String f58584e;

    public E(String source) {
        Intrinsics.d(source, "source");
        this.f58584e = source;
    }

    @Override // yl.AbstractC5355a
    public boolean c() {
        int i10 = this.f58595a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.f58584e;
            if (i10 >= str.length()) {
                this.f58595a = i10;
                return false;
            }
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f58595a = i10;
                return AbstractC5355a.u(charAt);
            }
            i10++;
        }
    }

    @Override // yl.AbstractC5355a
    public final String e() {
        h('\"');
        int i10 = this.f58595a;
        String str = this.f58584e;
        int D12 = StringsKt.D1(str, '\"', i10, 4);
        if (D12 == -1) {
            l();
            int i11 = this.f58595a;
            AbstractC5355a.r(this, A.B.m("Expected quotation mark '\"', but had '", (i11 == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' instead"), i11, null, 4);
            throw null;
        }
        for (int i12 = i10; i12 < D12; i12++) {
            if (str.charAt(i12) == '\\') {
                return k(str, this.f58595a, i12);
            }
        }
        this.f58595a = D12 + 1;
        String substring = str.substring(i10, D12);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    @Override // yl.AbstractC5355a
    public byte f() {
        String str;
        int i10 = this.f58595a;
        while (true) {
            str = this.f58584e;
            if (i10 == -1 || i10 >= str.length()) {
                break;
            }
            int i11 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f58595a = i11;
                return s.b(charAt);
            }
            i10 = i11;
        }
        this.f58595a = str.length();
        return (byte) 10;
    }

    @Override // yl.AbstractC5355a
    public void h(char c2) {
        int i10 = this.f58595a;
        if (i10 == -1) {
            D(c2);
            throw null;
        }
        while (true) {
            String str = this.f58584e;
            if (i10 >= str.length()) {
                this.f58595a = -1;
                D(c2);
                throw null;
            }
            int i11 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f58595a = i11;
                if (charAt == c2) {
                    return;
                }
                D(c2);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // yl.AbstractC5355a
    public final CharSequence t() {
        return this.f58584e;
    }

    @Override // yl.AbstractC5355a
    public final String v(String keyToMatch, boolean z5) {
        Intrinsics.d(keyToMatch, "keyToMatch");
        int i10 = this.f58595a;
        try {
            if (f() == 6 && Intrinsics.areEqual(x(z5), keyToMatch)) {
                this.f58597c = null;
                if (f() == 5) {
                    return x(z5);
                }
            }
            return null;
        } finally {
            this.f58595a = i10;
            this.f58597c = null;
        }
    }

    @Override // yl.AbstractC5355a
    public final int y(int i10) {
        if (i10 < this.f58584e.length()) {
            return i10;
        }
        return -1;
    }

    @Override // yl.AbstractC5355a
    public int z() {
        char charAt;
        int i10 = this.f58595a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.f58584e;
            if (i10 >= str.length() || !((charAt = str.charAt(i10)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f58595a = i10;
        return i10;
    }
}
