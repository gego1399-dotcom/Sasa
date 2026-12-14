package Wl;

import Vl.A;
import Vl.C1019j;
import Vl.E;
import androidx.room.I;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.v;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes4.dex */
public abstract class i {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = A.f17101b;
        A k10 = V2.f.k("/");
        LinkedHashMap s6 = y.s(new Pair(k10, new f(k10, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (f fVar : CollectionsKt.w0(arrayList, new C1.g(8))) {
            if (((f) s6.put(fVar.f18113a, fVar)) == null) {
                while (true) {
                    A a2 = fVar.f18113a;
                    A b7 = a2.b();
                    if (b7 != null) {
                        f fVar2 = (f) s6.get(b7);
                        if (fVar2 != null) {
                            fVar2.f18127q.add(a2);
                            break;
                        }
                        f fVar3 = new f(b7, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        s6.put(b7, fVar3);
                        fVar3.f18127q.add(a2);
                        fVar = fVar3;
                    }
                }
            }
        }
        return s6;
    }

    public static final String b(int i10) {
        I.P(16);
        String num = Integer.toString(i10, 16);
        Intrinsics.c(num, "toString(...)");
        return "0x".concat(num);
    }

    public static final f c(final E e10) {
        int b7 = e10.b();
        if (b7 != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(b7));
        }
        e10.skip(4L);
        short d7 = e10.d();
        int i10 = d7 & 65535;
        if ((d7 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        int d8 = e10.d() & 65535;
        int d10 = e10.d() & 65535;
        int d11 = e10.d() & 65535;
        long b8 = e10.b() & 4294967295L;
        final v vVar = new v();
        vVar.f50901a = e10.b() & 4294967295L;
        final v vVar2 = new v();
        vVar2.f50901a = e10.b() & 4294967295L;
        int d12 = e10.d() & 65535;
        int d13 = e10.d() & 65535;
        int d14 = 65535 & e10.d();
        e10.skip(8L);
        final v vVar3 = new v();
        vVar3.f50901a = e10.b() & 4294967295L;
        String e11 = e10.e(d12);
        if (StringsKt.x1(e11, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        final long j10 = vVar2.f50901a == 4294967295L ? 8 : 0L;
        if (vVar.f50901a == 4294967295L) {
            j10 += 8;
        }
        if (vVar3.f50901a == 4294967295L) {
            j10 += 8;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final s sVar = new s();
        d(e10, d13, new Function2() { // from class: Wl.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int intValue = ((Integer) obj).intValue();
                long longValue = ((Long) obj2).longValue();
                E e12 = e10;
                if (intValue == 1) {
                    s sVar2 = s.this;
                    if (sVar2.f50898a) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    sVar2.f50898a = true;
                    if (longValue < j10) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    v vVar4 = vVar2;
                    long j11 = vVar4.f50901a;
                    if (j11 == 4294967295L) {
                        j11 = e12.c();
                    }
                    vVar4.f50901a = j11;
                    v vVar5 = vVar;
                    vVar5.f50901a = vVar5.f50901a == 4294967295L ? e12.c() : 0L;
                    v vVar6 = vVar3;
                    vVar6.f50901a = vVar6.f50901a == 4294967295L ? e12.c() : 0L;
                } else if (intValue == 10) {
                    if (longValue < 4) {
                        throw new IOException("bad zip: NTFS extra too short");
                    }
                    e12.skip(4L);
                    i.d(e12, (int) (longValue - 4), new g(objectRef, e12, objectRef2, objectRef3));
                }
                return Unit.INSTANCE;
            }
        });
        if (j10 > 0 && !sVar.f50898a) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String e12 = e10.e(d14);
        String str = A.f17101b;
        return new f(V2.f.k("/").d(e11), p.d1(e11, "/", false), e12, b8, vVar.f50901a, vVar2.f50901a, d8, vVar3.f50901a, d11, d10, (Long) objectRef.f50892a, (Long) objectRef2.f50892a, (Long) objectRef3.f50892a, 57344);
    }

    public static final void d(E e10, int i10, Function2 function2) {
        C1019j c1019j = e10.f17114b;
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int d7 = e10.d() & 65535;
            long d8 = e10.d() & 65535;
            long j11 = j10 - 4;
            if (j11 < d8) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            e10.n(d8);
            long j12 = c1019j.f17162b;
            function2.invoke(Integer.valueOf(d7), Long.valueOf(d8));
            long j13 = (c1019j.f17162b + d8) - j12;
            if (j13 < 0) {
                throw new IOException(j0.f.f(d7, "unsupported zip: too many bytes processed for "));
            }
            if (j13 > 0) {
                c1019j.skip(j13);
            }
            j10 = j11 - d8;
        }
    }

    public static final f e(E e10, f fVar) {
        int b7 = e10.b();
        if (b7 != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(b7));
        }
        e10.skip(2L);
        short d7 = e10.d();
        int i10 = d7 & 65535;
        if ((d7 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        e10.skip(18L);
        int d8 = e10.d() & 65535;
        e10.skip(e10.d() & 65535);
        if (fVar == null) {
            e10.skip(d8);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        d(e10, d8, new g(e10, objectRef, objectRef2, objectRef3));
        return new f(fVar.f18113a, fVar.f18114b, fVar.f18115c, fVar.f18116d, fVar.f18117e, fVar.f18118f, fVar.f18119g, fVar.f18120h, fVar.f18121i, fVar.f18122j, fVar.f18123k, fVar.f18124l, fVar.m, (Integer) objectRef.f50892a, (Integer) objectRef2.f50892a, (Integer) objectRef3.f50892a);
    }
}
