package I6;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: I6.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0511d implements com.bumptech.glide.load.data.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7524a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7525b;

    public /* synthetic */ C0511d(int i10, Object obj) {
        this.f7524a = i10;
        this.f7525b = obj;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        int i10 = this.f7524a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f7524a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f7525b.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f7524a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        switch (this.f7524a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f7524a) {
            case 0:
                try {
                    dVar.f(Y6.c.a((File) this.f7525b));
                    break;
                } catch (IOException e10) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    dVar.c(e10);
                    return;
                }
            default:
                dVar.f(this.f7525b);
                break;
        }
    }
}
