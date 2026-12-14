package W7;

import A0.N;
import D.C0229b;
import G0.C0396e;
import G0.C0398g;
import Q0.InterfaceC0716w;
import Rj.B;
import a.AbstractC1046a;
import am.C1215d;
import android.util.Log;
import android.view.View;
import androidx.room.C1420z;
import androidx.room.I;
import ci.C1628i;
import ci.H0;
import ci.R0;
import ci.U0;
import com.braze.BrazeUser;
import com.braze.enums.Gender;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.brazeactions.steps.RemoveFromCustomAttributeArrayStep;
import com.braze.ui.actions.brazeactions.steps.StepData;
import com.braze.ui.banners.BannerView;
import com.checkout.address.model.State;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.wallet.WalletComponent;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase;
import com.deliveryhero.adtechsdk.presentation.AdObstructionState;
import com.deliveryhero.adtechsdk.presentation.AdObstructionViewKt;
import com.deliveryhero.dh_adtech_sdk_flutter.DisplayAdViewFactory;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.constants.InfrastructureType;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import dl.InterfaceC3061p0;
import dl.J;
import dm.C3074a;
import f7.C3280a;
import gl.l0;
import h0.C3505q0;
import h0.C3513y;
import h0.EnumC3499n0;
import h0.O0;
import h1.C3518D;
import h1.C3531j;
import h7.C3553a;
import i1.C3645a;
import i1.C3648d;
import i1.C3649e;
import i1.C3650f;
import i1.C3653i;
import i1.InterfaceC3651g;
import i9.C3710e;
import io.ktor.utils.io.C3790m;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.AbstractC4071a;
import kotlin.collections.AbstractC4077g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import nl.C4452c;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;
import q1.InterfaceC4633e;
import r4.InterfaceC4695a;
import y.C5253K;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17706b;

    public /* synthetic */ p(int i10, Object obj) {
        this.f17705a = i10;
        this.f17706b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit invoke$lambda$0;
        Unit invoke$lambda$02;
        Unit AdObstructionView$lambda$7$lambda$6;
        Unit create$lambda$0;
        Unit infrastructureType$lambda$0;
        String concat;
        StringBuilder sb2;
        int i10;
        Unit gender$lambda$4;
        Object value;
        Z8.d dVar;
        ArrayList arrayList;
        Unit a2;
        String d7;
        Unit run$lambda$1;
        Unit internalHeightCallback$lambda$0;
        boolean z5 = false;
        Object[] objArr = 0;
        switch (this.f17705a) {
            case 0:
                x xVar = (x) this.f17706b;
                Intrinsics.d((String) obj, "it");
                l0 l0Var = xVar.m;
                Boolean bool = Boolean.FALSE;
                l0Var.getClass();
                l0Var.j(null, bool);
                l0 l0Var2 = xVar.f17743o;
                int i11 = w.f17730a[((v) l0Var2.getValue()).ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    l0Var2.j(null, v.f17727a);
                    xVar.f17738h.invoke();
                } else if (xVar.f17747s) {
                    xVar.f17747s = false;
                    StoredCardInstrument storedCardInstrument = xVar.f17748t;
                    xVar.f17748t = null;
                    J.x(xVar.f17735e, null, null, new C0229b(xVar, storedCardInstrument, objArr == true ? 1 : 0, 18), 3);
                }
                return Unit.INSTANCE;
            case 1:
                ((Y.o) this.f17706b).a((InterfaceC3651g) obj);
                return Unit.INSTANCE;
            case 2:
                InterfaceC4633e density = (InterfaceC4633e) this.f17706b;
                byte[] bArr = (byte[]) obj;
                Intrinsics.d(bArr, "<this>");
                DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
                newInstance.setNamespaceAware(true);
                Element documentElement = newInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(bArr))).getDocumentElement();
                Intrinsics.c(documentElement, "getDocumentElement(...)");
                C3074a c3074a = new C3074a(documentElement);
                Intrinsics.d(density, "density");
                C0398g c0398g = new C0398g(5, (byte) 0);
                float D10 = Zl.b.D(AbstractC1046a.l(c3074a, Param.WIDTH), density);
                float D11 = Zl.b.D(AbstractC1046a.l(c3074a, Param.HEIGHT), density);
                String l10 = AbstractC1046a.l(c3074a, "viewportWidth");
                float f6 = BitmapDescriptorFactory.HUE_RED;
                float parseFloat = l10 != null ? Float.parseFloat(l10) : 0.0f;
                String l11 = AbstractC1046a.l(c3074a, "viewportHeight");
                if (l11 != null) {
                    f6 = Float.parseFloat(l11);
                }
                C0396e c0396e = new C0396e(null, D10, D11, parseFloat, f6, 0L, 0, Intrinsics.areEqual(AbstractC1046a.l(c3074a, "autoMirrored"), "true"), 97);
                AbstractC1046a.Q(c3074a, c0396e, c0398g);
                return new C1215d(c0396e.e());
            case 3:
                List list = (List) this.f17706b;
                MatchResult matchResult = (MatchResult) obj;
                Intrinsics.d(matchResult, "matchResult");
                return (CharSequence) list.get(Integer.parseInt(matchResult.getGroupValues().get(1)) - 1);
            case 4:
                C1420z c1420z = (C1420z) this.f17706b;
                InterfaceC4695a db2 = (InterfaceC4695a) obj;
                Intrinsics.d(db2, "db");
                c1420z.f22527h = db2;
                return Unit.INSTANCE;
            case 5:
                ((p) this.f17706b).invoke(new R0(((Result) obj).getValue()));
                return Unit.INSTANCE;
            case 6:
                U0 u02 = (U0) this.f17706b;
                R0 r02 = (R0) obj;
                u02.getClass();
                H0 h02 = (H0) r02.f23851b;
                u02.f23870f = h02;
                if (h02 == null) {
                    Throwable th2 = r02.f23852c;
                    if (th2 instanceof C1628i) {
                        C1628i c1628i = (C1628i) th2;
                        Log.e("TileProviderController", "Can't get tile: errorCode = " + c1628i.f23928a + ", errorMessage = " + c1628i.f23929b + ", date = " + c1628i.f23930c);
                    } else {
                        Log.e("TileProviderController", "Can't get tile: " + th2);
                    }
                }
                ((CountDownLatch) u02.f23869e).countDown();
                return Unit.INSTANCE;
            case 7:
                invoke$lambda$0 = CreateOpenMeasurementSessionUseCase.invoke$lambda$0((CreateOpenMeasurementSessionUseCase) this.f17706b, (AdtechSDKError) obj);
                return invoke$lambda$0;
            case 8:
                invoke$lambda$02 = GetCreativesFromJsonUseCase.invoke$lambda$0((GetCreativesFromJsonUseCase) this.f17706b, (AdtechSDKError) obj);
                return invoke$lambda$02;
            case 9:
                AdObstructionView$lambda$7$lambda$6 = AdObstructionViewKt.AdObstructionView$lambda$7$lambda$6((AdObstructionState) this.f17706b, (InterfaceC0716w) obj);
                return AdObstructionView$lambda$7$lambda$6;
            case 10:
                create$lambda$0 = DisplayAdViewFactory.create$lambda$0((DisplayAd) this.f17706b, (View) obj);
                return create$lambda$0;
            case 11:
                infrastructureType$lambda$0 = DefaultPerseusConfigProvider.setInfrastructureType$lambda$0((InfrastructureType) this.f17706b, (PerseusParamsConfig) obj);
                return infrastructureType$lambda$0;
            case 12:
                return com.checkout.address.ui.navigation.a.a((C3280a) this.f17706b, (State) obj);
            case 13:
                O0 o02 = (O0) this.f17706b;
                N graphicsLayer = (N) obj;
                Intrinsics.d(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(((Number) o02.getValue()).floatValue());
                return Unit.INSTANCE;
            case 14:
                ((C3513y) this.f17706b).z(obj);
                return Unit.INSTANCE;
            case 15:
                C3505q0 c3505q0 = (C3505q0) this.f17706b;
                Throwable th3 = (Throwable) obj;
                CancellationException a10 = kotlin.jvm.internal.k.a("Recomposer effect job completed", th3);
                synchronized (c3505q0.f45882b) {
                    try {
                        InterfaceC3061p0 interfaceC3061p0 = c3505q0.f45883c;
                        if (interfaceC3061p0 != null) {
                            l0 l0Var3 = c3505q0.f45898t;
                            EnumC3499n0 enumC3499n0 = EnumC3499n0.f45852b;
                            l0Var3.getClass();
                            l0Var3.j(null, enumC3499n0);
                            interfaceC3061p0.b(a10);
                            c3505q0.f45895q = null;
                            interfaceC3061p0.l(new h(11, c3505q0, th3));
                        } else {
                            c3505q0.f45884d = a10;
                            l0 l0Var4 = c3505q0.f45898t;
                            EnumC3499n0 enumC3499n02 = EnumC3499n0.f45851a;
                            l0Var4.getClass();
                            l0Var4.j(null, enumC3499n02);
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return Unit.INSTANCE;
            case 16:
                C5253K c5253k = (C5253K) this.f17706b;
                if (obj instanceof r0.w) {
                    ((r0.w) obj).d(4);
                }
                c5253k.a(obj);
                return Unit.INSTANCE;
            case 17:
                C3518D c3518d = (C3518D) obj;
                return ((C3531j) this.f17706b).a(new C3518D(null, c3518d.f46022b, c3518d.f46023c, c3518d.f46024d, c3518d.f46025e)).getValue();
            case 18:
                InterfaceC3651g interfaceC3651g = (InterfaceC3651g) obj;
                StringBuilder m = j0.f.m(((InterfaceC3651g) this.f17706b) == interfaceC3651g ? " > " : "   ");
                if (interfaceC3651g instanceof C3645a) {
                    sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    C3645a c3645a = (C3645a) interfaceC3651g;
                    sb2.append(c3645a.f46579a.f41673b.length());
                    sb2.append(", newCursorPosition=");
                    i10 = c3645a.f46580b;
                } else {
                    if (!(interfaceC3651g instanceof i1.u)) {
                        if (interfaceC3651g instanceof i1.t) {
                            concat = ((i1.t) interfaceC3651g).toString();
                        } else if (interfaceC3651g instanceof C3649e) {
                            concat = ((C3649e) interfaceC3651g).toString();
                        } else if (interfaceC3651g instanceof C3650f) {
                            concat = ((C3650f) interfaceC3651g).toString();
                        } else if (interfaceC3651g instanceof i1.v) {
                            concat = ((i1.v) interfaceC3651g).toString();
                        } else if (interfaceC3651g instanceof C3653i) {
                            concat = "FinishComposingTextCommand()";
                        } else if (interfaceC3651g instanceof C3648d) {
                            concat = "DeleteAllCommand()";
                        } else {
                            String v10 = kotlin.jvm.internal.w.f50902a.b(interfaceC3651g.getClass()).v();
                            if (v10 == null) {
                                v10 = "{anonymous EditCommand}";
                            }
                            concat = "Unknown EditCommand: ".concat(v10);
                        }
                        m.append(concat);
                        return m.toString();
                    }
                    sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
                    i1.u uVar = (i1.u) interfaceC3651g;
                    sb2.append(uVar.f46633a.f41673b.length());
                    sb2.append(", newCursorPosition=");
                    i10 = uVar.f46634b;
                }
                concat = j0.f.j(sb2, i10, ')');
                m.append(concat);
                return m.toString();
            case 19:
                gender$lambda$4 = UserJavascriptInterfaceBase.setGender$lambda$4((Gender) this.f17706b, (BrazeUser) obj);
                return gender$lambda$4;
            case 20:
                C3710e c3710e = (C3710e) this.f17706b;
                String clipboardText = (String) obj;
                Intrinsics.d(clipboardText, "clipboardText");
                l0 l0Var5 = c3710e.f47013I;
                if (!((Z8.d) l0Var5.getValue()).f19167b) {
                    StringBuilder sb3 = new StringBuilder();
                    int length = clipboardText.length();
                    for (int i12 = 0; i12 < length; i12++) {
                        char charAt = clipboardText.charAt(i12);
                        if (Character.isDigit(charAt)) {
                            sb3.append(charAt);
                        }
                    }
                    String sb4 = sb3.toString();
                    if (sb4.length() == ((Z8.d) l0Var5.getValue()).f19166a.size()) {
                        do {
                            value = l0Var5.getValue();
                            dVar = (Z8.d) value;
                            arrayList = new ArrayList(sb4.length());
                            for (int i13 = 0; i13 < sb4.length(); i13++) {
                                arrayList.add(Integer.valueOf(I.S0(sb4.charAt(i13))));
                            }
                        } while (!l0Var5.h(value, Z8.d.a(dVar, arrayList, false, null, 0, 10)));
                        c3710e.z();
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            case 21:
                a2 = WalletComponent.a((WalletComponent) this.f17706b, (String) obj);
                return a2;
            case 22:
                C3790m c3790m = (C3790m) this.f17706b;
                Throwable th5 = (Throwable) obj;
                if (th5 != null && !c3790m.l()) {
                    c3790m.a(th5);
                }
                return Unit.INSTANCE;
            case 23:
                return obj == ((AbstractC4071a) this.f17706b) ? "(this Collection)" : String.valueOf(obj);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                AbstractC4077g abstractC4077g = (AbstractC4077g) this.f17706b;
                Map.Entry it = (Map.Entry) obj;
                Intrinsics.d(it, "it");
                StringBuilder sb5 = new StringBuilder();
                Object key = it.getKey();
                sb5.append(key == abstractC4077g ? "(this Map)" : String.valueOf(key));
                sb5.append('=');
                Object value2 = it.getValue();
                sb5.append(value2 != abstractC4077g ? String.valueOf(value2) : "(this Map)");
                return sb5.toString();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                C c2 = (C) this.f17706b;
                B it2 = (B) obj;
                Intrinsics.d(it2, "it");
                c2.getClass();
                Rj.C c4 = it2.f14556a;
                Rj.y yVar = it2.f14557b;
                if (c4 == null) {
                    return "*";
                }
                C c10 = yVar instanceof C ? (C) yVar : null;
                String valueOf = (c10 == null || (d7 = c10.d(true)) == null) ? String.valueOf(yVar) : d7;
                int ordinal = c4.ordinal();
                if (ordinal == 0) {
                    return valueOf;
                }
                if (ordinal == 1) {
                    return "in ".concat(valueOf);
                }
                if (ordinal == 2) {
                    return "out ".concat(valueOf);
                }
                throw new NoWhenBranchMatchedException();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                run$lambda$1 = RemoveFromCustomAttributeArrayStep.run$lambda$1((StepData) this.f17706b, (BrazeUser) obj);
                return run$lambda$1;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                C3553a c3553a = (C3553a) this.f17706b;
                String it3 = (String) obj;
                Intrinsics.d(it3, "it");
                c3553a.c(it3);
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                internalHeightCallback$lambda$0 = BannerView.internalHeightCallback$lambda$0((BannerView) this.f17706b, ((Double) obj).doubleValue());
                return internalHeightCallback$lambda$0;
            default:
                ((C4452c) this.f17706b).c(null);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ p(int i10, Object obj, Object obj2) {
        this.f17705a = i10;
        this.f17706b = obj;
    }
}
