package L6;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class G implements C6.k {

    /* renamed from: d, reason: collision with root package name */
    public static final C6.h f9730d = new C6.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new i(1));

    /* renamed from: e, reason: collision with root package name */
    public static final C6.h f9731e = new C6.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new i(2));

    /* renamed from: f, reason: collision with root package name */
    public static final E f9732f = new E(0);

    /* renamed from: g, reason: collision with root package name */
    public static final List f9733g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a, reason: collision with root package name */
    public final D f9734a;

    /* renamed from: b, reason: collision with root package name */
    public final F6.a f9735b;

    /* renamed from: c, reason: collision with root package name */
    public final E f9736c = f9732f;

    public G(F6.a aVar, D d7) {
        this.f9735b = aVar;
        this.f9734a = d7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C6.k
    public final E6.E a(Object obj, int i10, int i11, C6.i iVar) {
        boolean isTerminated;
        boolean isTerminated2;
        long longValue = ((Long) iVar.c(f9730d)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException(A.B.k(longValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer num = (Integer) iVar.c(f9731e);
        if (num == null) {
            num = 2;
        }
        m mVar = (m) iVar.c(m.f9761g);
        if (mVar == null) {
            mVar = m.f9760f;
        }
        m mVar2 = mVar;
        this.f9736c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        boolean z5 = false;
        try {
            this.f9734a.o(mediaMetadataRetriever, obj);
            Bitmap c2 = c(obj, mediaMetadataRetriever, longValue, num.intValue(), i10, i11, mVar2);
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
                if (executorService != ForkJoinPool.commonPool() && !(isTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!isTerminated2) {
                        try {
                            isTerminated2 = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z5) {
                                executorService.shutdownNow();
                                z5 = true;
                            }
                        }
                    }
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            return C0577c.d(this.f9735b, c2);
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService2 = (ExecutorService) mediaMetadataRetriever;
                if (executorService2 != ForkJoinPool.commonPool() && !(isTerminated = executorService2.isTerminated())) {
                    executorService2.shutdown();
                    while (!isTerminated) {
                        try {
                            isTerminated = executorService2.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused2) {
                            if (!z5) {
                                executorService2.shutdownNow();
                                z5 = true;
                            }
                        }
                    }
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            throw th2;
        }
    }

    @Override // C6.k
    public final boolean b(Object obj, C6.i iVar) {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(4:5|6|7|(1:9)(6:10|12|13|(2:15|(1:17)(3:18|19|20))|23|24))|35|(5:42|43|44|(1:50)|48)|(1:53)|54|(3:82|(0)|(1:70)(2:71|72))(4:58|(3:61|(1:63)(1:80)|59)|81|(0)(0))|64|65|66|(3:74|75|(1:77))|(0)(0)|(3:(0)|(1:29)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r4 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015a, code lost:
    
        android.util.Log.isLoggable("VideoDecoder", 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f5, code lost:
    
        if (r1 < 33) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap c(java.lang.Object r14, android.media.MediaMetadataRetriever r15, long r16, int r18, int r19, int r20, L6.m r21) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L6.G.c(java.lang.Object, android.media.MediaMetadataRetriever, long, int, int, int, L6.m):android.graphics.Bitmap");
    }
}
