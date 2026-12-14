package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileInputStream;

/* loaded from: classes.dex */
public final class A7 extends C7 implements InterfaceC2341w7 {

    /* renamed from: a, reason: collision with root package name */
    public final File f29595a;

    public A7(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.f29595a = file;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2341w7
    public final File b() {
        return this.f29595a;
    }
}
