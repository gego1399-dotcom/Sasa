package ig;

import io.flutter.plugin.common.MethodChannel;
import kotlin.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;

/* renamed from: ig.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C3763a implements jg.b, f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f47167a;

    public C3763a(io.flutter.plugin.common.a aVar) {
        this.f47167a = aVar;
    }

    public final void a(boolean z5) {
        this.f47167a.success(Boolean.valueOf(z5));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof jg.b) && (obj instanceof f)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((f) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public final e getFunctionDelegate() {
        return new i(1, 0, MethodChannel.Result.class, this.f47167a, "success", "success(Ljava/lang/Object;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
