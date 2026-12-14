package U4;

import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f16097a;

    /* renamed from: b, reason: collision with root package name */
    public final e f16098b;

    /* renamed from: c, reason: collision with root package name */
    public final a f16099c;

    /* renamed from: d, reason: collision with root package name */
    public final h f16100d;

    /* renamed from: e, reason: collision with root package name */
    public final e f16101e;

    public j(Context context, Y4.b bVar) {
        h hVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        a aVar = new a(applicationContext, bVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.c(applicationContext2, "getApplicationContext(...)");
        a aVar2 = new a(applicationContext2, bVar, 1);
        if (Build.VERSION.SDK_INT < 28) {
            Context applicationContext3 = context.getApplicationContext();
            Intrinsics.c(applicationContext3, "getApplicationContext(...)");
            hVar = g.a(applicationContext3, bVar);
        } else {
            hVar = null;
        }
        Context applicationContext4 = context.getApplicationContext();
        Intrinsics.c(applicationContext4, "getApplicationContext(...)");
        a aVar3 = new a(applicationContext4, bVar, 2);
        this.f16097a = context;
        this.f16098b = aVar;
        this.f16099c = aVar2;
        this.f16100d = hVar;
        this.f16101e = aVar3;
    }
}
