package C5;

import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2583c;

    public /* synthetic */ d(int i10, String str) {
        this.f2581a = 3;
        this.f2583c = i10;
        this.f2582b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$29;
        Unit onMethodCall$lambda$31;
        InterfaceC4645c p22;
        switch (this.f2581a) {
            case 0:
                onMethodCall$lambda$29 = BrazePlugin.onMethodCall$lambda$29(this.f2582b, this.f2583c, (BrazeUser) obj);
                return onMethodCall$lambda$29;
            case 1:
                onMethodCall$lambda$31 = BrazePlugin.onMethodCall$lambda$31(this.f2582b, this.f2583c, (BrazeUser) obj);
                return onMethodCall$lambda$31;
            case 2:
                String str = this.f2582b;
                int i10 = this.f2583c;
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    p22.Z(1, str);
                    p22.r(2, i10);
                    return p22.l2() ? new W4.g(p22.M1(Vb.c.x(p22, "work_spec_id")), (int) p22.getLong(Vb.c.x(p22, "generation")), (int) p22.getLong(Vb.c.x(p22, "system_id"))) : null;
                } finally {
                }
            default:
                int i11 = this.f2583c;
                String str2 = this.f2582b;
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    p22.r(1, i11);
                    p22.Z(2, str2);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
        }
    }

    public /* synthetic */ d(String str, int i10, int i11) {
        this.f2581a = i11;
        this.f2582b = str;
        this.f2583c = i10;
    }
}
