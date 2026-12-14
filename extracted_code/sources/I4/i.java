package I4;

import Hh.s;
import android.content.Context;
import android.content.SharedPreferences;
import e2.C3171b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class i extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7493c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i10, Object obj, Object obj2) {
        super(0);
        this.f7493c = i10;
        this.f7494d = obj;
        this.f7495e = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f7493c) {
            case 0:
                ((J4.a) ((C3.c) this.f7494d).f2418a).a((s) this.f7495e);
                return Unit.INSTANCE;
            case 1:
                SharedPreferences sharedPreferences = ((Context) this.f7494d).getSharedPreferences((String) this.f7495e, 0);
                Intrinsics.c(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
            default:
                Context applicationContext = (Context) this.f7494d;
                Intrinsics.c(applicationContext, "applicationContext");
                String name = ((C3171b) this.f7495e).f43905a;
                Intrinsics.d(name, "name");
                return Vb.c.p(applicationContext, name.concat(".preferences_pb"));
        }
    }
}
