package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileOutputStream;

/* loaded from: classes3.dex */
public final class B7 extends D7 implements InterfaceC2341w7 {

    /* renamed from: a, reason: collision with root package name */
    public final FileOutputStream f29609a;

    /* renamed from: b, reason: collision with root package name */
    public final File f29610b;

    public B7(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f29609a = fileOutputStream;
        this.f29610b = file;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2341w7
    public final File b() {
        return this.f29610b;
    }
}
