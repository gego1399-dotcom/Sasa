package C5;

import Rd.A0;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2579b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2580c;

    public /* synthetic */ c(int i10, long j10, String str) {
        this.f2578a = i10;
        this.f2579b = j10;
        this.f2580c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$27;
        InterfaceC4645c p22;
        switch (this.f2578a) {
            case 0:
                onMethodCall$lambda$27 = BrazePlugin.onMethodCall$lambda$27(this.f2580c, this.f2579b, (BrazeUser) obj);
                return onMethodCall$lambda$27;
            case 1:
                long j10 = this.f2579b;
                String str = this.f2580c;
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    p22.r(1, j10);
                    p22.Z(2, str);
                    p22.l2();
                    int y6 = A0.y(_connection);
                    p22.close();
                    return Integer.valueOf(y6);
                } finally {
                }
            default:
                long j11 = this.f2579b;
                String str2 = this.f2580c;
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    p22.r(1, j11);
                    p22.Z(2, str2);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
        }
    }

    public /* synthetic */ c(String str, long j10) {
        this.f2578a = 0;
        this.f2580c = str;
        this.f2579b = j10;
    }
}
