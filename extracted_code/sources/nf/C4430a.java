package nf;

import Aj.j;
import Qk.AbstractC0744z;
import Qk.U;
import Qk.V;
import Qk.c0;
import Y.i;
import ak.InterfaceC1173Q;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3328c;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import kf.C4039b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o2.InterfaceC4477b;
import o7.C4491b;
import ok.C4536a;
import r0.AbstractC4681f;
import r0.C4675A;
import r0.C4677b;
import r0.n;
import r0.z;

/* renamed from: nf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4430a implements c, InterfaceC4477b, gf.d, j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53013a;

    public /* synthetic */ C4430a(int i10) {
        this.f53013a = i10;
    }

    public static final float c(float f6, float[] fArr, float[] fArr2) {
        float f10;
        float f11;
        float f12;
        float f13;
        float abs = Math.abs(f6);
        float signum = Math.signum(f6);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i10 = -(binarySearch + 1);
        int i11 = i10 - 1;
        if (i11 >= fArr.length - 1) {
            float f14 = fArr[fArr.length - 1];
            return f14 == BitmapDescriptorFactory.HUE_RED ? BitmapDescriptorFactory.HUE_RED : (fArr2[fArr.length - 1] / f14) * f6;
        }
        if (i11 == -1) {
            float f15 = fArr[0];
            f12 = fArr2[0];
            f13 = f15;
            f11 = 0.0f;
            f10 = 0.0f;
        } else {
            float f16 = fArr[i11];
            float f17 = fArr[i10];
            f10 = fArr2[i11];
            f11 = f16;
            f12 = fArr2[i10];
            f13 = f17;
        }
        return (((f12 - f10) * Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, f11 == f13 ? 0.0f : (abs - f11) / (f13 - f11)))) + f10) * signum;
    }

    public static C4039b d(int i10, byte[][] bArr) {
        int i11 = i10 * 2;
        int length = bArr[0].length + i11;
        int length2 = bArr.length + i11;
        C4039b c4039b = new C4039b(length, length2);
        int[] iArr = c4039b.f50658d;
        int length3 = iArr.length;
        for (int i12 = 0; i12 < length3; i12++) {
            iArr[i12] = 0;
        }
        int i13 = (length2 - i10) - 1;
        int i14 = 0;
        while (i14 < bArr.length) {
            byte[] bArr2 = bArr[i14];
            for (int i15 = 0; i15 < bArr[0].length; i15++) {
                if (bArr2[i15] == 1) {
                    c4039b.b(i15 + i10, i13);
                }
            }
            i14++;
            i13--;
        }
        return c4039b;
    }

    public static U e(InterfaceC1173Q interfaceC1173Q, C4536a typeAttr, i typeParameterUpperBoundEraser, AbstractC0744z abstractC0744z) {
        Intrinsics.d(typeAttr, "typeAttr");
        Intrinsics.d(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!typeAttr.f53587c) {
            typeAttr = typeAttr.b(1);
        }
        int d7 = AbstractC3328c.d(typeAttr.f53586b);
        if (d7 != 0 && d7 != 1) {
            if (d7 == 2) {
                return new V(1, abstractC0744z);
            }
            throw new NoWhenBranchMatchedException();
        }
        int X10 = interfaceC1173Q.X();
        boolean z5 = true;
        if (X10 != 1) {
            if (X10 == 2) {
                z5 = false;
            } else if (X10 != 3) {
                throw null;
            }
        }
        if (!z5) {
            return new V(1, Gk.e.e(interfaceC1173Q).m());
        }
        List parameters = abstractC0744z.x().getParameters();
        Intrinsics.c(parameters, "erasedUpperBound.constructor.parameters");
        return !parameters.isEmpty() ? new V(3, abstractC0744z) : c0.l(interfaceC1173Q, typeAttr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x01be, code lost:
    
        r12 = (r12 - r14) - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e6, code lost:
    
        r12 = r12 - r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0432 A[LOOP:12: B:211:0x0430->B:212:0x0432, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kf.C4039b f(java.lang.String r26, int r27, java.util.EnumMap r28) {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.C4430a.f(java.lang.String, int, java.util.EnumMap):kf.b");
    }

    public static String i(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int charAt = (sb2.charAt(0) << 18) + ((length >= 2 ? sb2.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb2.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb2.charAt(3) : (char) 0);
        char c2 = (char) ((charAt >> 16) & 255);
        char c4 = (char) ((charAt >> 8) & 255);
        char c10 = (char) (charAt & 255);
        StringBuilder sb3 = new StringBuilder(3);
        sb3.append(c2);
        if (length >= 2) {
            sb3.append(c4);
        }
        if (length >= 3) {
            sb3.append(c10);
        }
        return sb3.toString();
    }

    public static AbstractC4681f j() {
        return (AbstractC4681f) n.f54459b.get();
    }

    public static AbstractC4681f n(AbstractC4681f abstractC4681f) {
        if (abstractC4681f instanceof z) {
            z zVar = (z) abstractC4681f;
            if (zVar.f54508t == p0.h.b()) {
                zVar.f54506r = null;
                return abstractC4681f;
            }
        }
        if (abstractC4681f instanceof C4675A) {
            C4675A c4675a = (C4675A) abstractC4681f;
            if (c4675a.f54428i == p0.h.b()) {
                c4675a.f54427h = null;
                return abstractC4681f;
            }
        }
        AbstractC4681f h6 = n.h(abstractC4681f, null, false);
        h6.j();
        return h6;
    }

    public static Object o(Function0 function0, Function1 function1) {
        AbstractC4681f zVar;
        if (function1 == null) {
            return function0.invoke();
        }
        AbstractC4681f abstractC4681f = (AbstractC4681f) n.f54459b.get();
        if (abstractC4681f instanceof z) {
            z zVar2 = (z) abstractC4681f;
            if (zVar2.f54508t == p0.h.b()) {
                Function1 function12 = zVar2.f54506r;
                Function1 function13 = zVar2.f54507s;
                try {
                    ((z) abstractC4681f).f54506r = n.l(function1, function12, true);
                    ((z) abstractC4681f).f54507s = function13;
                    return function0.invoke();
                } finally {
                    zVar2.f54506r = function12;
                    zVar2.f54507s = function13;
                }
            }
        }
        if (abstractC4681f == null || (abstractC4681f instanceof C4677b)) {
            zVar = new z(abstractC4681f instanceof C4677b ? (C4677b) abstractC4681f : null, function1, null, true, false);
        } else {
            if (function1 == null) {
                return function0.invoke();
            }
            zVar = abstractC4681f.u(function1);
        }
        try {
            AbstractC4681f j10 = zVar.j();
            try {
                Object invoke = function0.invoke();
                AbstractC4681f.q(j10);
                zVar.c();
                return invoke;
            } catch (Throwable th2) {
                AbstractC4681f.q(j10);
                throw th2;
            }
        } catch (Throwable th3) {
            zVar.c();
            throw th3;
        }
    }

    public static V9.e p(L8.a textLabelStyleMapper, L8.a inputFieldStyleMapper, L8.a containerMapper) {
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        Intrinsics.d(inputFieldStyleMapper, "inputFieldStyleMapper");
        Intrinsics.d(containerMapper, "containerMapper");
        return new V9.e(containerMapper, textLabelStyleMapper, inputFieldStyleMapper);
    }

    public static V9.d q(L8.a textLabelMapper, L8.a inputFieldStateMapper) {
        Intrinsics.d(textLabelMapper, "textLabelMapper");
        Intrinsics.d(inputFieldStateMapper, "inputFieldStateMapper");
        return new V9.d(textLabelMapper, inputFieldStateMapper);
    }

    public static void r(AbstractC4681f abstractC4681f, AbstractC4681f abstractC4681f2, Function1 function1) {
        if (abstractC4681f != abstractC4681f2) {
            abstractC4681f2.getClass();
            AbstractC4681f.q(abstractC4681f);
            abstractC4681f2.c();
        } else if (abstractC4681f instanceof z) {
            ((z) abstractC4681f).f54506r = function1;
        } else if (abstractC4681f instanceof C4675A) {
            ((C4675A) abstractC4681f).f54427h = function1;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC4681f).toString());
        }
    }

    public static byte[][] s(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    public static void t(d dVar, StringBuilder sb2) {
        int charAt = (sb2.charAt(1) * '(') + (sb2.charAt(0) * 1600) + sb2.charAt(2) + 1;
        dVar.f53016c.append(new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)}));
        sb2.delete(0, 3);
    }

    @Override // o2.InterfaceC4477b
    public void a() {
    }

    @Override // o2.InterfaceC4477b
    public void b() {
    }

    @Override // o2.InterfaceC4477b
    public void close() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x068b, code lost:
    
        if (r9 != false) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
    
        r6 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03ab A[LOOP:3: B:102:0x03a9->B:103:0x03ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0194 A[LOOP:1: B:67:0x0166->B:75:0x0194, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0283  */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v69 */
    @Override // gf.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kf.C4039b g(java.lang.String r30, int r31, java.util.EnumMap r32) {
        /*
            Method dump skipped, instructions count: 2164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.C4430a.g(java.lang.String, int, java.util.EnumMap):kf.b");
    }

    public int h(char c2, StringBuilder sb2) {
        if (c2 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c2 >= '0' && c2 <= '9') {
            sb2.append((char) (c2 - ','));
            return 1;
        }
        if (c2 >= 'A' && c2 <= 'Z') {
            sb2.append((char) (c2 - '3'));
            return 1;
        }
        if (c2 < ' ') {
            sb2.append((char) 0);
            sb2.append(c2);
            return 2;
        }
        if (c2 >= '!' && c2 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c2 - '!'));
            return 2;
        }
        if (c2 >= ':' && c2 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c2 - '+'));
            return 2;
        }
        if (c2 >= '[' && c2 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c2 - 'E'));
            return 2;
        }
        if (c2 < '`' || c2 > 127) {
            sb2.append("\u0001\u001e");
            return h((char) (c2 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c2 - '`'));
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009e, code lost:
    
        if (r9 <= 2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0056, code lost:
    
        kotlin.jvm.internal.j.P(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0059, code lost:
    
        throw null;
     */
    @Override // nf.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(nf.d r12) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.C4430a.k(nf.d):void");
    }

    public int l() {
        return 1;
    }

    public void m(d dVar, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int length3 = dVar.f53016c.length() + length;
        dVar.c(length3);
        int i10 = dVar.f53019f.f53027b - length3;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                t(dVar, sb2);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
        } else if (i10 == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                t(dVar, sb2);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
            dVar.f53017d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                t(dVar, sb2);
            }
            if (i10 > 0 || dVar.b()) {
                dVar.d((char) 254);
            }
        }
        dVar.f53018e = 0;
    }

    public String toString() {
        switch (this.f53013a) {
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    public C4430a(C4491b c4491b) {
        this.f53013a = 5;
    }
}
