package Q;

import S.d;
import S.f;
import S.g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import d1.L;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import y.C5248F;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Mi.c f12523a = new Mi.c(17);

    /* renamed from: b, reason: collision with root package name */
    public static final a f12524b = new a();

    public static final void a(R.a aVar, Context context, final boolean z5, final String str, final long j10) {
        if (L.c(j10) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List list = (List) f12523a.invoke(context2);
        if (list.isEmpty()) {
            return;
        }
        C5248F c5248f = aVar.f13067a;
        C5248F c5248f2 = aVar.f13067a;
        f fVar = f.f14628b;
        c5248f.g(fVar);
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i10);
            c5248f2.g(new d(new S.a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new Function1() { // from class: Q.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    b.f12524b.k(context2, resolveInfo, Boolean.valueOf(z5), str, new L(j10));
                    ((g) obj).close();
                    return Unit.INSTANCE;
                }
            }));
            i10++;
            context2 = context;
        }
        c5248f2.g(fVar);
    }
}
