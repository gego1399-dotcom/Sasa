package Jh;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class g implements Sh.e {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f8514a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8515b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f8516c = new AtomicBoolean(false);

    public g(FlutterJNI flutterJNI, int i10) {
        this.f8514a = flutterJNI;
        this.f8515b = i10;
    }

    @Override // Sh.e
    public final void a(ByteBuffer byteBuffer) {
        if (this.f8516c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i10 = this.f8515b;
        FlutterJNI flutterJNI = this.f8514a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i10);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i10, byteBuffer, byteBuffer.position());
        }
    }
}
