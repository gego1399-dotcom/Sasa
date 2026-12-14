package C5;

import O4.C0641h;
import O4.J;
import Rd.A0;
import androidx.room.I;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import dl.E0;
import fl.v;
import fl.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2614a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2615b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2616c;

    public /* synthetic */ q(int i10, Object obj, Object obj2) {
        this.f2614a = i10;
        this.f2615b = obj;
        this.f2616c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$18;
        Unit onMethodCall$lambda$21;
        InterfaceC4645c p22;
        boolean createBrazeUserChangeEventSubscriber$lambda$57$lambda$56;
        int i10 = this.f2614a;
        Object obj2 = this.f2615b;
        Object obj3 = this.f2616c;
        switch (i10) {
            case 0:
                onMethodCall$lambda$18 = BrazePlugin.onMethodCall$lambda$18((String) obj2, (String[]) obj3, (BrazeUser) obj);
                return onMethodCall$lambda$18;
            case 1:
                onMethodCall$lambda$21 = BrazePlugin.onMethodCall$lambda$21((String) obj2, (JSONArray) obj3, (BrazeUser) obj);
                return onMethodCall$lambda$21;
            case 2:
                ((E0) obj2).b(null);
                ((v) ((w) obj3)).n((S4.c) obj);
                return Unit.INSTANCE;
            case 3:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                ((W4.c) obj2).f17546b.insert(_connection, (W4.a) obj3);
                return Unit.INSTANCE;
            case 4:
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                ((W4.e) obj2).f17550b.insert(_connection2, (W4.d) obj3);
                return Unit.INSTANCE;
            case 5:
                InterfaceC4643a _connection3 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection3, "_connection");
                ((W4.h) obj2).f17569b.insert(_connection3, (W4.g) obj3);
                return Unit.INSTANCE;
            case 6:
                InterfaceC4643a _connection4 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection4, "_connection");
                ((W4.k) obj2).f17575b.insert(_connection4, (W4.j) obj3);
                return Unit.INSTANCE;
            case 7:
                J j10 = (J) obj3;
                String str = (String) obj2;
                InterfaceC4643a _connection5 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection5, "_connection");
                p22 = _connection5.p2("UPDATE workspec SET state=? WHERE id=?");
                try {
                    p22.r(1, I.M1(j10));
                    p22.Z(2, str);
                    p22.l2();
                    int y6 = A0.y(_connection5);
                    p22.close();
                    return Integer.valueOf(y6);
                } finally {
                }
            case 8:
                C0641h c0641h = (C0641h) obj3;
                String str2 = (String) obj2;
                InterfaceC4643a _connection6 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection6, "_connection");
                p22 = _connection6.p2("UPDATE workspec SET output=? WHERE id=?");
                try {
                    C0641h c0641h2 = C0641h.f11128b;
                    p22.s(1, I.Q1(c0641h));
                    p22.Z(2, str2);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 9:
                InterfaceC4643a _connection7 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection7, "_connection");
                ((W4.w) obj2).f17620b.insert(_connection7, (W4.v) obj3);
                return Unit.INSTANCE;
            default:
                createBrazeUserChangeEventSubscriber$lambda$57$lambda$56 = BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$56((BrazeInAppMessageManager) obj3, (String) obj2, (IInAppMessage) obj);
                return Boolean.valueOf(createBrazeUserChangeEventSubscriber$lambda$57$lambda$56);
        }
    }

    public /* synthetic */ q(int i10, String str, Object obj) {
        this.f2614a = i10;
        this.f2616c = obj;
        this.f2615b = str;
    }
}
