package P6;

import Y6.m;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class e implements V6.c {

    /* renamed from: a, reason: collision with root package name */
    public final int f12372a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12373b;

    /* renamed from: c, reason: collision with root package name */
    public U6.c f12374c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f12375d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12376e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12377f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f12378g;

    public e(Handler handler, int i10, long j10) {
        if (!m.k(LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f12372a = LinearLayoutManager.INVALID_OFFSET;
        this.f12373b = LinearLayoutManager.INVALID_OFFSET;
        this.f12375d = handler;
        this.f12376e = i10;
        this.f12377f = j10;
    }

    @Override // V6.c
    public final void a(U6.c cVar) {
        this.f12374c = cVar;
    }

    @Override // V6.c
    public final void b(Object obj) {
        this.f12378g = (Bitmap) obj;
        Handler handler = this.f12375d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f12377f);
    }

    @Override // V6.c
    public final void c(U6.g gVar) {
        gVar.k(this.f12372a, this.f12373b);
    }

    @Override // V6.c
    public final void d(U6.g gVar) {
    }

    @Override // V6.c
    public final void e(Drawable drawable) {
    }

    @Override // V6.c
    public final void f(Drawable drawable) {
        this.f12378g = null;
    }

    @Override // V6.c
    public final void g(Drawable drawable) {
    }

    @Override // V6.c
    public final U6.c getRequest() {
        return this.f12374c;
    }

    @Override // R6.i
    public final void onDestroy() {
    }

    @Override // R6.i
    public final void onStart() {
    }

    @Override // R6.i
    public final void onStop() {
    }
}
