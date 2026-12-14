package B;

import D.C0243p;
import P.C0662f0;
import S0.AbstractC0882q;
import T0.C0892a0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import b9.EnumC1486F;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.managers.d1;
import com.braze.managers.h1;
import com.braze.models.Banner;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.rememberme.model.PaymentMethod;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.actions.ShakeHomeAction;
import d1.AbstractC2842m;
import d1.C2834e;
import d1.C2836g;
import d1.C2841l;
import h0.InterfaceC3475b0;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import oi.C4526b;
import oi.C4529e;
import org.json.JSONArray;
import q0.InterfaceC4620c;
import q0.InterfaceC4623f;
import s7.C4788e;

/* renamed from: B.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0132e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1166b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1167c;

    public /* synthetic */ C0132e(int i10, Object obj, Object obj2) {
        this.f1165a = i10;
        this.f1166b = obj;
        this.f1167c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int D12;
        int s12;
        String shouldSkipCaching$lambda$7$lambda$6;
        String bitmapFromCache$lambda$13$lambda$12;
        C2836g c2836g;
        Object value;
        switch (this.f1165a) {
            case 0:
                ((fl.m) this.f1166b).n(this.f1167c);
                return Unit.INSTANCE;
            case 1:
                C0243p c0243p = (C0243p) this.f1166b;
                S0.M m = (S0.M) this.f1167c;
                c0243p.u = c0243p.f2974p.a(m.f14674a.d(), m.getLayoutDirection(), m);
                return Unit.INSTANCE;
            case 2:
                ((Ref.ObjectRef) this.f1166b).f50892a = AbstractC0882q.e((D.K) this.f1167c, Q0.Z.f12593a);
                return Unit.INSTANCE;
            case 3:
                Dg.e eVar = (Dg.e) this.f1166b;
                ShakeHomeAction shakeHomeAction = (ShakeHomeAction) this.f1167c;
                MethodChannel methodChannel = eVar.f3559c;
                if (methodChannel != null) {
                    methodChannel.a("onHomeActionTap", shakeHomeAction.getTitleValue(), null);
                    return Unit.INSTANCE;
                }
                Intrinsics.k("channel");
                throw null;
            case 4:
                return com.braze.communication.dust.i.a((Ref.ObjectRef) this.f1166b, (Ref.ObjectRef) this.f1167c);
            case 5:
                ArrayList arrayList = (ArrayList) this.f1166b;
                Fi.M m6 = (Fi.M) this.f1167c;
                String str = m6.f5198e;
                if (arrayList.isEmpty() || (D12 = StringsKt.D1(str, '/', m6.f5201h.f5188a.length() + 3, 4)) == -1) {
                    return "";
                }
                s12 = StringsKt__StringsKt.s1(str, new char[]{'?', '#'}, D12, false);
                if (s12 == -1) {
                    String substring = str.substring(D12);
                    Intrinsics.c(substring, "substring(...)");
                    return substring;
                }
                String substring2 = str.substring(D12, s12);
                Intrinsics.c(substring2, "substring(...)");
                return substring2;
            case 6:
                h0.O0 o02 = (h0.O0) this.f1166b;
                h0.O0 o03 = (h0.O0) this.f1167c;
                boolean isEmpty = ((Map) o02.getValue()).isEmpty();
                return new C4788e(!isEmpty, !isEmpty && ((Map) o02.getValue()).size() > 1, ((List) o03.getValue()).size() <= 3);
            case 7:
                ((P9.l) this.f1166b).a((com.checkout.components.rememberme.model.f) this.f1167c);
                return Unit.INSTANCE;
            case 8:
                ((Function1) this.f1166b).invoke(Boolean.valueOf(!((J9.u) this.f1167c).f8391a));
                return Unit.INSTANCE;
            case 9:
                return new L.G((InterfaceC4623f) this.f1166b, kotlin.collections.t.f50853a, (InterfaceC4620c) this.f1167c);
            case 10:
                shouldSkipCaching$lambda$7$lambda$6 = DefaultBrazeImageLoader.shouldSkipCaching$lambda$7$lambda$6((Map.Entry) this.f1166b, (Uri) this.f1167c);
                return shouldSkipCaching$lambda$7$lambda$6;
            case 11:
                bitmapFromCache$lambda$13$lambda$12 = DefaultBrazeImageLoader.getBitmapFromCache$lambda$13$lambda$12((String) this.f1166b, (DefaultBrazeImageLoader) this.f1167c);
                return bitmapFromCache$lambda$13$lambda$12;
            case 12:
                return com.braze.managers.g.a((String) this.f1166b, (View) this.f1167c);
            case 13:
                return com.braze.managers.g.a((com.braze.managers.d) this.f1166b, (String) this.f1167c);
            case 14:
                return com.braze.managers.g0.a((com.braze.managers.g0) this.f1166b, (Integer) this.f1167c);
            case 15:
                return h1.a((com.braze.events.internal.t) this.f1166b, (d1) this.f1167c);
            case 16:
                return com.braze.managers.j.a((com.braze.managers.j) this.f1166b, (List) this.f1167c);
            case 17:
                return com.braze.managers.j.a((String) this.f1166b, (Banner) this.f1167c);
            case 18:
                return com.braze.models.h.a(this.f1167c, (JSONArray) this.f1166b);
            case 19:
                F9.g gVar = (F9.g) this.f1166b;
                Function0 function0 = (Function0) this.f1167c;
                ((gl.l0) gVar.f5032s.f59075a).i(PaymentState.Default.INSTANCE);
                function0.invoke();
                return Unit.INSTANCE;
            case 20:
                i1.w wVar = (i1.w) this.f1166b;
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) this.f1167c;
                if (!d1.L.b(wVar.f46638b, ((i1.w) interfaceC3475b0.getValue()).f46638b) || !Intrinsics.areEqual(wVar.f46639c, ((i1.w) interfaceC3475b0.getValue()).f46639c)) {
                    interfaceC3475b0.setValue(wVar);
                }
                return Unit.INSTANCE;
            case 21:
                P.A0 a02 = (P.A0) this.f1166b;
                C2836g c2836g2 = (C2836g) this.f1167c;
                if (a02 == null) {
                    return c2836g2;
                }
                SnapshotStateList snapshotStateList = a02.f11595c;
                if (snapshotStateList.isEmpty()) {
                    c2836g = a02.f11594b;
                } else {
                    C0662f0 c0662f0 = new C0662f0(a02.f11594b);
                    int size = snapshotStateList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((Function1) snapshotStateList.get(i10)).invoke(c0662f0);
                    }
                    c2836g = c0662f0.f11817b;
                }
                a02.f11594b = c2836g;
                return c2836g == null ? c2836g2 : c2836g;
            case 22:
                C2834e c2834e = (C2834e) this.f1166b;
                C0892a0 c0892a0 = (C0892a0) this.f1167c;
                AbstractC2842m abstractC2842m = (AbstractC2842m) c2834e.f41667a;
                if (abstractC2842m instanceof C2841l) {
                    try {
                        String str2 = ((C2841l) abstractC2842m).f41687a;
                        c0892a0.getClass();
                        try {
                            c0892a0.f15354a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                        } catch (ActivityNotFoundException e10) {
                            throw new IllegalArgumentException(Rh.C.i('.', "Can't open ", str2), e10);
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return Unit.INSTANCE;
            case 23:
                R9.q qVar = (R9.q) this.f1166b;
                PaymentMethod paymentMethod = (PaymentMethod) this.f1167c;
                gl.l0 l0Var = ((N9.b) qVar.f13908L).f10595a;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, ""));
                PrimitiveStateFlowRepository primitiveStateFlowRepository = qVar.f13905I;
                F9.i iVar = (F9.i) primitiveStateFlowRepository.getFlow().getValue();
                primitiveStateFlowRepository.update((PrimitiveStateFlowRepository) (iVar != null ? F9.i.a(iVar, paymentMethod.f26371a, null, false, null, 2046) : null));
                F9.b bVar = qVar.f13907K;
                if (bVar != null) {
                    bVar.f4999a.invoke();
                }
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.models.outgoing.event.a.b((String) this.f1166b, (com.braze.enums.g) this.f1167c);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.models.outgoing.event.a.b((String) this.f1166b, (String[]) this.f1167c);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                S8.a aVar = (S8.a) this.f1166b;
                ri.d dVar = (ri.d) this.f1167c;
                C4529e c4529e = new C4529e();
                c4529e.d(wi.i.f57081d, new Mi.c(20));
                if (aVar.f15050a == EnumC1486F.f22900a) {
                    c4529e.d(xi.w.f57648c, new Mi.c(21));
                }
                c4529e.f53558c = true;
                Unit unit = Unit.INSTANCE;
                return new C4526b(dVar, c4529e);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                T4.b bVar2 = (T4.b) this.f1166b;
                T4.a aVar2 = (T4.a) this.f1167c;
                U4.e eVar2 = bVar2.f15649a;
                eVar2.getClass();
                synchronized (eVar2.f16087c) {
                    if (eVar2.f16088d.remove(aVar2) && eVar2.f16088d.isEmpty()) {
                        eVar2.d();
                    }
                }
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                ((Function1) this.f1166b).invoke((Country) this.f1167c);
                return Unit.INSTANCE;
            default:
                ((Ref.ObjectRef) this.f1166b).f50892a = ((Function0) this.f1167c).invoke();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C0132e(P.A0 a02, C2834e c2834e, C0892a0 c0892a0) {
        this.f1165a = 22;
        this.f1166b = c2834e;
        this.f1167c = c0892a0;
    }

    public /* synthetic */ C0132e(Object obj, JSONArray jSONArray) {
        this.f1165a = 18;
        this.f1167c = obj;
        this.f1166b = jSONArray;
    }
}
