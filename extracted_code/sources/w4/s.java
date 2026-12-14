package W4;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17611a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17612b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17613c;

    public /* synthetic */ s(int i10, Collection collection) {
        this.f17612b = i10;
        this.f17613c = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f17611a) {
            case 0:
                String str = (String) this.f17613c;
                int i10 = this.f17612b;
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                InterfaceC4645c p22 = _connection.p2("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    p22.Z(1, str);
                    p22.r(2, i10);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    p22.close();
                    throw th2;
                }
            default:
                return Boolean.valueOf(((List) obj).addAll(this.f17612b, (Collection) this.f17613c));
        }
    }

    public /* synthetic */ s(String str, int i10) {
        this.f17613c = str;
        this.f17612b = i10;
    }
}
