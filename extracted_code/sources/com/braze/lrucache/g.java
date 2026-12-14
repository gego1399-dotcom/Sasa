package com.braze.lrucache;

import java.io.File;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f24607a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f24608b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24609c;

    /* renamed from: d, reason: collision with root package name */
    public d f24610d;

    /* renamed from: e, reason: collision with root package name */
    public final int f24611e;

    /* renamed from: f, reason: collision with root package name */
    public final File f24612f;

    public g(String str, int i10, File file) {
        this.f24607a = str;
        this.f24611e = i10;
        this.f24612f = file;
        this.f24608b = new long[i10];
    }

    public final File a(int i10) {
        return new File(this.f24612f, this.f24607a + "." + i10 + ".tmp");
    }
}
