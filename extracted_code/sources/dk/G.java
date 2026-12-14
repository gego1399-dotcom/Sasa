package dk;

import Qk.a0;
import ak.C1195n;
import ak.InterfaceC1167K;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1172P;
import ak.InterfaceC1182a;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1192k;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class G extends AbstractC3018n implements InterfaceC1167K {

    /* renamed from: e, reason: collision with root package name */
    public boolean f42765e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f42766f;

    /* renamed from: g, reason: collision with root package name */
    public final int f42767g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC1168L f42768h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f42769i;

    /* renamed from: j, reason: collision with root package name */
    public final int f42770j;

    /* renamed from: k, reason: collision with root package name */
    public C1195n f42771k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC1201t f42772l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(int i10, C1195n c1195n, InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, C5435f c5435f, boolean z5, boolean z6, boolean z10, int i11, InterfaceC1170N interfaceC1170N) {
        super(interfaceC1168L.j(), interfaceC1536h, c5435f, interfaceC1170N);
        if (i10 == 0) {
            t2(0);
            throw null;
        }
        if (c1195n == null) {
            t2(1);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(3);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(5);
            throw null;
        }
        this.f42772l = null;
        this.f42767g = i10;
        this.f42771k = c1195n;
        this.f42768h = interfaceC1168L;
        this.f42765e = z5;
        this.f42766f = z6;
        this.f42769i = z10;
        this.f42770j = i11;
    }

    public static /* synthetic */ void t2(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(format);
            case 7:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1183b
    public final u A0() {
        return d3().A0();
    }

    @Override // ak.InterfaceC1184c
    public final InterfaceC1184c I1(InterfaceC1186e interfaceC1186e, int i10, C1195n c1195n) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // ak.InterfaceC1201t
    public final InterfaceC1201t L1() {
        return this.f42772l;
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final List U1() {
        List U12 = d3().U1();
        if (U12 != null) {
            return U12;
        }
        t2(14);
        throw null;
    }

    @Override // ak.InterfaceC1201t
    public final boolean b2() {
        return false;
    }

    @Override // ak.InterfaceC1201t, ak.InterfaceC1172P
    public final InterfaceC1201t c(a0 a0Var) {
        if (a0Var != null) {
            return this;
        }
        t2(7);
        throw null;
    }

    @Override // ak.InterfaceC1184c
    public final void d2(Collection collection) {
        if (collection != null) {
            return;
        }
        t2(16);
        throw null;
    }

    public final InterfaceC1168L d3() {
        InterfaceC1168L interfaceC1168L = this.f42768h;
        if (interfaceC1168L != null) {
            return interfaceC1168L;
        }
        t2(13);
        throw null;
    }

    public final ArrayList e3(boolean z5) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC1168L interfaceC1168L : d3().k()) {
            InterfaceC1172P g8 = z5 ? interfaceC1168L.g() : interfaceC1168L.h();
            if (g8 != null) {
                arrayList.add(g8);
            }
        }
        return arrayList;
    }

    @Override // ak.InterfaceC1201t
    public final boolean g0() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        t2(9);
        throw null;
    }

    @Override // ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = this.f42771k;
        if (c1195n != null) {
            return c1195n;
        }
        t2(11);
        throw null;
    }

    @Override // ak.InterfaceC1201t
    public final boolean h2() {
        return false;
    }

    @Override // ak.InterfaceC1205x
    public final boolean isExternal() {
        return this.f42766f;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isInfix() {
        return false;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isInline() {
        return this.f42769i;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isOperator() {
        return false;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isSuspend() {
        return false;
    }

    @Override // ak.InterfaceC1184c
    public final int l() {
        int i10 = this.f42770j;
        if (i10 != 0) {
            return i10;
        }
        t2(6);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public final boolean l1() {
        return false;
    }

    @Override // ak.InterfaceC1205x
    public final int p() {
        int i10 = this.f42767g;
        if (i10 != 0) {
            return i10;
        }
        t2(10);
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final Object w1(InterfaceC1182a interfaceC1182a) {
        return null;
    }

    @Override // ak.InterfaceC1183b
    public final u x0() {
        return d3().x0();
    }

    @Override // ak.InterfaceC1172P
    public final /* bridge */ /* synthetic */ InterfaceC1192k c(a0 a0Var) {
        c(a0Var);
        return this;
    }
}
