package s4;

import Hh.H;
import android.content.Context;
import i4.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;
import r4.InterfaceC4697c;

/* renamed from: s4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4779g implements InterfaceC4697c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f54766a;

    /* renamed from: b, reason: collision with root package name */
    public final String f54767b;

    /* renamed from: c, reason: collision with root package name */
    public final H f54768c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f54769d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f54770e;

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f54771f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f54772g;

    public C4779g(Context context, String str, H callback, boolean z5, boolean z6) {
        Intrinsics.d(context, "context");
        Intrinsics.d(callback, "callback");
        this.f54766a = context;
        this.f54767b = str;
        this.f54768c = callback;
        this.f54769d = z5;
        this.f54770e = z6;
        this.f54771f = LazyKt.lazy(new q(3, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.f54771f;
        if (lazy.isInitialized()) {
            ((C4778f) lazy.getValue()).close();
        }
    }

    @Override // r4.InterfaceC4697c
    public final String getDatabaseName() {
        return this.f54767b;
    }

    @Override // r4.InterfaceC4697c
    public final InterfaceC4695a getWritableDatabase() {
        return ((C4778f) this.f54771f.getValue()).a(true);
    }

    @Override // r4.InterfaceC4697c
    public final void setWriteAheadLoggingEnabled(boolean z5) {
        Lazy lazy = this.f54771f;
        if (lazy.isInitialized()) {
            ((C4778f) lazy.getValue()).setWriteAheadLoggingEnabled(z5);
        }
        this.f54772g = z5;
    }
}
