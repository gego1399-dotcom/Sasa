package pl;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: pl.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4608h {

    /* renamed from: a, reason: collision with root package name */
    public static final C4607g f54054a = new C4607g(new byte[0], 0, 0, null);

    /* renamed from: b, reason: collision with root package name */
    public static final int f54055b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f54056c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f54057d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f54058e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceArray f54059f;

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceArray f54060g;

    static {
        int intValue;
        int i10 = 0;
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f54055b = highestOneBit;
        int i11 = highestOneBit / 2;
        int i12 = i11 >= 1 ? i11 : 1;
        f54056c = i12;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", Intrinsics.areEqual(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        Intrinsics.c(property, "getProperty(...)");
        Integer o12 = p.o1(property);
        if (o12 != null && (intValue = o12.intValue()) >= 0) {
            i10 = intValue;
        }
        f54057d = i10;
        int i13 = i10 / i12;
        if (i13 < 8192) {
            i13 = 8192;
        }
        f54058e = i13;
        f54059f = new AtomicReferenceArray(highestOneBit);
        f54060g = new AtomicReferenceArray(i12);
    }

    public static final void a(C4607g segment) {
        C4607g c4607g = f54054a;
        Intrinsics.d(segment, "segment");
        if (segment.f54052f != null || segment.f54053g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC4611k abstractC4611k = segment.f54050d;
        if (abstractC4611k != null) {
            C4606f c4606f = (C4606f) abstractC4611k;
            if (c4606f.f54046b != 0) {
                int decrementAndGet = C4606f.f54045c.decrementAndGet(c4606f);
                if (decrementAndGet >= 0) {
                    return;
                }
                if (decrementAndGet != -1) {
                    throw new IllegalStateException(("Shared copies count is negative: " + (decrementAndGet + 1)).toString());
                }
                c4606f.f54046b = 0;
            }
        }
        AtomicReferenceArray atomicReferenceArray = f54059f;
        int id2 = (int) ((f54055b - 1) & Thread.currentThread().getId());
        segment.f54048b = 0;
        segment.f54051e = true;
        while (true) {
            C4607g c4607g2 = (C4607g) atomicReferenceArray.get(id2);
            if (c4607g2 != c4607g) {
                int i10 = c4607g2 != null ? c4607g2.f54049c : 0;
                if (i10 < 65536) {
                    segment.f54052f = c4607g2;
                    segment.f54049c = i10 + JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                    while (!atomicReferenceArray.compareAndSet(id2, c4607g2, segment)) {
                        if (atomicReferenceArray.get(id2) != c4607g2) {
                            break;
                        }
                    }
                    return;
                }
                if (f54057d <= 0) {
                    return;
                }
                segment.f54048b = 0;
                segment.f54051e = true;
                int id3 = (int) ((f54056c - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = f54060g;
                int i11 = 0;
                while (true) {
                    C4607g c4607g3 = (C4607g) atomicReferenceArray2.get(id3);
                    if (c4607g3 != c4607g) {
                        int i12 = (c4607g3 != null ? c4607g3.f54049c : 0) + JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                        if (i12 <= f54058e) {
                            segment.f54052f = c4607g3;
                            segment.f54049c = i12;
                            while (!atomicReferenceArray2.compareAndSet(id3, c4607g3, segment)) {
                                if (atomicReferenceArray2.get(id3) != c4607g3) {
                                    break;
                                }
                            }
                            return;
                        }
                        int i13 = f54056c;
                        if (i11 >= i13) {
                            return;
                        }
                        i11++;
                        id3 = (id3 + 1) & (i13 - 1);
                    }
                }
            }
        }
    }

    public static final C4607g b() {
        AtomicReferenceArray atomicReferenceArray;
        C4607g c4607g;
        C4607g c4607g2;
        int id2 = (int) ((f54055b - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f54059f;
            c4607g = f54054a;
            c4607g2 = (C4607g) atomicReferenceArray.getAndSet(id2, c4607g);
        } while (Intrinsics.areEqual(c4607g2, c4607g));
        if (c4607g2 != null) {
            atomicReferenceArray.set(id2, c4607g2.f54052f);
            c4607g2.f54052f = null;
            c4607g2.f54049c = 0;
            return c4607g2;
        }
        atomicReferenceArray.set(id2, null);
        if (f54057d <= 0) {
            return new C4607g();
        }
        int i10 = f54056c;
        int id3 = (int) (Thread.currentThread().getId() & (i10 - 1));
        int i11 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = f54060g;
            C4607g c4607g3 = (C4607g) atomicReferenceArray2.getAndSet(id3, c4607g);
            if (!Intrinsics.areEqual(c4607g3, c4607g)) {
                if (c4607g3 != null) {
                    atomicReferenceArray2.set(id3, c4607g3.f54052f);
                    c4607g3.f54052f = null;
                    c4607g3.f54049c = 0;
                    return c4607g3;
                }
                atomicReferenceArray2.set(id3, null);
                if (i11 >= i10) {
                    return new C4607g();
                }
                id3 = (id3 + 1) & (i10 - 1);
                i11++;
            }
        }
    }
}
