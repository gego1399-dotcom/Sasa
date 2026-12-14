package E6;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;
import java.util.Objects;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class I implements InterfaceC0294h, InterfaceC0293g {

    /* renamed from: a, reason: collision with root package name */
    public final C0295i f3993a;

    /* renamed from: b, reason: collision with root package name */
    public final j f3994b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f3995c;

    /* renamed from: d, reason: collision with root package name */
    public volatile C0291e f3996d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f3997e;

    /* renamed from: f, reason: collision with root package name */
    public volatile I6.p f3998f;

    /* renamed from: g, reason: collision with root package name */
    public volatile C0292f f3999g;

    public I(C0295i c0295i, j jVar) {
        this.f3993a = c0295i;
        this.f3994b = jVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (d(r0) == false) goto L13;
     */
    @Override // E6.InterfaceC0294h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f3997e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            java.lang.Object r0 = r5.f3997e
            r5.f3997e = r1
            boolean r0 = r5.d(r0)     // Catch: java.io.IOException -> L11
            if (r0 != 0) goto L17
            goto L23
        L11:
            java.lang.String r0 = "SourceGenerator"
            r3 = 3
            android.util.Log.isLoggable(r0, r3)
        L17:
            E6.e r0 = r5.f3996d
            if (r0 == 0) goto L24
            E6.e r0 = r5.f3996d
            boolean r0 = r0.a()
            if (r0 == 0) goto L24
        L23:
            return r2
        L24:
            r5.f3996d = r1
            r5.f3998f = r1
            r0 = 0
        L29:
            if (r0 != 0) goto L87
            int r1 = r5.f3995c
            E6.i r3 = r5.f3993a
            java.util.ArrayList r3 = r3.b()
            int r3 = r3.size()
            if (r1 >= r3) goto L87
            E6.i r1 = r5.f3993a
            java.util.ArrayList r1 = r1.b()
            int r3 = r5.f3995c
            int r4 = r3 + 1
            r5.f3995c = r4
            java.lang.Object r1 = r1.get(r3)
            I6.p r1 = (I6.p) r1
            r5.f3998f = r1
            I6.p r1 = r5.f3998f
            if (r1 == 0) goto L29
            E6.i r1 = r5.f3993a
            E6.l r1 = r1.f4030p
            I6.p r3 = r5.f3998f
            com.bumptech.glide.load.data.e r3 = r3.f7553c
            int r3 = r3.d()
            boolean r1 = r1.a(r3)
            if (r1 != 0) goto L73
            E6.i r1 = r5.f3993a
            I6.p r3 = r5.f3998f
            com.bumptech.glide.load.data.e r3 = r3.f7553c
            java.lang.Class r3 = r3.b()
            E6.C r1 = r1.c(r3)
            if (r1 == 0) goto L29
        L73:
            I6.p r0 = r5.f3998f
            I6.p r1 = r5.f3998f
            com.bumptech.glide.load.data.e r1 = r1.f7553c
            E6.i r3 = r5.f3993a
            com.bumptech.glide.f r3 = r3.f4029o
            E6.B r4 = new E6.B
            r4.<init>(r5, r0)
            r1.e(r3, r4)
            r0 = r2
            goto L29
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.I.a():boolean");
    }

    @Override // E6.InterfaceC0293g
    public final void b(C6.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i10, C6.f fVar2) {
        this.f3994b.b(fVar, obj, eVar, this.f3998f.f7553c.d(), fVar);
    }

    @Override // E6.InterfaceC0293g
    public final void c(C6.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i10) {
        this.f3994b.c(fVar, exc, eVar, this.f3998f.f7553c.d());
    }

    @Override // E6.InterfaceC0294h
    public final void cancel() {
        I6.p pVar = this.f3998f;
        if (pVar != null) {
            pVar.f7553c.cancel();
        }
    }

    public final boolean d(Object obj) {
        Throwable th2;
        int i10 = Y6.i.f18676a;
        SystemClock.elapsedRealtimeNanos();
        boolean z5 = false;
        try {
            com.bumptech.glide.load.data.g g8 = this.f3993a.f4019c.a().g(obj);
            Object d7 = g8.d();
            C6.b d8 = this.f3993a.d(d7);
            C5066c c5066c = new C5066c(d8, d7, this.f3993a.f4025i, 3);
            C6.f fVar = this.f3998f.f7551a;
            C0295i c0295i = this.f3993a;
            C0292f c0292f = new C0292f(fVar, c0295i.n);
            G6.a a2 = c0295i.f4024h.a();
            a2.g(c0292f, c5066c);
            if (Log.isLoggable("SourceGenerator", 2)) {
                c0292f.toString();
                obj.toString();
                d8.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (a2.a(c0292f) != null) {
                this.f3999g = c0292f;
                this.f3996d = new C0291e(Collections.singletonList(this.f3998f.f7551a), this.f3993a, this);
                this.f3998f.f7553c.a();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f3999g);
                obj.toString();
            }
            try {
                this.f3994b.b(this.f3998f.f7551a, g8.d(), this.f3998f.f7553c, this.f3998f.f7553c.d(), this.f3998f.f7551a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z5 = true;
                if (z5) {
                    throw th2;
                }
                this.f3998f.f7553c.a();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }
}
