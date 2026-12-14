package com.deliveryhero.perseus;

import B5.A;
import D.C0230c;
import Rh.C;
import Rj.InterfaceC0848d;
import S0.AbstractC0882q;
import V2.r;
import android.content.Context;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.lifecycle.g0;
import b9.C1483C;
import b9.EnumC1484D;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.actions.UriAction;
import com.braze.ui.contentcards.ContentCardsFragment;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.wallet.WalletComponent;
import com.checkout.components.wallet.ui.WalletComponentViewRenderer;
import com.deliveryhero.perseus.constants.InfrastructureType;
import com.huawei.hms.adapter.internal.AvailableCode;
import d0.C2816a;
import d0.C2817b;
import d9.AbstractC2869a;
import dc.C2914i0;
import dl.C3056n;
import dl.E0;
import dl.InterfaceC3054m;
import dl.J;
import e.n;
import gl.l0;
import h0.C3505q0;
import h0.EnumC3499n0;
import h0.H0;
import h0.InterfaceC3475b0;
import h7.C3553a;
import i9.C3709d;
import i9.C3710e;
import ie.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import k9.j;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.m;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlinx.serialization.descriptors.SerialDescriptor;
import n1.C4337b;
import n8.C4345a;
import oi.C4528d;
import q0.C4619b;
import q0.C4626i;
import q0.InterfaceC4627j;
import q1.AbstractC4630b;
import r0.s;
import r0.t;
import sl.C4818d;
import ul.C5008b;
import ul.h;
import y.C5253K;
import z0.C5367e;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26707b;

    public /* synthetic */ e(int i10, Object obj) {
        this.f26706a = i10;
        this.f26707b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean updateAsync$lambda$0$12;
        InterfaceC3054m w6;
        String appendBridgeJavascript$lambda$3;
        EnumC1484D enumC1484D;
        Object obj;
        Object value;
        WalletComponentViewRenderer a2;
        String actionViewIntent$lambda$8;
        String contentCardsUpdate$lambda$10;
        m mVar;
        t tVar;
        t tVar2;
        boolean z5;
        t tVar3;
        int i10;
        boolean z6 = true;
        int i11 = 0;
        switch (this.f26706a) {
            case 0:
                updateAsync$lambda$0$12 = Perseus.updateAsync$lambda$0$12((InfrastructureType) this.f26707b);
                return Boolean.valueOf(updateAsync$lambda$0$12);
            case 1:
                ((H0) ((C2816a) this.f26707b).f41546j).setValue(Boolean.valueOf(!((Boolean) ((H0) r0).getValue()).booleanValue()));
                return Unit.INSTANCE;
            case 2:
                AbstractC0882q.i((C2817b) this.f26707b);
                return Unit.INSTANCE;
            case 3:
                ((n) this.f26707b).reportFullyDrawn();
                return Unit.INSTANCE;
            case 4:
                return com.braze.triggers.actions.f.a((com.braze.triggers.actions.f) this.f26707b);
            case 5:
                return com.braze.triggers.managers.a.a((File[]) this.f26707b);
            case 6:
                return (String) ((Y9.b) this.f26707b).f18689a.getValue();
            case 7:
                C3505q0 c3505q0 = (C3505q0) this.f26707b;
                synchronized (c3505q0.f45882b) {
                    w6 = c3505q0.w();
                    if (((EnumC3499n0) c3505q0.f45898t.getValue()).compareTo(EnumC3499n0.f45852b) <= 0) {
                        throw k.a("Recomposer shutdown; frame clock awaiter will never resume", c3505q0.f45884d);
                    }
                }
                if (w6 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    ((C3056n) w6).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                }
                return Unit.INSTANCE;
            case 8:
                ((C3553a) this.f26707b).c("");
                return Unit.INSTANCE;
            case 9:
                return ((r) this.f26707b).d(":memory:");
            case 10:
                appendBridgeJavascript$lambda$3 = BrazeWebViewClient.appendBridgeJavascript$lambda$3((BrazeWebViewClient) this.f26707b);
                return appendBridgeJavascript$lambda$3;
            case 11:
                C3710e c3710e = (C3710e) this.f26707b;
                T8.a aVar = c3710e.f47005A;
                Object value2 = aVar.f15672d.f45566a.getValue();
                Continuation continuation = null;
                if (((String) value2).length() <= 0) {
                    value2 = null;
                }
                String str = (String) value2;
                if (str != null && (enumC1484D = (EnumC1484D) c3710e.f47014y.f15678d.f45566a.getValue()) != null) {
                    Iterator it = ((Iterable) aVar.f15674f.f45566a.getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((C1483C) obj).f22885b == enumC1484D) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    C1483C c1483c = (C1483C) obj;
                    if (c1483c != null) {
                        int i12 = c1483c.f22884a;
                        l0 l0Var = c3710e.f47013I;
                        do {
                            value = l0Var.getValue();
                        } while (!l0Var.h(value, Z8.d.a((Z8.d) value, AbstractC2869a.f41850a, true, null, 0, 8)));
                        E0 e02 = c3710e.f47012H;
                        if (e02 != null) {
                            e02.b(null);
                        }
                        c3710e.f47012H = J.x(g0.e(c3710e), null, null, new C3709d(c3710e, i12, str, continuation, 1), 3);
                    }
                }
                return Unit.INSTANCE;
            case 12:
                a2 = WalletComponent.a((WalletComponent) this.f26707b);
                return a2;
            case 13:
                actionViewIntent$lambda$8 = UriAction.getActionViewIntent$lambda$8((ResolveInfo) this.f26707b);
                return actionViewIntent$lambda$8;
            case 14:
                A a10 = ((j) this.f26707b).f50599s;
                if (a10 != null) {
                    a10.invoke();
                }
                return Unit.INSTANCE;
            case 15:
                return kotlin.jvm.internal.A.g((Object[]) this.f26707b);
            case 16:
                return ((Iterable) this.f26707b).iterator();
            case 17:
                Context context = (Context) this.f26707b;
                Intrinsics.d(context, "context");
                n nVar = context instanceof n ? (n) context : null;
                if (nVar != null) {
                    nVar.finish();
                }
                return Unit.INSTANCE;
            case 18:
                C4337b c4337b = (C4337b) this.f26707b;
                InterfaceC3475b0 interfaceC3475b0 = c4337b.f52138c;
                if (((C5367e) ((H0) interfaceC3475b0).getValue()).f58672a == 9205357640488583168L || C5367e.e(((C5367e) ((H0) interfaceC3475b0).getValue()).f58672a)) {
                    return null;
                }
                return c4337b.f52136a.b(((C5367e) ((H0) interfaceC3475b0).getValue()).f58672a);
            case 19:
                C4345a c4345a = (C4345a) this.f26707b;
                return new n8.k(c4345a.f52173a, new C0230c(1, c4345a, C4345a.class, "handleMethodSelected", "handleMethodSelected$core_standardRelease(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;)V", 0, 10), c4345a);
            case 20:
                contentCardsUpdate$lambda$10 = ContentCardsFragment.contentCardsUpdate$lambda$10((ContentCardsUpdatedEvent) this.f26707b);
                return contentCardsUpdate$lambda$10;
            case 21:
                ((SavedCardRowItem) this.f26707b).getOnClick().invoke();
                return Unit.INSTANCE;
            case 22:
                pm.a aVar2 = (pm.a) this.f26707b;
                A8.a aVar3 = aVar2.f54063b;
                ((i) aVar3.f691c).l("|- (-) Scope - id:'_root_'");
                LinkedHashSet linkedHashSet = aVar2.f54064c;
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw C.h(it2);
                }
                linkedHashSet.clear();
                aVar2.f54066e = true;
                ThreadLocal threadLocal = aVar2.f54065d;
                if (threadLocal != null && (mVar = (m) threadLocal.get()) != null) {
                    mVar.clear();
                }
                aVar2.f54065d = null;
                nm.a aVar4 = (nm.a) aVar3.f693e;
                aVar4.getClass();
                C2914i0 c2914i0 = (C2914i0) aVar4.f53312a.f694f;
                c2914i0.getClass();
                im.b[] bVarArr = (im.b[]) ((ConcurrentHashMap) c2914i0.f42130b).values().toArray(new im.b[0]);
                ArrayList arrayList = new ArrayList();
                for (im.b bVar : bVarArr) {
                }
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw C.h(it3);
                }
                aVar4.f53314c.remove("_root_");
                return Unit.INSTANCE;
            case 23:
                C4619b c4619b = (C4619b) this.f26707b;
                InterfaceC4627j interfaceC4627j = c4619b.f54222a;
                Object obj2 = c4619b.f54225d;
                if (obj2 != null) {
                    return interfaceC4627j.d(c4619b, obj2);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case com.oppwa.mobile.connect.BuildConfig.MIN_SDK_VERSION /* 24 */:
                C4626i c4626i = (C4626i) this.f26707b;
                Bundle f6 = A2.k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
                c4626i.f54239b.c(f6);
                if (f6.isEmpty()) {
                    return null;
                }
                return f6;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                q9.m mVar2 = (q9.m) this.f26707b;
                mVar2.setEnabled(false);
                mVar2.remove();
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                q9.n nVar2 = (q9.n) this.f26707b;
                nVar2.f54346c.invoke(nVar2.f54347d.b("dismissed", "renderer_gone"));
                nVar2.c();
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                t tVar4 = (t) this.f26707b;
                while (true) {
                    synchronized (tVar4.f54489g) {
                        try {
                            if (tVar4.f54485c) {
                                tVar = tVar4;
                            } else {
                                tVar4.f54485c = z6;
                                try {
                                    j0.e eVar = tVar4.f54488f;
                                    Object[] objArr = eVar.f49735a;
                                    int i13 = eVar.f49737c;
                                    int i14 = i11 == true ? 1 : 0;
                                    while (i14 < i13) {
                                        try {
                                            s sVar = (s) objArr[i14];
                                            C5253K c5253k = sVar.f54477g;
                                            Function1 function1 = sVar.f54471a;
                                            Object[] objArr2 = c5253k.f57877b;
                                            long[] jArr = c5253k.f57876a;
                                            int length = jArr.length - 2;
                                            if (length >= 0) {
                                                int i15 = i11 == true ? 1 : 0;
                                                while (true) {
                                                    long j10 = jArr[i15];
                                                    tVar3 = tVar4;
                                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i16 = 8;
                                                        int i17 = 8 - ((~(i15 - length)) >>> 31);
                                                        while (i11 < i17) {
                                                            if ((j10 & 255) < 128) {
                                                                i10 = i16;
                                                                try {
                                                                    function1.invoke(objArr2[(i15 << 3) + i11]);
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    tVar2 = tVar3;
                                                                    z5 = false;
                                                                    tVar2.f54485c = z5;
                                                                    throw th;
                                                                }
                                                            } else {
                                                                i10 = i16;
                                                            }
                                                            j10 >>= i10;
                                                            i11++;
                                                            i16 = i10;
                                                        }
                                                        if (i17 != i16) {
                                                        }
                                                    }
                                                    if (i15 != length) {
                                                        i15++;
                                                        tVar4 = tVar3;
                                                        i11 = 0;
                                                    }
                                                }
                                            } else {
                                                tVar3 = tVar4;
                                            }
                                            c5253k.b();
                                            i14++;
                                            tVar4 = tVar3;
                                            i11 = 0;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            tVar3 = tVar4;
                                        }
                                    }
                                    tVar = tVar4;
                                    tVar.f54485c = i11 == true ? 1 : 0;
                                } catch (Throwable th4) {
                                    th = th4;
                                    tVar2 = tVar4;
                                    z5 = i11 == true ? 1 : 0;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (!tVar.c()) {
                        return Unit.INSTANCE;
                    }
                    tVar4 = tVar;
                    z6 = true;
                    i11 = 0;
                }
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return ((Ii.d) ((Ii.e) this.f26707b)).e();
            default:
                C4818d c4818d = (C4818d) this.f26707b;
                h f10 = AbstractC4630b.f("kotlinx.serialization.Polymorphic", ul.c.f56452k, new SerialDescriptor[0], new C4528d(6, c4818d));
                InterfaceC0848d context2 = c4818d.f54951a;
                Intrinsics.d(context2, "context");
                return new C5008b(f10, context2);
        }
    }
}
