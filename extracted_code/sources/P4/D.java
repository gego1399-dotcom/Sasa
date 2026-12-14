package P4;

import O4.C0635b;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final C0635b f12229a;

    /* renamed from: b, reason: collision with root package name */
    public final Y4.b f12230b;

    /* renamed from: c, reason: collision with root package name */
    public final V4.a f12231c;

    /* renamed from: d, reason: collision with root package name */
    public final WorkDatabase f12232d;

    /* renamed from: e, reason: collision with root package name */
    public final W4.o f12233e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12234f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f12235g;

    /* renamed from: h, reason: collision with root package name */
    public Bd.o f12236h;

    public D(Context context, C0635b c0635b, Y4.b bVar, V4.a foregroundProcessor, WorkDatabase workDatabase, W4.o oVar, ArrayList arrayList) {
        Intrinsics.d(context, "context");
        Intrinsics.d(foregroundProcessor, "foregroundProcessor");
        this.f12229a = c0635b;
        this.f12230b = bVar;
        this.f12231c = foregroundProcessor;
        this.f12232d = workDatabase;
        this.f12233e = oVar;
        this.f12234f = arrayList;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        this.f12235g = applicationContext;
        this.f12236h = new Bd.o(8);
    }
}
