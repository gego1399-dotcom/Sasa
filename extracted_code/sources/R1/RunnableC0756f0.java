package R1;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import dc.C2886E;
import dc.W0;
import dc.Z0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import nc.O0;

/* renamed from: R1.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC0756f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13149a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13150b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13151c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13152d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f13153e;

    public /* synthetic */ RunnableC0756f0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f13149a = i10;
        this.f13150b = obj;
        this.f13151c = obj2;
        this.f13152d = obj3;
        this.f13153e = obj4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:118|119|(5:121|(1:123)|125|126|127)|129|(2:132|130)|133|134|135|136|(2:139|137)|140|141|(1:143)|144|126|127) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0411, code lost:
    
        if (r5.e().currentTimeMillis() >= (java.lang.Math.min(((java.lang.Long) nc.AbstractC4427z.f52995x.a(r7)).longValue() * (1 << (r8 - 1)), ((java.lang.Long) nc.AbstractC4427z.f52997y.a(r7)).longValue()) + r9)) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x04dd, code lost:
    
        r5.b().f52431j.c(r2, "Failed to parse queued batch. appId");
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.RunnableC0756f0.run():void");
    }

    public /* synthetic */ RunnableC0756f0(Object obj, Object obj2, Object obj3, Object obj4, int i10, boolean z5) {
        this.f13149a = i10;
        this.f13153e = obj;
        this.f13150b = obj2;
        this.f13151c = obj3;
        this.f13152d = obj4;
    }

    public RunnableC0756f0(Context context, Z0 z02, W0 w02) {
        this.f13149a = 5;
        C2886E c2886e = new C2886E(5);
        this.f13150b = (Context) Preconditions.checkNotNull(context);
        this.f13151c = (W0) Preconditions.checkNotNull(w02);
        this.f13152d = z02;
        this.f13153e = c2886e;
    }

    public RunnableC0756f0(O0 o02, AtomicReference atomicReference, String str, String str2) {
        this.f13149a = 10;
        this.f13150b = atomicReference;
        this.f13151c = str;
        this.f13152d = str2;
        Objects.requireNonNull(o02);
        this.f13153e = o02;
    }
}
