package Em;

import com.google.android.gms.tasks.Task;
import dl.C3056n;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import tc.C4881q;
import tc.InterfaceC4870f;

/* renamed from: Em.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0318x implements InterfaceC0304i, InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3056n f4473b;

    public /* synthetic */ C0318x(C3056n c3056n, int i10) {
        this.f4472a = i10;
        this.f4473b = c3056n;
    }

    @Override // Em.InterfaceC0304i
    public void N(InterfaceC0301f interfaceC0301f, V v10) {
        int i10 = this.f4472a;
        C3056n c3056n = this.f4473b;
        switch (i10) {
            case 0:
                if (!v10.f4411a.b()) {
                    Result.Companion companion = Result.INSTANCE;
                    c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(new r(v10))));
                    break;
                } else {
                    Object obj = v10.f4412b;
                    if (obj != null) {
                        c3056n.resumeWith(Result.m66constructorimpl(obj));
                        break;
                    } else {
                        Gl.D c0 = interfaceC0301f.c0();
                        c0.getClass();
                        Object cast = C0316v.class.cast(c0.f5833e.get(C0316v.class));
                        Intrinsics.checkNotNull(cast);
                        C0316v c0316v = (C0316v) cast;
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + c0316v.f4466a.getName() + '.' + c0316v.f4468c.getName() + " was null but response body type was declared as non-null");
                        Result.Companion companion2 = Result.INSTANCE;
                        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
                        break;
                    }
                }
            default:
                if (!v10.f4411a.b()) {
                    Result.Companion companion3 = Result.INSTANCE;
                    c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(new r(v10))));
                    break;
                } else {
                    Result.Companion companion4 = Result.INSTANCE;
                    c3056n.resumeWith(Result.m66constructorimpl(v10.f4412b));
                    break;
                }
        }
    }

    @Override // Em.InterfaceC0304i
    public void T(InterfaceC0301f interfaceC0301f, Throwable th2) {
        int i10 = this.f4472a;
        C3056n c3056n = this.f4473b;
        switch (i10) {
            case 0:
                Result.Companion companion = Result.INSTANCE;
                c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
                break;
            default:
                Result.Companion companion2 = Result.INSTANCE;
                c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
                break;
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        Exception i10 = task.i();
        if (i10 != null) {
            C3056n c3056n = this.f4473b;
            Result.Companion companion = Result.INSTANCE;
            c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(i10)));
        } else {
            if (((C4881q) task).f55170d) {
                this.f4473b.a(null);
                return;
            }
            C3056n c3056n2 = this.f4473b;
            Result.Companion companion2 = Result.INSTANCE;
            c3056n2.resumeWith(Result.m66constructorimpl(task.j()));
        }
    }
}
