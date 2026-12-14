package e0;

import a1.C1108h;
import androidx.compose.material3.MinimumInteractiveModifier;
import c1.EnumC1547a;
import g0.AbstractC3326a;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43303a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f43304b = 20;

    /* renamed from: c, reason: collision with root package name */
    public static final float f43305c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f43306d;

    static {
        float f6 = 2;
        f43303a = f6;
        f43305c = f6;
        f43306d = f6;
    }

    public static final void a(boolean z5, Function1 function1, InterfaceC4837r interfaceC4837r, boolean z6, F f6, InterfaceC3500o interfaceC3500o, int i10) {
        boolean z10;
        Function0 function0;
        boolean z11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1406741137);
        int i11 = i10 | (c3507s.g(z5) ? 4 : 2) | (c3507s.h(function1) ? 32 : 16) | 3072 | (c3507s.f(f6) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | 196608;
        if ((74899 & i11) == 74898 && c3507s.z()) {
            c3507s.Q();
            z11 = z6;
        } else {
            c3507s.S();
            boolean z12 = true;
            if ((i10 & 1) == 0 || c3507s.x()) {
                z10 = true;
            } else {
                c3507s.Q();
                z10 = true;
                z12 = z6;
            }
            c3507s.q();
            EnumC1547a enumC1547a = z5 ? EnumC1547a.f23252a : EnumC1547a.f23253b;
            c3507s.W(1046936362);
            if (function1 != null) {
                boolean z13 = (i11 & 112) == 32 ? z10 : false;
                if ((i11 & 14) != 4) {
                    z10 = false;
                }
                boolean z14 = z13 | z10;
                Object K5 = c3507s.K();
                if (z14 || K5 == C3498n.f45850a) {
                    K5 = new G(function1, z5);
                    c3507s.g0(K5);
                }
                function0 = (Function0) K5;
            } else {
                function0 = null;
            }
            c3507s.p(false);
            c(enumC1547a, function0, interfaceC4837r, z12, f6, c3507s, i11 & 524160);
            z11 = z12;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H(z5, function1, interfaceC4837r, z11, f6, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(boolean r28, c1.EnumC1547a r29, t0.InterfaceC4837r r30, e0.F r31, h0.InterfaceC3500o r32, int r33) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.M.b(boolean, c1.a, t0.r, e0.F, h0.o, int):void");
    }

    public static final void c(EnumC1547a enumC1547a, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, F f6, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        EnumC1547a enumC1547a2;
        boolean z6;
        F f10;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1608358065);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(enumC1547a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.g(z5) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.f(f6) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.f(null) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && c3507s.z()) {
            c3507s.Q();
            enumC1547a2 = enumC1547a;
            f10 = f6;
            z6 = z5;
        } else {
            c3507s.S();
            if ((i10 & 1) != 0 && !c3507s.x()) {
                c3507s.Q();
            }
            c3507s.q();
            c3507s.W(-97239746);
            InterfaceC4837r interfaceC4837r2 = C4834o.f54997a;
            InterfaceC4837r b7 = function0 != null ? androidx.compose.foundation.selection.b.b(AbstractC3109g1.a(false, AbstractC3326a.f44863a / 2, c3507s, 54, 4), new C1108h(1), enumC1547a, function0, z5) : interfaceC4837r2;
            c3507s.p(false);
            if (function0 != null) {
                h0.P0 p02 = AbstractC3108g0.f43597a;
                interfaceC4837r2 = MinimumInteractiveModifier.f20844a;
            }
            enumC1547a2 = enumC1547a;
            b(z5, enumC1547a2, androidx.compose.foundation.layout.b.e(interfaceC4837r.d(interfaceC4837r2).d(b7), f43303a), f6, c3507s, ((i11 >> 9) & 14) | ((i11 << 3) & 112) | ((i11 >> 3) & 7168));
            z6 = z5;
            f10 = f6;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L(enumC1547a2, function0, interfaceC4837r, z6, f10, i10);
        }
    }
}
