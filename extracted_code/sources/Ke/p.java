package Ke;

import android.app.ActivityManager;
import b2.X;
import b2.e0;
import com.talabat.TalabatApplication;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p4.SharedPreferencesC4562b;

/* loaded from: classes.dex */
public final class p extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9174j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f9175k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9174j = i10;
        this.f9175k = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9174j) {
            case 0:
                return new p((i) this.f9175k, continuation, 0);
            case 1:
                return new p((X) this.f9175k, continuation, 1);
            case 2:
                return new p((dh.f) this.f9175k, continuation, 2);
            default:
                return new p((TalabatApplication) this.f9175k, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9174j) {
        }
        return ((p) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f9174j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return (i) this.f9175k;
            case 1:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return new Integer(e0.f22729b.nativeGetCounterValue(((e0) ((X) this.f9175k).f22712i.getValue()).f22730a));
            case 2:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Object systemService = ((dh.f) this.f9175k).f42628a.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                return new Integer(activityManager != null ? activityManager.getMemoryClass() : -1);
            default:
                TalabatApplication talabatApplication = (TalabatApplication) this.f9175k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                try {
                    String string = talabatApplication.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter._cached_exp_asti_optimizations", null);
                    if (string != null && !Intrinsics.areEqual(string, "Control")) {
                        ((SharedPreferencesC4562b) za.f.N(talabatApplication)).getString("tknkey", null);
                    }
                } catch (Throwable unused) {
                }
                return Unit.INSTANCE;
        }
    }
}
