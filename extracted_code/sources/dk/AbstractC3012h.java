package dk;

import Qk.AbstractC0744z;
import ak.C1171O;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1193l;
import bk.InterfaceC1536h;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.List;
import zk.C5435f;

/* renamed from: dk.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3012h extends AbstractC3018n implements InterfaceC1173Q {

    /* renamed from: e, reason: collision with root package name */
    public final int f42832e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f42833f;

    /* renamed from: g, reason: collision with root package name */
    public final int f42834g;

    /* renamed from: h, reason: collision with root package name */
    public final Pk.i f42835h;

    /* renamed from: i, reason: collision with root package name */
    public final Pk.i f42836i;

    /* renamed from: j, reason: collision with root package name */
    public final Pk.l f42837j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3012h(Pk.o oVar, InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, C5435f c5435f, int i10, boolean z5, int i11, C1171O c1171o) {
        super(interfaceC1191j, interfaceC1536h, c5435f, InterfaceC1170N.f20014i0);
        if (oVar == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1191j == null) {
            t2(1);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(2);
            throw null;
        }
        if (c5435f == null) {
            t2(3);
            throw null;
        }
        if (i10 == 0) {
            t2(4);
            throw null;
        }
        if (c1171o == null) {
            t2(6);
            throw null;
        }
        this.f42832e = i10;
        this.f42833f = z5;
        this.f42834g = i11;
        C3009e c3009e = new C3009e(this, oVar, c1171o);
        Pk.l lVar = (Pk.l) oVar;
        this.f42835h = lVar.b(c3009e);
        this.f42836i = lVar.b(new W7.c(this, c5435f, 1));
        this.f42837j = lVar;
    }

    public static /* synthetic */ void t2(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = Param.BOUNDS;
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1173Q
    public final boolean E0() {
        return false;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.i(this, obj);
    }

    @Override // ak.InterfaceC1173Q
    public final boolean R() {
        return this.f42833f;
    }

    @Override // ak.InterfaceC1173Q
    public final int X() {
        int i10 = this.f42832e;
        if (i10 != 0) {
            return i10;
        }
        t2(7);
        throw null;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1188g c3() {
        return this;
    }

    @Override // dk.AbstractC3018n
    public final InterfaceC1192k c3() {
        return this;
    }

    public List d3(List list) {
        if (list == null) {
            t2(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        t2(13);
        throw null;
    }

    public abstract void e3(AbstractC0744z abstractC0744z);

    public abstract List f3();

    @Override // ak.InterfaceC1173Q
    public final int getIndex() {
        return this.f42834g;
    }

    @Override // ak.InterfaceC1173Q
    public final List getUpperBounds() {
        List k10 = ((C3011g) v()).k();
        if (k10 != null) {
            return k10;
        }
        t2(8);
        throw null;
    }

    @Override // ak.InterfaceC1188g
    public final Qk.F m() {
        Qk.F f6 = (Qk.F) this.f42836i.invoke();
        if (f6 != null) {
            return f6;
        }
        t2(10);
        throw null;
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        Qk.Q q5 = (Qk.Q) this.f42835h.invoke();
        if (q5 != null) {
            return q5;
        }
        t2(9);
        throw null;
    }

    @Override // ak.InterfaceC1173Q
    public final Pk.o y0() {
        Pk.l lVar = this.f42837j;
        if (lVar != null) {
            return lVar;
        }
        t2(14);
        throw null;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1173Q c3() {
        return this;
    }
}
