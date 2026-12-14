package dl;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Ldl/q0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Ldl/z;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: dl.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3063q0 extends CancellationException implements InterfaceC3073z {

    /* renamed from: a, reason: collision with root package name */
    public final transient w0 f43024a;

    public C3063q0(String str, Throwable th2, w0 w0Var) {
        super(str);
        this.f43024a = w0Var;
        if (th2 != null) {
            initCause(th2);
        }
    }

    @Override // dl.InterfaceC3073z
    public final /* bridge */ /* synthetic */ Throwable a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3063q0)) {
            return false;
        }
        C3063q0 c3063q0 = (C3063q0) obj;
        if (!Intrinsics.areEqual(c3063q0.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = c3063q0.f43024a;
        if (obj2 == null) {
            obj2 = A0.f42924a;
        }
        Object obj3 = this.f43024a;
        if (obj3 == null) {
            obj3 = A0.f42924a;
        }
        return Intrinsics.areEqual(obj2, obj3) && Intrinsics.areEqual(c3063q0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        Intrinsics.checkNotNull(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.f43024a;
        if (obj == null) {
            obj = A0.f42924a;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("; job=");
        Object obj = this.f43024a;
        if (obj == null) {
            obj = A0.f42924a;
        }
        sb2.append(obj);
        return sb2.toString();
    }
}
