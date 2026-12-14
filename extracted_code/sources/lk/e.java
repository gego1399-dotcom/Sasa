package lk;

import Ck.n;
import Qk.AbstractC0744z;
import Qk.a0;
import Wk.C1045f;
import Wk.InterfaceC1044e;
import Wk.k;
import Wk.v;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1182a;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dk.AbstractC3023t;
import dk.C3022s;
import dk.L;
import dk.u;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import mk.C4329c;
import za.i;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class e extends L implements InterfaceC4171a {

    /* renamed from: F, reason: collision with root package name */
    public static final Fk.a f51528F = new Fk.a();

    /* renamed from: G, reason: collision with root package name */
    public static final Fk.a f51529G = new Fk.a();

    /* renamed from: D, reason: collision with root package name */
    public int f51530D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f51531E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC1191j interfaceC1191j, L l10, InterfaceC1536h interfaceC1536h, C5435f c5435f, int i10, InterfaceC1170N interfaceC1170N, boolean z5) {
        super(interfaceC1191j, l10, interfaceC1536h, c5435f, i10, interfaceC1170N);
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
        this.f51530D = 0;
        this.f51531E = z5;
    }

    public static e s3(InterfaceC1191j interfaceC1191j, C4329c c4329c, C5435f c5435f, fk.g gVar, boolean z5) {
        if (interfaceC1191j == null) {
            t2(5);
            throw null;
        }
        if (c5435f != null) {
            return new e(interfaceC1191j, null, c4329c, c5435f, 1, gVar, z5);
        }
        t2(7);
        throw null;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // lk.InterfaceC4171a
    public final InterfaceC4171a K0(AbstractC0744z abstractC0744z, ArrayList arrayList, AbstractC0744z abstractC0744z2, Pair pair) {
        if (abstractC0744z2 == null) {
            t2(20);
            throw null;
        }
        ArrayList m = i.m(arrayList, o0(), this);
        u k10 = abstractC0744z == null ? null : n.k(this, abstractC0744z, C1535g.f23178a);
        C3022s j32 = j3(a0.f13017b);
        j32.f42868g = m;
        j32.f42872k = abstractC0744z2;
        j32.f42870i = k10;
        j32.f42875p = true;
        j32.f42874o = true;
        e eVar = (e) j32.f42882x.g3(j32);
        if (pair != null) {
            eVar.k3((InterfaceC1182a) pair.getFirst(), pair.getSecond());
        }
        if (eVar != null) {
            return eVar;
        }
        t2(21);
        throw null;
    }

    @Override // dk.L, dk.AbstractC3023t
    public final AbstractC3023t f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        if (interfaceC1191j == null) {
            t2(14);
            throw null;
        }
        if (i10 == 0) {
            t2(15);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(16);
            throw null;
        }
        L l10 = (L) interfaceC1201t;
        if (c5435f == null) {
            c5435f = getName();
        }
        e eVar = new e(interfaceC1191j, l10, interfaceC1536h, c5435f, i10, interfaceC1170N, this.f51531E);
        int i11 = this.f51530D;
        boolean z5 = false;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw null;
                    }
                }
            }
            z5 = true;
        }
        eVar.t3(z5, AbstractC3533l.f(i11));
        return eVar;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1183b
    public final boolean l1() {
        return AbstractC3533l.f(this.f51530D);
    }

    @Override // dk.L
    public final L r3(u uVar, u uVar2, List list, List list2, List list3, AbstractC0744z abstractC0744z, int i10, C1195n c1195n, Map map) {
        C1045f c1045f;
        if (list == null) {
            t2(9);
            throw null;
        }
        if (list2 == null) {
            t2(10);
            throw null;
        }
        if (list3 == null) {
            t2(11);
            throw null;
        }
        if (c1195n == null) {
            t2(12);
            throw null;
        }
        super.r3(uVar, uVar2, list, list2, list3, abstractC0744z, i10, c1195n, map);
        for (k kVar : v.f18076c) {
            Regex regex = kVar.f18057b;
            C5435f c5435f = kVar.f18056a;
            if (c5435f == null || Intrinsics.areEqual(getName(), c5435f)) {
                if (regex != null) {
                    String b7 = getName().b();
                    Intrinsics.c(b7, "functionDescriptor.name.asString()");
                    if (!regex.c(b7)) {
                        continue;
                    }
                }
                Collection collection = kVar.f18058c;
                if (collection == null || collection.contains(getName())) {
                    InterfaceC1044e[] interfaceC1044eArr = kVar.f18060e;
                    int length = interfaceC1044eArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            c1045f = ((String) kVar.f18059d.invoke(this)) != null ? new C1045f(false) : C1045f.f18051c;
                        } else {
                            if (interfaceC1044eArr[i11].a(this) != null) {
                                c1045f = new C1045f(false);
                                break;
                            }
                            i11++;
                        }
                    }
                    this.m = c1045f.f18052a;
                    return this;
                }
            }
        }
        c1045f = C1045f.f18050b;
        this.m = c1045f.f18052a;
        return this;
    }

    public final void t3(boolean z5, boolean z6) {
        this.f51530D = z5 ? z6 ? 4 : 2 : z6 ? 3 : 1;
    }
}
