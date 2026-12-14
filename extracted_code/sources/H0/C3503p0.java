package h0;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import y.C5253K;

/* renamed from: h0.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3503p0 extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public List f45869j;

    /* renamed from: k, reason: collision with root package name */
    public List f45870k;

    /* renamed from: l, reason: collision with root package name */
    public List f45871l;
    public C5253K m;
    public C5253K n;

    /* renamed from: o, reason: collision with root package name */
    public C5253K f45872o;

    /* renamed from: p, reason: collision with root package name */
    public Set f45873p;

    /* renamed from: q, reason: collision with root package name */
    public C5253K f45874q;

    /* renamed from: r, reason: collision with root package name */
    public int f45875r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ X f45876s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C3505q0 f45877t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3503p0(C3505q0 c3505q0, Continuation continuation) {
        super(3, continuation);
        this.f45877t = c3505q0;
    }

    public static final void d(C3505q0 c3505q0, List list, List list2, List list3, C5253K c5253k, C5253K c5253k2, C5253K c5253k3, C5253K c5253k4) {
        char c2;
        long j10;
        long j11;
        synchronized (c3505q0.f45882b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C3513y c3513y = (C3513y) list3.get(i10);
                    c3513y.a();
                    c3505q0.G(c3513y);
                }
                list3.clear();
                Object[] objArr = c5253k.f57877b;
                long[] jArr = c5253k.f57876a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    j10 = 255;
                    while (true) {
                        long j12 = jArr[i11];
                        c2 = 7;
                        j11 = -9187201950435737472L;
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j12 & 255) < 128) {
                                    C3513y c3513y2 = (C3513y) objArr[(i11 << 3) + i13];
                                    c3513y2.a();
                                    c3505q0.G(c3513y2);
                                }
                                j12 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                } else {
                    c2 = 7;
                    j10 = 255;
                    j11 = -9187201950435737472L;
                }
                c5253k.b();
                Object[] objArr2 = c5253k2.f57877b;
                long[] jArr2 = c5253k2.f57876a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j13 = jArr2[i14];
                        if ((((~j13) << c2) & j13 & j11) != j11) {
                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                            for (int i16 = 0; i16 < i15; i16++) {
                                if ((j13 & j10) < 128) {
                                    ((C3513y) objArr2[(i14 << 3) + i16]).g();
                                }
                                j13 >>= 8;
                            }
                            if (i15 != 8) {
                                break;
                            }
                        }
                        if (i14 == length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
                c5253k2.b();
                c5253k3.b();
                Object[] objArr3 = c5253k4.f57877b;
                long[] jArr3 = c5253k4.f57876a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j14 = jArr3[i17];
                        if ((((~j14) << c2) & j14 & j11) != j11) {
                            int i18 = 8 - ((~(i17 - length3)) >>> 31);
                            for (int i19 = 0; i19 < i18; i19++) {
                                if ((j14 & j10) < 128) {
                                    C3513y c3513y3 = (C3513y) objArr3[(i17 << 3) + i19];
                                    c3513y3.a();
                                    c3505q0.G(c3513y3);
                                }
                                j14 >>= 8;
                            }
                            if (i18 != 8) {
                                break;
                            }
                        }
                        if (i17 == length3) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                }
                c5253k4.b();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void e(List list, C3505q0 c3505q0) {
        list.clear();
        synchronized (c3505q0.f45882b) {
            try {
                ArrayList arrayList = c3505q0.f45890j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.add((AbstractC3473a0) arrayList.get(i10));
                }
                c3505q0.f45890j.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C3503p0 c3503p0 = new C3503p0(this.f45877t, (Continuation) obj3);
        c3503p0.f45876s = (X) obj2;
        return c3503p0.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0150 -> B:6:0x0158). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01f0 -> B:20:0x00a2). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3503p0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
