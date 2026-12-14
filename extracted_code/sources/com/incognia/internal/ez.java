package com.incognia.internal;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class ez extends FilterOutputStream {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f37186b;

    public ez(FileOutputStream fileOutputStream) {
        super(fileOutputStream);
        this.f37186b = new AtomicLong(0L);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i10) {
        super.write(i10);
        this.f37186b.incrementAndGet();
    }
}
