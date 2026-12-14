package Gf;

import javax.security.auth.x500.X500Principal;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f5728a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5729b;

    /* renamed from: c, reason: collision with root package name */
    public int f5730c;

    /* renamed from: d, reason: collision with root package name */
    public int f5731d;

    /* renamed from: e, reason: collision with root package name */
    public int f5732e;

    /* renamed from: f, reason: collision with root package name */
    public int f5733f;

    /* renamed from: g, reason: collision with root package name */
    public char[] f5734g;

    public b(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f5728a = name;
        this.f5729b = name.length();
    }

    public final int a(int i10) {
        int i11;
        int i12;
        int i13 = i10 + 1;
        int i14 = this.f5729b;
        String str = this.f5728a;
        if (i13 >= i14) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f5734g;
        char c2 = cArr[i10];
        if (c2 >= '0' && c2 <= '9') {
            i11 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i11 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i11 = c2 - '7';
        }
        char c4 = cArr[i13];
        if (c4 >= '0' && c4 <= '9') {
            i12 = c4 - '0';
        } else if (c4 >= 'a' && c4 <= 'f') {
            i12 = c4 - 'W';
        } else {
            if (c4 < 'A' || c4 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i12 = c4 - '7';
        }
        return (i11 << 4) + i12;
    }

    public final char b() {
        int i10;
        int i11;
        int i12 = this.f5730c + 1;
        this.f5730c = i12;
        int i13 = this.f5729b;
        if (i12 == i13) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f5728a);
        }
        char c2 = this.f5734g[i12];
        if (c2 != ' ' && c2 != '%' && c2 != '\\' && c2 != '_' && c2 != '\"' && c2 != '#') {
            switch (c2) {
                default:
                    switch (c2) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int a2 = a(i12);
                            this.f5730c++;
                            if (a2 < 128) {
                                return (char) a2;
                            }
                            if (a2 < 192 || a2 > 247) {
                                return '?';
                            }
                            if (a2 <= 223) {
                                i10 = a2 & 31;
                                i11 = 1;
                            } else if (a2 <= 239) {
                                i10 = a2 & 15;
                                i11 = 2;
                            } else {
                                i10 = a2 & 7;
                                i11 = 3;
                            }
                            for (int i14 = 0; i14 < i11; i14++) {
                                int i15 = this.f5730c;
                                int i16 = i15 + 1;
                                this.f5730c = i16;
                                if (i16 == i13 || this.f5734g[i16] != '\\') {
                                    return '?';
                                }
                                int i17 = i15 + 2;
                                this.f5730c = i17;
                                int a10 = a(i17);
                                this.f5730c++;
                                if ((a10 & 192) != 128) {
                                    return '?';
                                }
                                i10 = (i10 << 6) + (a10 & 63);
                            }
                            return (char) i10;
                    }
                case '*':
                case '+':
                case ',':
                    return c2;
            }
        }
        return c2;
    }

    public final String c() {
        int i10;
        int i11;
        int i12;
        char c2;
        char c4;
        char c10;
        int i13;
        char c11;
        char c12;
        while (true) {
            i10 = this.f5730c;
            i11 = this.f5729b;
            if (i10 >= i11 || this.f5734g[i10] != ' ') {
                break;
            }
            this.f5730c = i10 + 1;
        }
        if (i10 == i11) {
            return null;
        }
        this.f5731d = i10;
        this.f5730c = i10 + 1;
        while (true) {
            i12 = this.f5730c;
            if (i12 >= i11 || (c12 = this.f5734g[i12]) == '=' || c12 == ' ') {
                break;
            }
            this.f5730c = i12 + 1;
        }
        String str = this.f5728a;
        if (i12 >= i11) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f5732e = i12;
        if (this.f5734g[i12] == ' ') {
            while (true) {
                i13 = this.f5730c;
                if (i13 >= i11 || (c11 = this.f5734g[i13]) == '=' || c11 != ' ') {
                    break;
                }
                this.f5730c = i13 + 1;
            }
            if (this.f5734g[i13] != '=' || i13 == i11) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f5730c++;
        while (true) {
            int i14 = this.f5730c;
            if (i14 >= i11 || this.f5734g[i14] != ' ') {
                break;
            }
            this.f5730c = i14 + 1;
        }
        int i15 = this.f5732e;
        int i16 = this.f5731d;
        if (i15 - i16 > 4) {
            char[] cArr = this.f5734g;
            if (cArr[i16 + 3] == '.' && (((c2 = cArr[i16]) == 'O' || c2 == 'o') && (((c4 = cArr[i16 + 1]) == 'I' || c4 == 'i') && ((c10 = cArr[i16 + 2]) == 'D' || c10 == 'd')))) {
                this.f5731d = i16 + 4;
            }
        }
        char[] cArr2 = this.f5734g;
        int i17 = this.f5731d;
        return new String(cArr2, i17, i15 - i17);
    }
}
