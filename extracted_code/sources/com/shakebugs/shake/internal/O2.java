package com.shakebugs.shake.internal;

import Gl.C0416m;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import b9.C1483C;
import b9.EnumC1484D;
import com.checkout.address.ui.edit.AddressEditActivity;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.AbstractC3066s0;
import f9.C3285e;
import io.ktor.utils.io.C3790m;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m9.C4217c;
import r9.C4712j;
import u9.EnumC4914a;
import z9.C5407d;
import z9.InterfaceC5406c;

/* loaded from: classes4.dex */
public final /* synthetic */ class O2 extends kotlin.jvm.internal.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O2(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f40176a = i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        String str;
        Object value2;
        Object value3;
        int i10 = 0;
        int i11 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.f40176a) {
            case 0:
                x5 p02 = (x5) obj;
                Intrinsics.d(p02, "p0");
                ((y4) this.receiver).a(p02);
                return Unit.INSTANCE;
            case 1:
                ((y4) this.receiver).b(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            case 2:
                ((y4) this.receiver).c(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            case 3:
                ((y4) this.receiver).a(((Number) obj).longValue());
                return Unit.INSTANCE;
            case 4:
                String p03 = (String) obj;
                Intrinsics.d(p03, "p0");
                ((z2) this.receiver).a(p03);
                return Unit.INSTANCE;
            case 5:
                ((z4) this.receiver).a(((Number) obj).intValue());
                return Unit.INSTANCE;
            case 6:
                ((z4) this.receiver).d(((Number) obj).intValue());
                return Unit.INSTANCE;
            case 7:
                ((z4) this.receiver).b(((Number) obj).intValue());
                return Unit.INSTANCE;
            case 8:
                ((z4) this.receiver).c(((Number) obj).intValue());
                return Unit.INSTANCE;
            case 9:
                return Boolean.valueOf(ra.a((CharSequence) obj));
            case 10:
                ((AbstractC3066s0) this.receiver).k((Throwable) obj);
                return Unit.INSTANCE;
            case 11:
                C1483C p04 = (C1483C) obj;
                Intrinsics.d(p04, "p0");
                C3285e c3285e = (C3285e) this.receiver;
                c3285e.getClass();
                T8.b bVar = c3285e.f44637A;
                EnumC1484D enumC1484D = p04.f22885b;
                gl.l0 l0Var = bVar.f15677c;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, enumC1484D));
                gl.l0 l0Var2 = c3285e.f44638B;
                l0Var2.j(null, Z8.c.a((Z8.c) l0Var2.getValue(), true));
                dl.E0 e02 = c3285e.f44639C;
                if (e02 != null) {
                    e02.b(null);
                }
                c3285e.f44639C = dl.J.x(androidx.lifecycle.g0.e(c3285e), null, null, new V(c3285e, p04, objArr == true ? 1 : 0, 8), 3);
                return Unit.INSTANCE;
            case 12:
                return ((C3790m) ((io.ktor.utils.io.G) this.receiver)).i((Continuation) obj);
            case 13:
                StoredCardInstrument p05 = (StoredCardInstrument) obj;
                Intrinsics.d(p05, "p0");
                k9.j jVar = (k9.j) this.receiver;
                C4217c c4217c = (C4217c) jVar.f50594l.get(p05);
                return c4217c == null ? jVar.f50588f.a(p05) : c4217c;
            case 14:
                StoredCardInstrument p06 = (StoredCardInstrument) obj;
                Intrinsics.d(p06, "p0");
                k9.j jVar2 = (k9.j) this.receiver;
                C4217c c4217c2 = (C4217c) jVar2.f50594l.get(p06);
                return c4217c2 == null ? jVar2.f50588f.a(p06) : c4217c2;
            case 15:
                StoredCardInstrument p07 = (StoredCardInstrument) obj;
                Intrinsics.d(p07, "p0");
                return k9.j.d((k9.j) this.receiver, p07);
            case 16:
                StoredCardInstrument p08 = (StoredCardInstrument) obj;
                Intrinsics.d(p08, "p0");
                return k9.j.d((k9.j) this.receiver, p08);
            case 17:
                AddressEditActivity addressEditActivity = (AddressEditActivity) this.receiver;
                int i12 = AddressEditActivity.f25637v;
                addressEditActivity.getClass();
                Intent intent = new Intent();
                intent.putExtra("EXTRA_KEY_CONTACT_DATA", (ContactData) obj);
                addressEditActivity.setResult(-1, intent);
                addressEditActivity.finish();
                return Unit.INSTANCE;
            case 18:
                String p09 = (String) obj;
                Intrinsics.d(p09, "p0");
                ((I7.a) this.receiver).B(p09);
                return Unit.INSTANCE;
            case 19:
                CardScheme p010 = (CardScheme) obj;
                Intrinsics.d(p010, "p0");
                I7.a aVar = (I7.a) this.receiver;
                aVar.getClass();
                gl.l0 l0Var3 = aVar.f7580I.f11193g;
                l0Var3.getClass();
                l0Var3.j(null, p010);
                return Unit.INSTANCE;
            case 20:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                gl.l0 l0Var4 = ((N7.f) this.receiver).f10590z.f11205v;
                l0Var4.getClass();
                l0Var4.j(null, bool);
                return Unit.INSTANCE;
            case 21:
                int intValue = ((Number) obj).intValue();
                C4712j c4712j = (C4712j) this.receiver;
                if (intValue == 2) {
                    c4712j.f54558g = true;
                } else if (intValue != 3) {
                    c4712j.getClass();
                } else {
                    c4712j.f54557f = true;
                }
                return Unit.INSTANCE;
            case 22:
                int intValue2 = ((Number) obj).intValue();
                C4712j c4712j2 = (C4712j) this.receiver;
                if (intValue2 == 2) {
                    c4712j2.f54558g = true;
                } else if (intValue2 != 3) {
                    c4712j2.getClass();
                } else {
                    c4712j2.f54557f = true;
                }
                return Unit.INSTANCE;
            case 23:
                EnumC4914a p011 = (EnumC4914a) obj;
                Intrinsics.d(p011, "p0");
                q9.n nVar = (q9.n) this.receiver;
                if (!nVar.f54350g.getAndSet(true)) {
                    u9.d dVar = nVar.f54347d;
                    int i13 = q9.l.f54341a[p011.ordinal()];
                    if (i13 == 1) {
                        str = "host_activity_recreated";
                    } else if (i13 == 2) {
                        str = "host_activity_finished";
                    } else {
                        if (i13 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "host_activity_destroyed";
                    }
                    String b7 = dVar.b("dismissed", str);
                    nVar.c();
                    new Handler(Looper.getMainLooper()).post(new q9.j(0, nVar, b7));
                }
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ui.L l10 = (ui.L) obj;
                C3.h hVar = ((si.c) this.receiver).f54898d;
                hVar.getClass();
                Gl.z a2 = ((Gl.A) si.c.f54897i.getValue()).a();
                a2.f6008a = new C0416m();
                ((mi.K0) hVar.f2541c).invoke(a2);
                if (l10 != null) {
                    Long l11 = l10.f55872b;
                    if (l11 != null) {
                        long longValue = l11.longValue();
                        Am.b bVar2 = ui.N.f55875a;
                        if (longValue == Long.MAX_VALUE) {
                            longValue = 0;
                        }
                        a2.b(longValue, TimeUnit.MILLISECONDS);
                    }
                    Long l12 = l10.f55873c;
                    if (l12 != null) {
                        long longValue2 = l12.longValue();
                        Am.b bVar3 = ui.N.f55875a;
                        long j10 = longValue2 == Long.MAX_VALUE ? 0L : longValue2;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        a2.d(j10, timeUnit);
                        a2.e(longValue2 != Long.MAX_VALUE ? longValue2 : 0L, timeUnit);
                    }
                }
                return new Gl.A(a2);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                PrimitiveStateFlowRepository primitiveStateFlowRepository = ((R9.q) this.receiver).f13905I;
                F9.i iVar = (F9.i) primitiveStateFlowRepository.getFlow().getValue();
                primitiveStateFlowRepository.update((PrimitiveStateFlowRepository) (iVar != null ? F9.i.a(iVar, null, null, booleanValue, null, 1983) : null));
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                gl.l0 l0Var5 = ((J9.t) this.receiver).f8390z.f8410g;
                do {
                    value2 = l0Var5.getValue();
                } while (!l0Var5.h(value2, J9.u.a((J9.u) value2, booleanValue2, null, 32766)));
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                String p012 = (String) obj;
                Intrinsics.d(p012, "p0");
                J9.t tVar = (J9.t) this.receiver;
                tVar.getClass();
                J9.v vVar = tVar.f8390z;
                vVar.getClass();
                Y9.a aVar2 = ((J9.u) vVar.f8410g.getValue()).f8393c.f17818a;
                J9.v.b(aVar2);
                aVar2.f18687a.f18689a.setValue(p012);
                dl.E0 e03 = tVar.f8388B;
                if (e03 != null) {
                    e03.b(null);
                }
                tVar.f8388B = dl.J.x(androidx.lifecycle.g0.e(tVar), tVar.f8387A, null, new v9.y((Object) tVar, (Object) p012, (Continuation) (objArr2 == true ? 1 : 0), i10), 2);
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                String p013 = (String) obj;
                Intrinsics.d(p013, "p0");
                J9.t tVar2 = (J9.t) this.receiver;
                tVar2.getClass();
                J9.v vVar2 = tVar2.f8390z;
                vVar2.getClass();
                Y9.a aVar3 = ((J9.u) vVar2.f8410g.getValue()).f8394d.f17818a;
                J9.v.b(aVar3);
                aVar3.f18687a.f18689a.setValue(p013);
                return Unit.INSTANCE;
            default:
                HintItem p014 = (HintItem) obj;
                Intrinsics.d(p014, "p0");
                x9.e eVar = (x9.e) this.receiver;
                eVar.getClass();
                InterfaceC5406c interfaceC5406c = eVar.f57494A;
                HintType type = p014.getType();
                gl.l0 l0Var6 = ((C5407d) interfaceC5406c).f59073c;
                do {
                    value3 = l0Var6.getValue();
                } while (!l0Var6.h(value3, type));
                gl.l0 l0Var7 = eVar.f57496C;
                l0Var7.j(null, G9.e.a((G9.e) l0Var7.getValue(), true));
                dl.E0 e04 = eVar.f57498E;
                if (e04 != null) {
                    e04.b(null);
                }
                eVar.f57498E = dl.J.x(androidx.lifecycle.g0.e(eVar), null, null, new v9.y((Object) eVar, (Object) p014, (Continuation) (objArr3 == true ? 1 : 0), i11), 3);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O2(AbstractC3066s0 abstractC3066s0) {
        super(1, 0, AbstractC3066s0.class, abstractC3066s0, "invoke", "invoke(Ljava/lang/Throwable;)V");
        this.f40176a = 10;
    }
}
