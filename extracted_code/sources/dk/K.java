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
import zk.AbstractC5437h;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class K extends G implements InterfaceC1167K {
    public S m;
    public final K n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, int i10, C1195n c1195n, boolean z5, boolean z6, boolean z10, int i11, K k10, InterfaceC1170N interfaceC1170N) {
        super(i10, c1195n, interfaceC1168L, interfaceC1536h, C5435f.g("<set-" + interfaceC1168L.getName() + ">"), z5, z6, z10, i11, interfaceC1170N);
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
        this.n = k10 != null ? k10 : this;
    }

    public static S f3(K k10, AbstractC0744z abstractC0744z, InterfaceC1536h interfaceC1536h) {
        if (abstractC0744z == null) {
            t2(8);
            throw null;
        }
        if (interfaceC1536h != null) {
            return new S(k10, null, 0, interfaceC1536h, AbstractC5437h.f59224g, abstractC0744z, false, false, false, null, InterfaceC1170N.f20014i0);
        }
        t2(9);
        throw null;
    }

    public static /* synthetic */ void t2(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.m(this, obj);
    }

    @Override // dk.AbstractC3018n
    /* renamed from: g3, reason: merged with bridge method [inline-methods] */
    public final K c3() {
        K k10 = this.n;
        if (k10 != null) {
            return k10;
        }
        t2(13);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public final AbstractC0744z getReturnType() {
        return Gk.e.e(this).v();
    }

    @Override // ak.InterfaceC1184c, ak.InterfaceC1183b
    public final Collection k() {
        return e3(false);
    }

    @Override // ak.InterfaceC1183b
    public final List o0() {
        S s6 = this.m;
        if (s6 == null) {
            throw new IllegalStateException();
        }
        List singletonList = Collections.singletonList(s6);
        if (singletonList != null) {
            return singletonList;
        }
        t2(11);
        throw null;
    }
}
