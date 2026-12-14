package Nf;

import Dc.f;
import G6.g;
import L6.E;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class b extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f10829a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f10830b;

    /* renamed from: c, reason: collision with root package name */
    public final AudioManager f10831c;

    /* renamed from: d, reason: collision with root package name */
    public final E f10832d;

    /* renamed from: e, reason: collision with root package name */
    public final g f10833e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f10834f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f10835g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f10836h;

    public b(Handler handler, Context context, E e10, g gVar) {
        super(handler);
        this.f10834f = new AtomicReference(Float.valueOf(-1.0f));
        this.f10835g = new AtomicBoolean(false);
        this.f10836h = Executors.newSingleThreadExecutor();
        this.f10829a = handler;
        this.f10830b = context;
        this.f10831c = (AudioManager) context.getSystemService("audio");
        this.f10832d = e10;
        this.f10833e = gVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        if (this.f10835g.getAndSet(true)) {
            return;
        }
        this.f10836h.submit(new f(5, this));
    }
}
