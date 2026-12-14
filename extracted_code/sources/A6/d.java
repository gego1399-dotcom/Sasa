package A6;

import java.io.File;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f658a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f659b;

    /* renamed from: c, reason: collision with root package name */
    public final File[] f660c;

    /* renamed from: d, reason: collision with root package name */
    public final File[] f661d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f662e;

    /* renamed from: f, reason: collision with root package name */
    public c f663f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f664g;

    public d(e eVar, String str) {
        this.f664g = eVar;
        this.f658a = str;
        int i10 = eVar.f671g;
        File file = eVar.f665a;
        this.f659b = new long[i10];
        this.f660c = new File[i10];
        this.f661d = new File[i10];
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(i11);
            this.f660c[i11] = new File(file, sb2.toString());
            sb2.append(".tmp");
            this.f661d[i11] = new File(file, sb2.toString());
            sb2.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        for (long j10 : this.f659b) {
            sb2.append(' ');
            sb2.append(j10);
        }
        return sb2.toString();
    }
}
