package dk;

import Qk.AbstractC0744z;
import ak.C1195n;
import ak.InterfaceC1167K;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1193l;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class J extends G implements InterfaceC1167K {
    public AbstractC0744z m;
    public final J n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, int i10, C1195n c1195n, boolean z5, boolean z6, boolean z10, int i11, J j10, InterfaceC1170N interfaceC1170N) {
        super(i10, c1195n, interfaceC1168L, interfaceC1536h, C5435f.g("<get-" + interfaceC1168L.getName() + ">"), z5, z6, z10, i11, interfaceC1170N);
        if (interfaceC1536h == null) {
            t2(1);
            throw null;
        }
        if (i10 == 0) {
            t2(2);
            throw null;
        }
        if (c1195n == null) {
            t2(3);
            throw null;
        }
        if (i11 == 0) {
            t2(4);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(5);
            throw null;
        }
        this.n = j10 != null ? j10 : this;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.r(this, obj);
    }

    @Override // dk.AbstractC3018n
    /* renamed from: f3, reason: merged with bridge method [inline-methods] */
    public final J c3() {
        J j10 = this.n;
        if (j10 != null) {
            return j10;
        }
        t2(8);
        throw null;
    }

    public final void g3(AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            abstractC0744z = d3().getType();
        }
        this.m = abstractC0744z;
    }

    @Override // ak.InterfaceC1183b
    public final AbstractC0744z getReturnType() {
        return this.m;
    }

    @Override // ak.InterfaceC1184c, ak.InterfaceC1183b
    public final Collection k() {
        return e3(true);
    }

    @Override // ak.InterfaceC1183b
    public final List o0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        t2(7);
        throw null;
    }
}
