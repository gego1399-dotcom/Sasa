package c5;

import Vl.A;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: c5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1582a {

    /* renamed from: a, reason: collision with root package name */
    public final String f23538a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f23539b = new long[2];

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f23540c = new ArrayList(2);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f23541d = new ArrayList(2);

    /* renamed from: e, reason: collision with root package name */
    public boolean f23542e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f23543f;

    /* renamed from: g, reason: collision with root package name */
    public A6.c f23544g;

    /* renamed from: h, reason: collision with root package name */
    public int f23545h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1585d f23546i;

    public C1582a(C1585d c1585d, String str) {
        this.f23546i = c1585d;
        this.f23538a = str;
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i10 = 0; i10 < 2; i10++) {
            sb2.append(i10);
            this.f23540c.add(this.f23546i.f23552a.d(sb2.toString()));
            sb2.append(".tmp");
            this.f23541d.add(this.f23546i.f23552a.d(sb2.toString()));
            sb2.setLength(length);
        }
    }

    public final C1583b a() {
        if (!this.f23542e || this.f23544g != null || this.f23543f) {
            return null;
        }
        ArrayList arrayList = this.f23540c;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            C1585d c1585d = this.f23546i;
            if (i10 >= size) {
                this.f23545h++;
                return new C1583b(c1585d, this);
            }
            int i11 = i10 + 1;
            if (!c1585d.f23565p.f((A) arrayList.get(i10))) {
                try {
                    c1585d.j(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i10 = i11;
        }
    }
}
