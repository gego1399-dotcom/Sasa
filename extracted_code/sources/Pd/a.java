package Pd;

import O4.C0649p;
import V2.w;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.atomic.AtomicBoolean;
import tc.C4866b;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final w f12440a = new w(0);

    public static C4881q a(Task task, Task task2) {
        C4866b c4866b = new C4866b();
        C4874j c4874j = new C4874j(c4866b.f55146a);
        C0649p c0649p = new C0649p(c4874j, new AtomicBoolean(false), c4866b);
        w wVar = f12440a;
        task.h(wVar, c0649p);
        task2.h(wVar, c0649p);
        return c4874j.f55147a;
    }
}
