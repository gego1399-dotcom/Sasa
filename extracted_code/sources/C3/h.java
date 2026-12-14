package C3;

import C2.P;
import C2.y;
import E6.E;
import L6.A;
import S1.o;
import W2.s;
import W2.t;
import W2.v;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import c3.d0;
import c3.e0;
import coil.memory.MemoryCache$Key;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.util.concurrent.ListenableFuture;
import h5.C3551f;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import k3.C;
import k3.k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ld.C4152a;
import md.InterfaceC4249z;

/* loaded from: classes3.dex */
public final class h implements o, C, Q6.a, e0, InterfaceC4249z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2539a;

    /* renamed from: b, reason: collision with root package name */
    public int f2540b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2541c;

    public /* synthetic */ h(int i10, int i11, Object obj) {
        this.f2539a = i11;
        this.f2541c = obj;
        this.f2540b = i10;
    }

    @Override // c3.e0
    public void a() {
        v vVar = ((t) this.f2541c).f17432l;
        if (vVar != null) {
            throw vVar;
        }
    }

    public void b() {
        WeakReference weakReference;
        this.f2540b = 0;
        Iterator it = ((LinkedHashMap) this.f2541c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                C3551f c3551f = (C3551f) CollectionsKt.L(arrayList);
                Bitmap bitmap = null;
                if (c3551f != null && (weakReference = c3551f.f46156b) != null) {
                    bitmap = (Bitmap) weakReference.get();
                }
                if (bitmap == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i10 < size) {
                    int i12 = i10 + 1;
                    int i13 = i10 - i11;
                    if (((C3551f) arrayList.get(i13)).f46156b.get() == null) {
                        arrayList.remove(i13);
                        i11++;
                    }
                    i10 = i12;
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public synchronized String c(Date date) {
        String format = ((SimpleDateFormat) this.f2541c).format(date);
        if (this.f2540b >= 24) {
            Intrinsics.checkNotNull(format);
            return format;
        }
        Intrinsics.checkNotNull(format);
        Intrinsics.d(format, "<this>");
        int length = format.length() - 2;
        if (length < 0) {
            length = 0;
        }
        return StringsKt.d2(length, format) + ":" + StringsKt.e2(2, format);
    }

    @Override // md.InterfaceC4249z
    public /* synthetic */ ListenableFuture call() {
        return ((A8.a) this.f2541c).a0(this.f2540b);
    }

    @Override // S1.o
    public boolean d(View view) {
        ((BottomSheetBehavior) this.f2541c).J(this.f2540b);
        return true;
    }

    public long e(k kVar) {
        y yVar = (y) this.f2541c;
        int i10 = 0;
        kVar.l(yVar.f2399a, 0, 1, false);
        int i11 = yVar.f2399a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        kVar.l(yVar.f2399a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (yVar.f2399a[i10] & 255) + (i14 << 8);
        }
        this.f2540b = i13 + 1 + this.f2540b;
        return i14;
    }

    public synchronized void f(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i10) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2541c;
            Object obj = linkedHashMap.get(memoryCache$Key);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(memoryCache$Key, obj);
            }
            ArrayList arrayList = (ArrayList) obj;
            int identityHashCode = System.identityHashCode(bitmap);
            C3551f c3551f = new C3551f(identityHashCode, new WeakReference(bitmap), map, i10);
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    arrayList.add(c3551f);
                    break;
                }
                int i12 = i11 + 1;
                C3551f c3551f2 = (C3551f) arrayList.get(i11);
                if (i10 < c3551f2.f46158d) {
                    i11 = i12;
                } else if (c3551f2.f46155a == identityHashCode && c3551f2.f46156b.get() == bitmap) {
                    arrayList.set(i11, c3551f);
                } else {
                    arrayList.add(i11, c3551f);
                }
            }
            int i13 = this.f2540b;
            this.f2540b = i13 + 1;
            if (i13 >= 10) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean g(k kVar) {
        y yVar = (y) this.f2541c;
        long j10 = kVar.f50471c;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        kVar.l(yVar.f2399a, 0, 4, false);
        long B10 = yVar.B();
        this.f2540b = 4;
        while (true) {
            if (B10 != 440786851) {
                int i11 = this.f2540b + 1;
                this.f2540b = i11;
                if (i11 == i10) {
                    break;
                }
                kVar.l(yVar.f2399a, 0, 1, false);
                B10 = ((B10 << 8) & (-256)) | (yVar.f2399a[0] & 255);
            } else {
                long e10 = e(kVar);
                long j12 = this.f2540b;
                if (e10 != Long.MIN_VALUE && (j10 == -1 || j12 + e10 < j10)) {
                    while (true) {
                        long j13 = this.f2540b;
                        long j14 = j12 + e10;
                        if (j13 < j14) {
                            if (e(kVar) != Long.MIN_VALUE) {
                                long e11 = e(kVar);
                                if (e11 < 0 || e11 > 2147483647L) {
                                    break;
                                }
                                if (e11 != 0) {
                                    int i12 = (int) e11;
                                    kVar.a(i12, false);
                                    this.f2540b += i12;
                                }
                            } else {
                                break;
                            }
                        } else if (j13 == j14) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // c3.e0
    public boolean isReady() {
        t tVar = (t) this.f2541c;
        int i10 = this.f2540b;
        if (tVar.f17435q) {
            return false;
        }
        s sVar = (s) tVar.f17425e.get(i10);
        return sVar.f17417c.x(sVar.f17418d);
    }

    @Override // c3.e0
    public int m(long j10) {
        t tVar = (t) this.f2541c;
        int i10 = this.f2540b;
        if (tVar.f17435q) {
            return -3;
        }
        s sVar = (s) tVar.f17425e.get(i10);
        d0 d0Var = sVar.f17417c;
        int v10 = d0Var.v(j10, sVar.f17418d);
        d0Var.H(v10);
        return v10;
    }

    @Override // c3.e0
    public int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        t tVar = (t) this.f2541c;
        int i11 = this.f2540b;
        if (tVar.f17435q) {
            return -3;
        }
        s sVar = (s) tVar.f17425e.get(i11);
        return sVar.f17417c.C(bVar, fVar, i10, sVar.f17418d);
    }

    @Override // Q6.a
    public E o(E e10, C6.i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) e10.get()).compress((Bitmap.CompressFormat) this.f2541c, this.f2540b, byteArrayOutputStream);
        e10.b();
        return new A(byteArrayOutputStream.toByteArray());
    }

    public String toString() {
        switch (this.f2539a) {
            case 2:
                C4152a c4152a = (C4152a) this.f2541c;
                ArrayList arrayList = new ArrayList(c4152a.f51382b);
                int i10 = 0;
                while (true) {
                    int i11 = c4152a.f51382b;
                    if (i10 >= i11) {
                        return "UnsupportedBrands{major=" + P.d0(this.f2540b) + ", compatible=" + arrayList + "}";
                    }
                    P4.y.n(i10, i11);
                    arrayList.add(P.d0(c4152a.f51381a[i10]));
                    i10++;
                }
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(int i10, boolean z5) {
        this.f2539a = i10;
    }

    public h(int i10) {
        this.f2539a = i10;
        switch (i10) {
            case 4:
                this.f2541c = Bitmap.CompressFormat.JPEG;
                this.f2540b = 100;
                break;
            case 10:
                this.f2541c = new LinkedHashMap();
                break;
            case 15:
                int i11 = Build.VERSION.SDK_INT;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.ROOT);
                this.f2540b = i11;
                this.f2541c = simpleDateFormat;
                break;
            default:
                this.f2541c = new y(8);
                break;
        }
    }

    public h(int i10, int[] iArr) {
        C4152a c4152a;
        this.f2539a = 2;
        this.f2540b = i10;
        if (iArr != null) {
            C4152a c4152a2 = C4152a.f51380c;
            c4152a = iArr.length == 0 ? C4152a.f51380c : new C4152a(Arrays.copyOf(iArr, iArr.length));
        } else {
            c4152a = C4152a.f51380c;
        }
        this.f2541c = c4152a;
    }

    public h(int i10, Hi.g[] gVarArr) {
        this.f2539a = 13;
        this.f2540b = i10;
        this.f2541c = gVarArr;
    }
}
