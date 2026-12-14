package com.braze.lrucache;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final g f24587a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[] f24588b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f24590d;

    public d(f fVar, g gVar) {
        this.f24590d = fVar;
        this.f24587a = gVar;
        this.f24588b = gVar.f24609c ? null : new boolean[fVar.f24601g];
    }

    public final OutputStream a() {
        FileOutputStream fileOutputStream;
        c cVar;
        f fVar = this.f24590d;
        if (fVar.f24601g <= 0) {
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + this.f24590d.f24601g);
        }
        synchronized (fVar) {
            try {
                g gVar = this.f24587a;
                if (gVar.f24610d != this) {
                    throw new IllegalStateException();
                }
                if (!gVar.f24609c) {
                    this.f24588b[0] = true;
                }
                File a2 = gVar.a(0);
                try {
                    fileOutputStream = new FileOutputStream(a2);
                } catch (FileNotFoundException unused) {
                    this.f24590d.f24595a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(a2);
                    } catch (FileNotFoundException unused2) {
                        return f.f24594q;
                    }
                }
                cVar = new c(this, fileOutputStream);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }
}
