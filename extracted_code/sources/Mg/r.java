package Mg;

import I2.a0;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.I;
import b2.C1441d;
import b2.k0;
import com.deliveryhero.perseus.Perseus;
import com.talabat.TalabatApplication;
import dl.C3049j0;
import dl.C3067t;
import dl.G;
import dl.H;
import dl.J;
import f2.AbstractC3257g;
import f2.C3252b;
import f2.C3255e;
import hh.C3598b;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p4.SharedPreferencesC4562b;

/* loaded from: classes.dex */
public final class r extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10303j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f10304k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f10305l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f10303j = i10;
        this.f10304k = obj;
        this.f10305l = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f10303j) {
            case 0:
                return new r((TalabatApplication) this.f10304k, (SharedPreferences) this.f10305l, continuation, 0);
            case 1:
                r rVar = new r((k0) this.f10305l, continuation, 1);
                rVar.f10304k = obj;
                return rVar;
            case 2:
                r rVar2 = new r(this.f10305l, continuation, 2);
                rVar2.f10304k = obj;
                return rVar2;
            case 3:
                r rVar3 = new r((dh.f) this.f10305l, continuation, 3);
                rVar3.f10304k = obj;
                return rVar3;
            case 4:
                r rVar4 = new r((Set) this.f10305l, continuation, 4);
                rVar4.f10304k = obj;
                return rVar4;
            case 5:
                r rVar5 = new r((Cj.i) this.f10305l, continuation);
                rVar5.f10304k = obj;
                return rVar5;
            default:
                return new r((lh.j) this.f10304k, (String) this.f10305l, continuation, 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10303j) {
        }
        return ((r) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Mg.d] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Mg.d] */
    /* JADX WARN: Type inference failed for: r5v2, types: [Kj.n, Mg.f] */
    /* JADX WARN: Type inference failed for: r6v2, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, java.util.Map] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        int collectionSizeOrDefault;
        boolean z5 = false;
        ?? r22 = 0;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        int i10 = 1;
        switch (this.f10303j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                TalabatApplication talabatApplication = (TalabatApplication) this.f10304k;
                SharedPreferences sharedPreferences = (SharedPreferences) this.f10305l;
                Intrinsics.checkNotNull(sharedPreferences);
                Intrinsics.d(sharedPreferences, "sharedPreferences");
                try {
                    I.M(talabatApplication);
                    final i iVar = i.f10288a;
                    ?? r5 = new Kj.n() { // from class: Mg.f
                        @Override // Kj.n
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Kd.d dVar;
                            Function0 function0 = Function0.this;
                            String message = (String) obj2;
                            Throwable th2 = (Throwable) obj3;
                            int intValue = ((Integer) obj4).intValue();
                            Intrinsics.d(message, "message");
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                dVar = (Kd.d) function0.invoke();
                            } catch (Throwable th3) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m66constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (intValue >= 6) {
                                if (!(th2 instanceof CancellationException)) {
                                    Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                                    for (Throwable th4 = th2; th4 != null && newSetFromMap.add(th4); th4 = th4.getCause()) {
                                        if (!(th4 instanceof UnknownHostException) && !(th4 instanceof ConnectException) && !(th4 instanceof SocketTimeoutException)) {
                                        }
                                    }
                                }
                                Od.p pVar = dVar.f9134a;
                                pVar.f11362p.f12446a.a(new Ha.a(pVar, System.currentTimeMillis() - pVar.f11352d, "Perseus: " + message));
                                Result.m66constructorimpl(Unit.INSTANCE);
                                return Unit.INSTANCE;
                            }
                            if (intValue >= 6) {
                                if (th2 == null) {
                                    th2 = new j(message);
                                }
                                dVar.b(th2);
                            } else if (intValue == 5) {
                                Od.p pVar2 = dVar.f9134a;
                                pVar2.f11362p.f12446a.a(new Ha.a(pVar2, System.currentTimeMillis() - pVar2.f11352d, "Perseus: " + message));
                            }
                            Result.m66constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    };
                    boolean z6 = fh.p.f44763a;
                    fh.p.f44766d = r5;
                    if (fh.p.f44763a) {
                        Perseus.setLogger(r5);
                    }
                    String string = sharedPreferences.getString("flutter.last_selected_environment", "");
                    if (string != null) {
                        int hashCode = string.hashCode();
                        if (hashCode != 99349) {
                            if (hashCode != 3357066) {
                                if (hashCode == 3449687 && string.equals("prod")) {
                                    r22 = d.f10279a;
                                }
                            } else if (string.equals("mock")) {
                                r22 = d.f10281c;
                            }
                        } else if (string.equals("dev")) {
                            r22 = d.f10280b;
                        }
                    }
                    if (r22 == 0) {
                        r22 = I.t1();
                    }
                    I.W(talabatApplication, r22);
                } catch (Throwable th2) {
                    h hVar = h.f10287a;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Kd.d dVar = (Kd.d) hVar.invoke();
                        Od.p pVar = dVar.f9134a;
                        pVar.f11362p.f12446a.a(new a0(pVar, "PerseusNativeInitialization", Boolean.toString(false), i10));
                        dVar.b(th2);
                        Result.m66constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m66constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                return Unit.INSTANCE;
            case 1:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                k0 k0Var = (k0) this.f10304k;
                if ((k0Var instanceof C1441d) && k0Var.f22762a <= ((k0) this.f10305l).f22762a) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 2:
                C3252b c3252b = (C3252b) this.f10304k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                for (Map.Entry entry : this.f10305l.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    C3255e y02 = za.f.y0(str);
                    c3252b.getClass();
                    c3252b.g(y02, str2);
                }
                return Unit.INSTANCE;
            case 3:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                dh.f fVar = (dh.f) this.f10305l;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService = fVar.f42628a.getSystemService("activity");
                    Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    m66constructorimpl = Result.m66constructorimpl(new Long(memoryInfo.totalMem));
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th4));
                }
                return Result.m72isFailureimpl(m66constructorimpl) ? new Long(-1L) : m66constructorimpl;
            case 4:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Set keySet = ((AbstractC3257g) this.f10304k).a().keySet();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C3255e) it.next()).f44413a);
                }
                Set set = (Set) this.f10305l;
                if (set != e2.k.f43914a) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it2 = set2.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                    }
                    return Boolean.valueOf(z5);
                }
                z5 = true;
                return Boolean.valueOf(z5);
            case 5:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Aj.i iVar2 = ((G) this.f10304k).getCoroutineContext().get(Aj.f.f839a);
                Intrinsics.checkNotNull(iVar2);
                Aj.g gVar = (Aj.g) iVar2;
                C3067t a2 = J.a();
                J.w(C3049j0.f43008a, gVar, H.f42935d, new I4.j(a2, (Function2) this.f10305l, (Continuation) null));
                while (!a2.S()) {
                    try {
                        return J.y(gVar, new C3598b(a2, r22, i10));
                    } catch (InterruptedException unused) {
                    }
                }
                return a2.J();
            default:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Context context = ((lh.j) this.f10304k).f51477b;
                if (context != null) {
                    return ((SharedPreferencesC4562b) za.f.N(context)).getString((String) this.f10305l, null);
                }
                Intrinsics.k("applicationContext");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f10303j = i10;
        this.f10305l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f10303j = 5;
        this.f10305l = (Cj.i) function2;
    }
}
