package mi;

import Rj.InterfaceC0848d;
import com.deliveryhero.adtechsdk.domain.exception.AggregatedException;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import f0.C3243k;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import oi.C4526b;
import q0.C4621d;
import sl.C4818d;
import ui.AbstractC4966i;
import ui.C4965h;
import wl.AbstractC5155i0;

/* loaded from: classes4.dex */
public final /* synthetic */ class K0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51947a;

    public /* synthetic */ K0(int i10) {
        this.f51947a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String fileName;
        CharSequence _get_message_$lambda$0;
        Continuation continuation = null;
        switch (this.f51947a) {
            case 0:
                int i10 = M0.f51952h;
                return null;
            case 1:
                int i11 = X0.f51977c;
                return null;
            case 2:
                int i12 = e1.f52017d;
                return null;
            case 3:
                C4526b install = (C4526b) obj;
                Intrinsics.d(install, "$this$install");
                Am.b bVar = AbstractC4966i.f55910a;
                int i13 = 3;
                install.f53544d.g(Bi.f.f2054j, new C3243k(i13, continuation, 2));
                Ci.b bVar2 = install.f53545e;
                D2.a aVar = Ci.b.f2746k;
                bVar2.g(aVar, new C4965h(install, null));
                bVar2.g(aVar, new C3243k(i13, continuation, i13));
                return Unit.INSTANCE;
            case 4:
                Intrinsics.d(obj, "<this>");
                return Unit.INSTANCE;
            case 5:
                ((Boolean) obj).booleanValue();
                return Unit.INSTANCE;
            case 6:
                return new C4621d((Map) obj);
            case 7:
                return obj;
            case 8:
                synchronized (r0.n.f54460c) {
                    List list = r0.n.f54466i;
                    int size = list.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        ((Function1) list.get(i14)).invoke(obj);
                    }
                }
                return Unit.INSTANCE;
            case 9:
                return Unit.INSTANCE;
            case 10:
                Gl.z zVar = (Gl.z) obj;
                Intrinsics.d(zVar, "<this>");
                zVar.f6015h = false;
                zVar.f6016i = false;
                zVar.f6013f = true;
                return Unit.INSTANCE;
            case 11:
                Intrinsics.d((Gl.A) obj, "it");
                return Unit.INSTANCE;
            case 12:
                InterfaceC0848d it = (InterfaceC0848d) obj;
                Intrinsics.d(it, "it");
                KSerializer j10 = r0.m.j(it);
                if (j10 != null) {
                    return j10;
                }
                if (AbstractC5155i0.g(it)) {
                    return new C4818d(it);
                }
                return null;
            case 13:
                InterfaceC0848d it2 = (InterfaceC0848d) obj;
                Intrinsics.d(it2, "it");
                KSerializer j11 = r0.m.j(it2);
                if (j11 == null) {
                    j11 = AbstractC5155i0.g(it2) ? new C4818d(it2) : null;
                }
                if (j11 != null) {
                    return za.f.Z(j11);
                }
                return null;
            case 14:
                StackTraceElement element = (StackTraceElement) obj;
                Intrinsics.d(element, "element");
                if (element.getLineNumber() >= 0 || (fileName = element.getFileName()) == null || StringsKt.G1(fileName)) {
                    String stackTraceElement = element.toString();
                    Intrinsics.checkNotNull(stackTraceElement);
                    return stackTraceElement;
                }
                return element.getClassName() + "." + element.getMethodName() + " - " + element.getFileName();
            case 15:
                _get_message_$lambda$0 = AggregatedException._get_message_$lambda$0((AdtechSDKError) obj);
                return _get_message_$lambda$0;
            case 16:
                return Unit.INSTANCE;
            case 17:
                return Unit.INSTANCE;
            case 18:
                return Unit.INSTANCE;
            case 19:
                return Unit.INSTANCE;
            case 20:
                return Unit.INSTANCE;
            case 21:
                return Unit.INSTANCE;
            case 22:
                return Unit.INSTANCE;
            case 23:
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return Unit.INSTANCE;
            default:
                int i15 = ug.v0.f55782F;
                return Unit.INSTANCE;
        }
    }
}
