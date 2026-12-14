package oe;

import Rj.x;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.room.I;
import b2.C1439b;
import b2.InterfaceC1445h;
import e2.k;
import f2.C3252b;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.w;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x[] f53480d = {w.f50902a.i(new q(b.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"))};

    /* renamed from: a, reason: collision with root package name */
    public final String f53481a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadLocal f53482b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1445h f53483c;

    /* JADX WARN: Type inference failed for: r1v1, types: [oe.a] */
    public b(Context context, String name) {
        Intrinsics.d(context, "context");
        Intrinsics.d(name, "name");
        this.f53481a = name;
        this.f53482b = new ThreadLocal();
        final int i10 = 0;
        Zg.a aVar = new Zg.a(3, new Function1(this) { // from class: oe.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f53479b;

            {
                this.f53479b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        C1439b ex = (C1439b) obj;
                        Intrinsics.d(ex, "ex");
                        Log.w(w.f50902a.b(b.class).v(), "CorruptionException in " + this.f53479b.f53481a + " DataStore running in process " + Process.myPid(), ex);
                        return new C3252b(true);
                    default:
                        Context it = (Context) obj;
                        Intrinsics.d(it, "it");
                        return o.h(k.a(it, this.f53479b.f53481a, k.f43914a));
                }
            }
        });
        final int i11 = 1;
        this.f53483c = (InterfaceC1445h) I.u1(name, aVar, new Function1(this) { // from class: oe.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f53479b;

            {
                this.f53479b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        C1439b ex = (C1439b) obj;
                        Intrinsics.d(ex, "ex");
                        Log.w(w.f50902a.b(b.class).v(), "CorruptionException in " + this.f53479b.f53481a + " DataStore running in process " + Process.myPid(), ex);
                        return new C3252b(true);
                    default:
                        Context it = (Context) obj;
                        Intrinsics.d(it, "it");
                        return o.h(k.a(it, this.f53479b.f53481a, k.f43914a));
                }
            }
        }, null, 8).getValue(context, f53480d[0]);
    }

    public final void a(Function1 function1) {
    }
}
