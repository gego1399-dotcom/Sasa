package e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f43094a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f43095b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f43096c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f43097d;

    public w(Executor executor, com.deliveryhero.perseus.e eVar) {
        Intrinsics.d(executor, "executor");
        this.f43094a = executor;
        this.f43095b = new Object();
        this.f43097d = new ArrayList();
    }

    public final void a() {
        synchronized (this.f43095b) {
            try {
                this.f43096c = true;
                Iterator it = this.f43097d.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f43097d.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z5;
        synchronized (this.f43095b) {
            z5 = this.f43096c;
        }
        return z5;
    }
}
