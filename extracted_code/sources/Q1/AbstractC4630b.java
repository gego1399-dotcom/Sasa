package q1;

import Rh.C;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import i2.AbstractC3656c;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import m0.C4186g;
import t0.C4834o;
import t0.InterfaceC4837r;
import ul.C5007a;
import wl.p0;
import wl.q0;
import xj.C5219c;

/* renamed from: q1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4630b {
    public static long a(float f6) {
        return (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
    }

    public static final p0 b(String str) {
        ul.e eVar = ul.e.f56456o;
        if (StringsKt.G1(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((C4186g) q0.f57241a.values()).iterator();
        while (((AbstractC3656c) it).hasNext()) {
            KSerializer kSerializer = (KSerializer) ((C5219c) it).next();
            if (Intrinsics.areEqual(str, kSerializer.getDescriptor().h())) {
                StringBuilder v10 = C.v("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                v10.append(kotlin.jvm.internal.w.f50902a.b(kSerializer.getClass()).v());
                v10.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                throw new IllegalArgumentException(kotlin.text.l.Y0(v10.toString()));
            }
        }
        return new p0(str, eVar);
    }

    public static int c(String str, int i10) {
        return C.e(i10, 31, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r10 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(ri.f r8, Bi.d r9, Cj.c r10) {
        /*
            boolean r0 = r10 instanceof ri.C4727b
            if (r0 == 0) goto L13
            r0 = r10
            ri.b r0 = (ri.C4727b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ri.b r0 = new ri.b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f54624l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r10)
            return r10
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            Bi.d r9 = r0.f54623k
            ri.f r8 = r0.f54622j
            kotlin.ResultKt.a(r10)
            goto L82
        L3c:
            kotlin.ResultKt.a(r10)
            dl.p0 r10 = r9.f2047e
            r0.f54622j = r8
            r0.f54623k = r9
            r0.m = r4
            dl.F r2 = ri.i.f54635a
            dl.r0 r2 = new dl.r0
            r2.<init>(r10)
            Aj.k r10 = r8.getCoroutineContext()
            Aj.k r10 = r10.plus(r2)
            dl.F r5 = ri.i.f54635a
            Aj.k r10 = r10.plus(r5)
            Aj.k r5 = r0.getContext()
            dl.o0 r6 = dl.C3059o0.f43021a
            Aj.i r5 = r5.get(r6)
            dl.p0 r5 = (dl.InterfaceC3061p0) r5
            if (r5 != 0) goto L6b
            goto L7f
        L6b:
            M0.G r6 = new M0.G
            r7 = 8
            r6.<init>(r7, r2)
            dl.Y r4 = r5.e(r4, r4, r6)
            M0.G r5 = new M0.G
            r6 = 7
            r5.<init>(r6, r4)
            r2.l(r5)
        L7f:
            if (r10 != r1) goto L82
            goto La5
        L82:
            Aj.k r10 = (Aj.k) r10
            ri.j r2 = new ri.j
            r2.<init>(r10)
            Aj.k r10 = r10.plus(r2)
            com.shakebugs.shake.internal.V r2 = new com.shakebugs.shake.internal.V
            r4 = 20
            r5 = 0
            r2.<init>(r8, r9, r5, r4)
            dl.N r8 = dl.J.e(r8, r10, r2, r3)
            r0.f54622j = r5
            r0.f54623k = r5
            r0.m = r3
            java.lang.Object r8 = r8.g(r0)
            if (r8 != r1) goto La6
        La5:
            return r1
        La6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.AbstractC4630b.d(ri.f, Bi.d, Cj.c):java.lang.Object");
    }

    public static final ul.h e(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.G1(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C5007a c5007a = new C5007a(str);
        function1.invoke(c5007a);
        return new ul.h(str, ul.k.f56473k, c5007a.f56444c.size(), ArraysKt.k0(serialDescriptorArr), c5007a);
    }

    public static final ul.h f(String serialName, P4.y yVar, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        Intrinsics.d(serialName, "serialName");
        if (StringsKt.G1(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.areEqual(yVar, ul.k.f56473k)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C5007a c5007a = new C5007a(serialName);
        function1.invoke(c5007a);
        return new ul.h(serialName, yVar, c5007a.f56444c.size(), ArraysKt.k0(serialDescriptorArr), c5007a);
    }

    public static ul.h g(String serialName, P4.y yVar, SerialDescriptor[] serialDescriptorArr) {
        Intrinsics.d(serialName, "serialName");
        if (StringsKt.G1(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.areEqual(yVar, ul.k.f56473k)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C5007a c5007a = new C5007a(serialName);
        Unit unit = Unit.INSTANCE;
        return new ul.h(serialName, yVar, c5007a.f56444c.size(), ArraysKt.k0(serialDescriptorArr), c5007a);
    }

    public static long h(int i10, int i11, int i12, int i13) {
        int i14 = 262142;
        int min = Math.min(i12, 262142);
        int min2 = i13 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i13, 262142);
        int i15 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i15 >= 8191) {
            if (i15 < 32767) {
                i14 = 65534;
            } else if (i15 < 65535) {
                i14 = 32766;
            } else {
                if (i15 >= 262143) {
                    AbstractC4632d.l(i15);
                    throw new KotlinNothingValueException();
                }
                i14 = 8190;
            }
        }
        return AbstractC4632d.a(Math.min(i14, i10), i11 != Integer.MAX_VALUE ? Math.min(i14, i11) : Integer.MAX_VALUE, min, min2);
    }

    public static long i(int i10, int i11, int i12, int i13) {
        int i14 = 262142;
        int min = Math.min(i10, 262142);
        int min2 = i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i11, 262142);
        int i15 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i15 >= 8191) {
            if (i15 < 32767) {
                i14 = 65534;
            } else if (i15 < 65535) {
                i14 = 32766;
            } else {
                if (i15 >= 262143) {
                    AbstractC4632d.l(i15);
                    throw new KotlinNothingValueException();
                }
                i14 = 8190;
            }
        }
        return AbstractC4632d.a(min, min2, Math.min(i14, i12), i13 != Integer.MAX_VALUE ? Math.min(i14, i13) : Integer.MAX_VALUE);
    }

    public static final InterfaceC4837r j(float f6) {
        C4834o c4834o = C4834o.f54997a;
        return f6 == 1.0f ? c4834o : androidx.compose.ui.graphics.a.c(c4834o, f6, BitmapDescriptorFactory.HUE_RED, null, 524284);
    }
}
