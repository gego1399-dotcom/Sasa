package Vl;

import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1018i extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17159a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17160b;

    public C1018i(FileOutputStream fileOutputStream) {
        this.f17160b = fileOutputStream;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f17159a;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        switch (this.f17159a) {
            case 0:
                break;
            default:
                ((FileOutputStream) this.f17160b).flush();
                break;
        }
    }

    public String toString() {
        switch (this.f17159a) {
            case 0:
                return ((C1019j) this.f17160b) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        switch (this.f17159a) {
            case 0:
                ((C1019j) this.f17160b).v(i10);
                break;
            default:
                ((FileOutputStream) this.f17160b).write(i10);
                break;
        }
    }

    public C1018i(C1019j c1019j) {
        this.f17160b = c1019j;
    }

    @Override // java.io.OutputStream
    public void write(byte[] b7) {
        switch (this.f17159a) {
            case 1:
                Intrinsics.d(b7, "b");
                ((FileOutputStream) this.f17160b).write(b7);
                break;
            default:
                super.write(b7);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] data, int i10, int i11) {
        switch (this.f17159a) {
            case 0:
                Intrinsics.d(data, "data");
                ((C1019j) this.f17160b).write(data, i10, i11);
                break;
            default:
                Intrinsics.d(data, "bytes");
                ((FileOutputStream) this.f17160b).write(data, i10, i11);
                break;
        }
    }
}
