package nf;

import kotlin.jvm.internal.j;

/* loaded from: classes3.dex */
public final class h extends C4430a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f53038b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i10) {
        super(1);
        this.f53038b = i10;
    }

    @Override // nf.C4430a
    public final int h(char c2, StringBuilder sb2) {
        switch (this.f53038b) {
            case 0:
                if (c2 == ' ') {
                    sb2.append((char) 3);
                    return 1;
                }
                if (c2 >= '0' && c2 <= '9') {
                    sb2.append((char) (c2 - ','));
                    return 1;
                }
                if (c2 >= 'a' && c2 <= 'z') {
                    sb2.append((char) (c2 - 'S'));
                    return 1;
                }
                if (c2 < ' ') {
                    sb2.append((char) 0);
                    sb2.append(c2);
                } else if (c2 >= '!' && c2 <= '/') {
                    sb2.append((char) 1);
                    sb2.append((char) (c2 - '!'));
                } else if (c2 >= ':' && c2 <= '@') {
                    sb2.append((char) 1);
                    sb2.append((char) (c2 - '+'));
                } else if (c2 >= '[' && c2 <= '_') {
                    sb2.append((char) 1);
                    sb2.append((char) (c2 - 'E'));
                } else if (c2 == '`') {
                    sb2.append((char) 2);
                    sb2.append((char) (c2 - '`'));
                } else if (c2 >= 'A' && c2 <= 'Z') {
                    sb2.append((char) 2);
                    sb2.append((char) (c2 - '@'));
                } else {
                    if (c2 < '{' || c2 > 127) {
                        sb2.append("\u0001\u001e");
                        return h((char) (c2 - 128), sb2) + 2;
                    }
                    sb2.append((char) 2);
                    sb2.append((char) (c2 - '`'));
                }
                return 2;
            default:
                if (c2 == '\r') {
                    sb2.append((char) 0);
                } else if (c2 == ' ') {
                    sb2.append((char) 3);
                } else if (c2 == '*') {
                    sb2.append((char) 1);
                } else if (c2 == '>') {
                    sb2.append((char) 2);
                } else if (c2 >= '0' && c2 <= '9') {
                    sb2.append((char) (c2 - ','));
                } else {
                    if (c2 < 'A' || c2 > 'Z') {
                        j.P(c2);
                        throw null;
                    }
                    sb2.append((char) (c2 - '3'));
                }
                return 1;
        }
    }

    @Override // nf.C4430a, nf.c
    public void k(d dVar) {
        switch (this.f53038b) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    if (dVar.b()) {
                        char a2 = dVar.a();
                        dVar.f53017d++;
                        h(a2, sb2);
                        if (sb2.length() % 3 == 0) {
                            C4430a.t(dVar, sb2);
                            if (j.X(dVar.f53014a, dVar.f53017d, 3) != 3) {
                                dVar.f53018e = 0;
                            }
                        }
                    }
                }
                m(dVar, sb2);
                break;
            default:
                super.k(dVar);
                break;
        }
    }

    @Override // nf.C4430a
    public final int l() {
        switch (this.f53038b) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // nf.C4430a
    public void m(d dVar, StringBuilder sb2) {
        switch (this.f53038b) {
            case 1:
                StringBuilder sb3 = dVar.f53016c;
                dVar.c(sb3.length());
                int length = dVar.f53019f.f53027b - sb3.length();
                dVar.f53017d -= sb2.length();
                String str = dVar.f53014a;
                if ((str.length() - dVar.f53020g) - dVar.f53017d > 1 || length > 1 || (str.length() - dVar.f53020g) - dVar.f53017d != length) {
                    dVar.d((char) 254);
                }
                if (dVar.f53018e < 0) {
                    dVar.f53018e = 0;
                    break;
                }
                break;
            default:
                super.m(dVar, sb2);
                break;
        }
    }
}
