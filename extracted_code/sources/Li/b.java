package Li;

import B.W0;
import G8.l;
import M0.A;
import P.K;
import P.i0;
import V3.C0983m;
import W3.o;
import al.m;
import al.s;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.recaptcha.internal.C2529r3;
import com.google.android.recaptcha.internal.C2538s3;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2584x4;
import dl.G;
import dl.H;
import dl.J;
import f2.C3252b;
import f2.C3255e;
import h0.InterfaceC3475b0;
import io.ktor.utils.io.InterfaceC3796t;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import p4.SharedPreferencesC4562b;
import xl.AbstractC5236d;
import xl.EnumC5234b;
import y0.j;
import yl.C5354A;
import yl.k;
import yl.q;
import yl.r;

/* loaded from: classes4.dex */
public final class b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9857j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9858k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f9859l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9857j = i10;
        this.f9858k = obj;
        this.f9859l = obj2;
        this.m = obj3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9857j) {
            case 0:
                return new b((InterfaceC3796t) this.f9858k, (Qi.a) this.f9859l, (AbstractC5236d) this.m, continuation, 0);
            case 1:
                b bVar = new b((A) this.f9859l, (i0) this.m, continuation, 1);
                bVar.f9858k = obj;
                return bVar;
            case 2:
                return new b((InterfaceC3475b0) this.f9858k, (o) this.f9859l, (SnapshotStateList) this.m, continuation, 2);
            case 3:
                return new b((D0.a) this.f9858k, (String) this.f9859l, (MotionEvent) this.m, continuation, 3);
            case 4:
                b bVar2 = new b((C2538s3) this.f9859l, (C2554u1) this.m, continuation, 4);
                bVar2.f9858k = obj;
                return bVar2;
            case 5:
                return new b((j) this.f9858k, (InterfaceC3475b0) this.f9859l, (InterfaceC3475b0) this.m, continuation, 5);
            case 6:
                return new b((lh.j) this.f9858k, (String) this.f9859l, (String) this.m, continuation, 6);
            case 7:
                b bVar3 = new b((C3255e) this.f9859l, (Long) this.m, continuation, 7);
                bVar3.f9858k = obj;
                return bVar3;
            default:
                return new b((Function0) this.f9858k, (F9.g) this.f9859l, (l) this.m, continuation, 8);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9857j) {
            case 0:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((b) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((b) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        EnumC5234b enumC5234b;
        Object rVar;
        W0 w02;
        int i10 = this.f9857j;
        int i11 = 2;
        Continuation continuation = null;
        int i12 = 1;
        Object obj2 = this.m;
        Object obj3 = this.f9859l;
        switch (i10) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                InterfaceC3796t interfaceC3796t = (InterfaceC3796t) this.f9858k;
                Intrinsics.d(interfaceC3796t, "<this>");
                Ti.a aVar = new Ti.a(0, interfaceC3796t);
                AbstractC5236d abstractC5236d = (AbstractC5236d) obj2;
                KSerializer G5 = AbstractC2093y.G(abstractC5236d.f57787b, Ol.d.k((Qi.a) obj3));
                EnumC5234b enumC5234b2 = EnumC5234b.f57782a;
                C5354A c5354a = new C5354A(new k(aVar), new char[16384]);
                if (c5354a.w() == 8) {
                    c5354a.g((byte) 8);
                    enumC5234b = EnumC5234b.f57783b;
                } else {
                    enumC5234b = EnumC5234b.f57782a;
                }
                int ordinal = enumC5234b.ordinal();
                if (ordinal == 0) {
                    rVar = new r(abstractC5236d, c5354a, G5);
                } else {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
                    }
                    rVar = new q(abstractC5236d, c5354a, G5);
                }
                return m.b2(new s(1, rVar));
            case 1:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                G g8 = (G) this.f9858k;
                H h6 = H.f42935d;
                A a2 = (A) obj3;
                i0 i0Var = (i0) obj2;
                J.x(g8, null, h6, new K(a2, i0Var, continuation, i12), 1);
                return J.x(g8, null, h6, new K(a2, i0Var, continuation, i11), 1);
            case 2:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                o oVar = (o) obj3;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                for (C0983m c0983m : (Set) ((InterfaceC3475b0) this.f9858k).getValue()) {
                    if (!((List) oVar.b().f16686e.f45566a.getValue()).contains(c0983m) && !snapshotStateList.contains(c0983m)) {
                        oVar.b().b(c0983m);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                MotionEvent motionEvent = (MotionEvent) obj2;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                try {
                    D0.a aVar2 = (D0.a) this.f9858k;
                    if (aVar2.f3050a && (w02 = (W0) aVar2.f3054e) != null) {
                        Intrinsics.checkNotNull(motionEvent);
                        w02.m(motionEvent, (String) obj3);
                    }
                    motionEvent.recycle();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    motionEvent.recycle();
                    throw th2;
                }
            case 4:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2538s3 c2538s3 = (C2538s3) obj3;
                c2538s3.f32635g = J.e(c2538s3.f32640l.f31632b, null, new C2529r3((C2584x4) this.f9858k, c2538s3, (C2554u1) obj2, null), 3);
                return Unit.INSTANCE;
            case 5:
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) obj2;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                if (((Boolean) ((InterfaceC3475b0) obj3).getValue()).booleanValue()) {
                    interfaceC3475b0.setValue(Boolean.TRUE);
                } else if (((Boolean) interfaceC3475b0.getValue()).booleanValue()) {
                    j.a((j) this.f9858k);
                }
                return Unit.INSTANCE;
            case 6:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Context context = ((lh.j) this.f9858k).f51477b;
                if (context == null) {
                    Intrinsics.k("applicationContext");
                    throw null;
                }
                SharedPreferences.Editor edit = ((SharedPreferencesC4562b) za.f.N(context)).edit();
                edit.putString((String) obj3, (String) obj2);
                edit.apply();
                return Unit.INSTANCE;
            case 7:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((C3252b) this.f9858k).f((C3255e) obj3, (Long) obj2);
                return Unit.INSTANCE;
            default:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((Function0) this.f9858k).invoke();
                Function1 function1 = ((F9.g) obj3).f5027l;
                if (function1 != null) {
                    function1.invoke(((l) obj2).f5612a);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9857j = i10;
        this.f9859l = obj;
        this.m = obj2;
    }
}
