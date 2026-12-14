package dk;

import Qk.AbstractC0744z;
import Qk.a0;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import zk.C5435f;

/* loaded from: classes4.dex */
public class L extends AbstractC3023t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(InterfaceC1191j interfaceC1191j, L l10, InterfaceC1536h interfaceC1536h, C5435f c5435f, int i10, InterfaceC1170N interfaceC1170N) {
        super(i10, interfaceC1191j, l10, interfaceC1170N, interfaceC1536h, c5435f);
        if (interfaceC1191j == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(1);
            throw null;
        }
        if (c5435f == null) {
            t2(2);
            throw null;
        }
        if (i10 == 0) {
            t2(3);
            throw null;
        }
        if (interfaceC1170N != null) {
        } else {
            t2(4);
            throw null;
        }
    }

    public static L o3(AbstractC3006b abstractC3006b, C5435f c5435f, int i10, InterfaceC1170N interfaceC1170N) {
        if (abstractC3006b == null) {
            t2(5);
            throw null;
        }
        if (c5435f == null) {
            t2(7);
            throw null;
        }
        if (i10 == 0) {
            t2(8);
            throw null;
        }
        if (interfaceC1170N != null) {
            return new L(abstractC3006b, null, C1535g.f23178a, c5435f, i10, interfaceC1170N);
        }
        t2(9);
        throw null;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 13:
            case 18:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // dk.AbstractC3023t
    public AbstractC3023t f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        if (interfaceC1191j == null) {
            t2(25);
            throw null;
        }
        if (i10 == 0) {
            t2(26);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(27);
            throw null;
        }
        L l10 = (L) interfaceC1201t;
        if (c5435f == null) {
            c5435f = getName();
        }
        return new L(interfaceC1191j, l10, interfaceC1536h, c5435f, i10, interfaceC1170N);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public InterfaceC1200s j2() {
        return j3(a0.f13017b);
    }

    @Override // dk.AbstractC3018n
    /* renamed from: p3, reason: merged with bridge method [inline-methods] */
    public final L c3() {
        L l10 = (L) super.c3();
        if (l10 != null) {
            return l10;
        }
        t2(24);
        throw null;
    }

    @Override // dk.AbstractC3023t
    /* renamed from: q3, reason: merged with bridge method [inline-methods] */
    public final L i3(u uVar, u uVar2, List list, List list2, List list3, AbstractC0744z abstractC0744z, int i10, C1195n c1195n) {
        if (list == null) {
            t2(14);
            throw null;
        }
        if (list2 == null) {
            t2(15);
            throw null;
        }
        if (list3 == null) {
            t2(16);
            throw null;
        }
        if (c1195n != null) {
            return r3(uVar, uVar2, list, list2, list3, abstractC0744z, i10, c1195n, null);
        }
        t2(17);
        throw null;
    }

    public L r3(u uVar, u uVar2, List list, List list2, List list3, AbstractC0744z abstractC0744z, int i10, C1195n c1195n, Map map) {
        if (list == null) {
            t2(19);
            throw null;
        }
        if (list2 == null) {
            t2(20);
            throw null;
        }
        if (list3 == null) {
            t2(21);
            throw null;
        }
        if (c1195n == null) {
            t2(22);
            throw null;
        }
        super.i3(uVar, uVar2, list, list2, list3, abstractC0744z, i10, c1195n);
        if (map != null && !map.isEmpty()) {
            this.f42885C = new LinkedHashMap(map);
        }
        return this;
    }
}
