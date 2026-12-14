package com.google.android.gms.internal.measurement;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.o7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2262o7 extends D7 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f30342a;

    public C2262o7(OutputStream outputStream, ArrayList arrayList) {
        super(outputStream);
        this.f30342a = arrayList;
    }

    public static C2262o7 a(OutputStream outputStream, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new C2262o7(outputStream, arrayList2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f30342a.iterator();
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

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i10) {
        ((FilterOutputStream) this).out.write(i10);
        Iterator it = this.f30342a.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }

    @Override // com.google.android.gms.internal.measurement.D7, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        ((FilterOutputStream) this).out.write(bArr);
        Iterator it = this.f30342a.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                int length = bArr.length;
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // com.google.android.gms.internal.measurement.D7, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        ((FilterOutputStream) this).out.write(bArr, i10, i11);
        Iterator it = this.f30342a.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }
}
