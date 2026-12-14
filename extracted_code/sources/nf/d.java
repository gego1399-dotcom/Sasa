package nf;

import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f53014a;

    /* renamed from: b, reason: collision with root package name */
    public g f53015b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f53016c;

    /* renamed from: d, reason: collision with root package name */
    public int f53017d;

    /* renamed from: e, reason: collision with root package name */
    public int f53018e;

    /* renamed from: f, reason: collision with root package name */
    public f f53019f;

    /* renamed from: g, reason: collision with root package name */
    public int f53020g;

    public d(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c2 = (char) (bytes[i10] & 255);
            if (c2 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c2);
        }
        this.f53014a = sb2.toString();
        this.f53015b = g.f53034a;
        this.f53016c = new StringBuilder(str.length());
        this.f53018e = -1;
    }

    public final char a() {
        return this.f53014a.charAt(this.f53017d);
    }

    public final boolean b() {
        return this.f53017d < this.f53014a.length() - this.f53020g;
    }

    public final void c(int i10) {
        f fVar = this.f53019f;
        if (fVar == null || i10 > fVar.f53027b) {
            this.f53019f = f.e(i10, this.f53015b);
        }
    }

    public final void d(char c2) {
        this.f53016c.append(c2);
    }
}
