package Kl;

import Uj.o0;
import V3.r;
import Vl.InterfaceC1020k;
import Vl.InterfaceC1021l;
import W2.A;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9328a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9329b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9330c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9331d;

    public m() {
        kotlin.j jVar = kotlin.j.f50884b;
        this.f9329b = LazyKt.a(jVar, io.sentry.android.replay.util.c.f48945d);
        this.f9330c = LazyKt.a(jVar, new o0(17, this));
        this.f9331d = LazyKt.a(jVar, io.sentry.android.replay.util.c.f48946e);
    }

    public List a(Bitmap bitmap, io.sentry.android.replay.viewhierarchy.g gVar, Matrix matrix) {
        Intrinsics.d(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        gVar.a(new r(this, bitmap, matrix, arrayList, canvas));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f9328a) {
            case 0:
                ((e) this.f9331d).a(true, true, null);
                break;
            case 1:
                Handler handler = (Handler) this.f9331d;
                HandlerThread handlerThread = (HandlerThread) this.f9330c;
                Objects.requireNonNull(handlerThread);
                handler.post(new A2.b(24, handlerThread));
                try {
                    handlerThread.join();
                    break;
                } catch (InterruptedException unused) {
                    handlerThread.interrupt();
                    return;
                }
            default:
                ?? r02 = this.f9329b;
                if (r02.isInitialized() && !((Bitmap) r02.getValue()).isRecycled()) {
                    ((Bitmap) r02.getValue()).recycle();
                    break;
                }
                break;
        }
    }

    public m(A a2, OutputStream outputStream) {
        this.f9329b = outputStream;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
        this.f9330c = handlerThread;
        handlerThread.start();
        this.f9331d = new Handler(handlerThread.getLooper());
    }

    public m(InterfaceC1021l source, InterfaceC1020k sink, e eVar) {
        this.f9331d = eVar;
        Intrinsics.d(source, "source");
        Intrinsics.d(sink, "sink");
        this.f9329b = source;
        this.f9330c = sink;
    }
}
