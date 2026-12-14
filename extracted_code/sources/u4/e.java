package U4;

import T2.p;
import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final Y4.b f16085a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f16086b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16087c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f16088d;

    /* renamed from: e, reason: collision with root package name */
    public Object f16089e;

    public e(Context context, Y4.b bVar) {
        this.f16085a = bVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        this.f16086b = applicationContext;
        this.f16087c = new Object();
        this.f16088d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.f16087c) {
            Object obj2 = this.f16089e;
            if (obj2 == null || !Intrinsics.areEqual(obj2, obj)) {
                this.f16089e = obj;
                this.f16085a.f18635d.execute(new p(1, CollectionsKt.G0(this.f16088d), this));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
