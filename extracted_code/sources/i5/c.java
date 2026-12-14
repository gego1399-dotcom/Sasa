package i5;

import Gl.D;
import Gl.r;
import android.graphics.Bitmap;
import java.util.Date;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final D f46950a;

    /* renamed from: b, reason: collision with root package name */
    public final b f46951b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f46952c;

    /* renamed from: d, reason: collision with root package name */
    public final String f46953d;

    /* renamed from: e, reason: collision with root package name */
    public final Date f46954e;

    /* renamed from: f, reason: collision with root package name */
    public final String f46955f;

    /* renamed from: g, reason: collision with root package name */
    public final Date f46956g;

    /* renamed from: h, reason: collision with root package name */
    public final long f46957h;

    /* renamed from: i, reason: collision with root package name */
    public final long f46958i;

    /* renamed from: j, reason: collision with root package name */
    public final String f46959j;

    /* renamed from: k, reason: collision with root package name */
    public final int f46960k;

    public c(D d7, b bVar) {
        int i10;
        this.f46950a = d7;
        this.f46951b = bVar;
        this.f46960k = -1;
        if (bVar != null) {
            this.f46957h = bVar.f46946c;
            this.f46958i = bVar.f46947d;
            r rVar = bVar.f46949f;
            int size = rVar.size();
            int i11 = 0;
            while (i11 < size) {
                int i12 = i11 + 1;
                String n = rVar.n(i11);
                String t9 = rVar.t(i11);
                if (p.e1(n, "Date", true)) {
                    String f6 = rVar.f("Date");
                    this.f46952c = f6 != null ? Ll.c.a(f6) : null;
                    this.f46953d = t9;
                } else if (p.e1(n, "Expires", true)) {
                    String f10 = rVar.f("Expires");
                    this.f46956g = f10 != null ? Ll.c.a(f10) : null;
                } else if (p.e1(n, "Last-Modified", true)) {
                    String f11 = rVar.f("Last-Modified");
                    this.f46954e = f11 != null ? Ll.c.a(f11) : null;
                    this.f46955f = t9;
                } else if (p.e1(n, "ETag", true)) {
                    this.f46959j = t9;
                } else if (p.e1(n, "Age", true)) {
                    Bitmap.Config[] configArr = n5.f.f52153a;
                    Long p1 = p.p1(t9);
                    if (p1 == null) {
                        i10 = -1;
                    } else {
                        long longValue = p1.longValue();
                        i10 = longValue > 2147483647L ? Integer.MAX_VALUE : longValue < 0 ? 0 : (int) longValue;
                    }
                    this.f46960k = i10;
                }
                i11 = i12;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e5, code lost:
    
        if (r9 > r16) goto L63;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, kotlin.Lazy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final i5.d a() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i5.c.a():i5.d");
    }
}
