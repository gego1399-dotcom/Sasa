package b2;

import com.google.android.recaptcha.internal.C2565v3;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Z extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f22715c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl.w f22716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(File file, fl.w wVar) {
        super(1);
        this.f22715c = file;
        this.f22716d = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (Intrinsics.areEqual((String) obj, this.f22715c.getName())) {
            Unit unit = Unit.INSTANCE;
            fl.w wVar = this.f22716d;
            Object n = wVar.n(unit);
            if (n instanceof fl.o) {
                Object obj2 = ((fl.p) dl.J.y(Aj.l.f841a, new C2565v3(wVar, unit, null, 8))).f44841a;
            } else {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
