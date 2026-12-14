package com.google.android.gms.internal.measurement;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.n7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2252n7 extends C7 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f30330a;

    public C2252n7(InputStream inputStream, ArrayList arrayList) {
        super(inputStream);
        this.f30330a = arrayList;
    }

    public static C2252n7 a(InputStream inputStream, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new C2252n7(inputStream, arrayList2);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f30330a.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            try {
                throw null;
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            Iterator it = this.f30330a.iterator();
            if (it.hasNext()) {
                throw Rh.C.h(it);
            }
        }
        return read;
    }

    @Override // com.google.android.gms.internal.measurement.C7, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        int read = ((FilterInputStream) this).in.read(bArr);
        if (read != -1) {
            Iterator it = this.f30330a.iterator();
            if (it.hasNext()) {
                throw Rh.C.h(it);
            }
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int read = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (read != -1) {
            Iterator it = this.f30330a.iterator();
            if (it.hasNext()) {
                throw Rh.C.h(it);
            }
        }
        return read;
    }
}
