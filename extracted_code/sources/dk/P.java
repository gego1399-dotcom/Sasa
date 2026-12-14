package dk;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class P extends AbstractC3012h {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f42808k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f42809l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public P(ak.InterfaceC1191j r11, bk.InterfaceC1536h r12, boolean r13, int r14, zk.C5435f r15, int r16, Pk.o r17) {
        /*
            r10 = this;
            ak.O r8 = ak.C1171O.f20016c
            r9 = 0
            if (r11 == 0) goto L3e
            if (r12 == 0) goto L38
            if (r14 == 0) goto L32
            if (r15 == 0) goto L2c
            if (r17 == 0) goto L26
            r0 = r10
            r2 = r11
            r3 = r12
            r6 = r13
            r5 = r14
            r4 = r15
            r7 = r16
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 1
            r11.<init>(r12)
            r10.f42808k = r11
            r11 = 0
            r10.f42809l = r11
            return
        L26:
            r11 = 25
            t2(r11)
            throw r9
        L2c:
            r11 = 22
            t2(r11)
            throw r9
        L32:
            r11 = 21
            t2(r11)
            throw r9
        L38:
            r11 = 20
            t2(r11)
            throw r9
        L3e:
            r11 = 19
            t2(r11)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.P.<init>(ak.j, bk.h, boolean, int, zk.f, int, Pk.o):void");
    }

    public static P g3(InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, boolean z5, int i10, C5435f c5435f, int i11, Pk.o oVar) {
        if (interfaceC1191j == null) {
            t2(6);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(7);
            throw null;
        }
        if (i10 == 0) {
            t2(8);
            throw null;
        }
        if (c5435f == null) {
            t2(9);
            throw null;
        }
        if (oVar == null) {
            t2(11);
            throw null;
        }
        if (i10 != 0) {
            return new P(interfaceC1191j, interfaceC1536h, z5, i10, c5435f, i11, oVar);
        }
        t2(14);
        throw null;
    }

    public static P h3(AbstractC3006b abstractC3006b, int i10, C5435f c5435f, int i11, Pk.o oVar) {
        if (i10 == 0) {
            t2(2);
            throw null;
        }
        if (oVar == null) {
            t2(4);
            throw null;
        }
        P g32 = g3(abstractC3006b, C1535g.f23178a, false, i10, c5435f, i11, oVar);
        Qk.F n = Gk.e.e(abstractC3006b).n();
        if (g32.f42809l) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + g32.i3());
        }
        if (!AbstractC0722c.j(n)) {
            g32.f42808k.add(n);
        }
        if (!g32.f42809l) {
            g32.f42809l = true;
            return g32;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + g32.i3());
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "storageManager";
                break;
            case 5:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[0] = "bound";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[2] = "<init>";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[2] = "addUpperBound";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // dk.AbstractC3012h
    public final void e3(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            return;
        }
        t2(27);
        throw null;
    }

    @Override // dk.AbstractC3012h
    public final List f3() {
        if (!this.f42809l) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + i3());
        }
        ArrayList arrayList = this.f42808k;
        if (arrayList != null) {
            return arrayList;
        }
        t2(28);
        throw null;
    }

    public final String i3() {
        return getName() + " declared in " + Ck.f.g(j());
    }
}
