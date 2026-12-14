package Vl;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final F f17123a = new F(new byte[0], 0, 0, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f17124b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f17125c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f17124b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f17125c = atomicReferenceArr;
    }

    public static final void a(F segment) {
        Intrinsics.d(segment, "segment");
        if (segment.f17121f != null || segment.f17122g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f17119d) {
            return;
        }
        AtomicReference atomicReference = f17125c[(int) (Thread.currentThread().getId() & (f17124b - 1))];
        F f6 = f17123a;
        F f10 = (F) atomicReference.getAndSet(f6);
        if (f10 == f6) {
            return;
        }
        int i10 = f10 != null ? f10.f17118c : 0;
        if (i10 >= 65536) {
            atomicReference.set(f10);
            return;
        }
        segment.f17121f = f10;
        segment.f17117b = 0;
        segment.f17118c = i10 + JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        atomicReference.set(segment);
    }

    public static final F b() {
        AtomicReference atomicReference = f17125c[(int) (Thread.currentThread().getId() & (f17124b - 1))];
        F f6 = f17123a;
        F f10 = (F) atomicReference.getAndSet(f6);
        if (f10 == f6) {
            return new F();
        }
        if (f10 == null) {
            atomicReference.set(null);
            return new F();
        }
        atomicReference.set(f10.f17121f);
        f10.f17121f = null;
        f10.f17118c = 0;
        return f10;
    }
}
