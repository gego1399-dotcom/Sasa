package L6;

import android.graphics.Bitmap;
import java.io.File;

/* loaded from: classes3.dex */
public final class A implements E6.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9724a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9725b;

    public A(byte[] bArr) {
        Y6.g.c(bArr, "Argument must not be null");
        this.f9725b = bArr;
    }

    private final void a() {
    }

    private final void d() {
    }

    private final void e() {
    }

    @Override // E6.E
    public final void b() {
        int i10 = this.f9724a;
    }

    @Override // E6.E
    public final Class c() {
        switch (this.f9724a) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            default:
                return ((File) this.f9725b).getClass();
        }
    }

    @Override // E6.E
    public final Object get() {
        switch (this.f9724a) {
            case 0:
                return (Bitmap) this.f9725b;
            case 1:
                return (byte[]) this.f9725b;
            default:
                return (File) this.f9725b;
        }
    }

    @Override // E6.E
    public final int getSize() {
        switch (this.f9724a) {
            case 0:
                return Y6.m.c((Bitmap) this.f9725b);
            case 1:
                return ((byte[]) this.f9725b).length;
            default:
                return 1;
        }
    }

    public A(File file) {
        Y6.g.c(file, "Argument must not be null");
        this.f9725b = file;
    }

    public A(Bitmap bitmap) {
        this.f9725b = bitmap;
    }
}
