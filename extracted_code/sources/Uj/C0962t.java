package Uj;

import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Uj.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0962t extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0966x f16380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0962t(C0966x c0966x, int i10) {
        super(0);
        this.f16379c = i10;
        this.f16380d = c0966x;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16379c) {
            case 0:
                C0966x c0966x = this.f16380d;
                t0 t0Var = c0966x.m;
                Rj.x[] xVarArr = C0966x.f16392o;
                Rj.x xVar = xVarArr[14];
                Object invoke = t0Var.invoke();
                Intrinsics.c(invoke, "<get-allNonStaticMembers>(...)");
                t0 t0Var2 = c0966x.n;
                Rj.x xVar2 = xVarArr[15];
                Object invoke2 = t0Var2.invoke();
                Intrinsics.c(invoke2, "<get-allStaticMembers>(...)");
                return CollectionsKt.h0((Collection) invoke, (Collection) invoke2);
            case 1:
                C0966x c0966x2 = this.f16380d;
                t0 t0Var3 = c0966x2.f16399i;
                Rj.x[] xVarArr2 = C0966x.f16392o;
                Rj.x xVar3 = xVarArr2[10];
                Object invoke3 = t0Var3.invoke();
                Intrinsics.c(invoke3, "<get-declaredNonStaticMembers>(...)");
                t0 t0Var4 = c0966x2.f16401k;
                Rj.x xVar4 = xVarArr2[12];
                Object invoke4 = t0Var4.invoke();
                Intrinsics.c(invoke4, "<get-inheritedNonStaticMembers>(...)");
                return CollectionsKt.h0((Collection) invoke3, (Collection) invoke4);
            case 2:
                C0966x c0966x3 = this.f16380d;
                t0 t0Var5 = c0966x3.f16400j;
                Rj.x[] xVarArr3 = C0966x.f16392o;
                Rj.x xVar5 = xVarArr3[11];
                Object invoke5 = t0Var5.invoke();
                Intrinsics.c(invoke5, "<get-declaredStaticMembers>(...)");
                t0 t0Var6 = c0966x3.f16402l;
                Rj.x xVar6 = xVarArr3[13];
                Object invoke6 = t0Var6.invoke();
                Intrinsics.c(invoke6, "<get-inheritedStaticMembers>(...)");
                return CollectionsKt.h0((Collection) invoke5, (Collection) invoke6);
            case 3:
                return A0.d(this.f16380d.a());
            case 4:
                C0966x c0966x4 = this.f16380d;
                t0 t0Var7 = c0966x4.f16399i;
                Rj.x[] xVarArr4 = C0966x.f16392o;
                Rj.x xVar7 = xVarArr4[10];
                Object invoke7 = t0Var7.invoke();
                Intrinsics.c(invoke7, "<get-declaredNonStaticMembers>(...)");
                t0 t0Var8 = c0966x4.f16400j;
                Rj.x xVar8 = xVarArr4[11];
                Object invoke8 = t0Var8.invoke();
                Intrinsics.c(invoke8, "<get-declaredStaticMembers>(...)");
                return CollectionsKt.h0((Collection) invoke7, (Collection) invoke8);
            case 5:
                Jk.o L02 = this.f16380d.a().L0();
                Intrinsics.c(L02, "descriptor.unsubstitutedInnerClassesScope");
                Collection D10 = K0.c.D(L02, null, 3);
                ArrayList arrayList = new ArrayList();
                for (Object obj : D10) {
                    if (!Ck.f.m((InterfaceC1191j) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC1191j interfaceC1191j = (InterfaceC1191j) it.next();
                    InterfaceC1186e interfaceC1186e = interfaceC1191j instanceof InterfaceC1186e ? (InterfaceC1186e) interfaceC1191j : null;
                    Class l10 = interfaceC1186e != null ? A0.l(interfaceC1186e) : null;
                    A a2 = l10 != null ? new A(l10) : null;
                    if (a2 != null) {
                        arrayList2.add(a2);
                    }
                }
                return arrayList2;
            default:
                Collection<InterfaceC1186e> T7 = this.f16380d.a().T();
                Intrinsics.c(T7, "descriptor.sealedSubclasses");
                ArrayList arrayList3 = new ArrayList();
                for (InterfaceC1186e interfaceC1186e2 : T7) {
                    Intrinsics.b(interfaceC1186e2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class l11 = A0.l(interfaceC1186e2);
                    A a10 = l11 != null ? new A(l11) : null;
                    if (a10 != null) {
                        arrayList3.add(a10);
                    }
                }
                return arrayList3;
        }
    }
}
