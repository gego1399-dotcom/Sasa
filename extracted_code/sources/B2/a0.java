package b2;

import android.os.FileObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class a0 extends FileObserver {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f22717b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f22718c = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f22719a;

    public a0(String str) {
        super(str, 128);
        this.f22719a = new CopyOnWriteArrayList();
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i10, String str) {
        Iterator it = this.f22719a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(str);
        }
    }
}
