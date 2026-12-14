package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.gms.internal.measurement.v7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2331v7 implements H7 {
    @Override // com.google.android.gms.internal.measurement.H7
    public final A7 a(Uri uri) {
        File b7 = AbstractC2184h.b(uri);
        return new A7(new FileInputStream(b7), b7);
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final boolean b(Uri uri) {
        return AbstractC2184h.b(uri).exists();
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final String c() {
        return "file";
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final File d(Uri uri) {
        return AbstractC2184h.b(uri);
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final OutputStream e(Uri uri) {
        File b7 = AbstractC2184h.b(uri);
        AbstractC2093y.r(b7);
        return new B7(new FileOutputStream(b7), b7);
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final void f(Uri uri) {
        File b7 = AbstractC2184h.b(uri);
        if (b7.isDirectory()) {
            throw new FileNotFoundException(String.format("%s is a directory", uri));
        }
        if (b7.delete()) {
            return;
        }
        if (!b7.exists()) {
            throw new FileNotFoundException(String.format("%s does not exist", uri));
        }
        throw new IOException(String.format("%s could not be deleted", uri));
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final void g(Uri uri, Uri uri2) {
        File b7 = AbstractC2184h.b(uri);
        File b8 = AbstractC2184h.b(uri2);
        AbstractC2093y.r(b8);
        if (!b7.renameTo(b8)) {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }
}
