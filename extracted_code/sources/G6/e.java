package G6;

import H1.l;
import I6.C0509b;
import I6.q;
import I6.r;
import I6.w;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import dc.C2918k0;
import ed.m;
import h1.AbstractC3517C;
import h1.C3515A;
import h1.v;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements r, Y6.h, m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5565a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f5566b;

    public /* synthetic */ e(Context context, int i10) {
        this.f5565a = i10;
        this.f5566b = context;
    }

    @Override // I6.r
    public q R0(w wVar) {
        switch (this.f5565a) {
            case 1:
                return new C0509b(this.f5566b, this);
            case 2:
                return new C0509b(this.f5566b, this);
            case 3:
                return new C0509b(this.f5566b, this);
            case 4:
                return new I6.m(this.f5566b, 0);
            case 5:
                return new C0509b(this.f5566b, wVar.a(Integer.class, AssetFileDescriptor.class));
            case 6:
                return new C0509b(this.f5566b, wVar.a(Integer.class, InputStream.class));
            case 7:
                return new I6.m(this.f5566b, 1);
            default:
                return new I6.m(this.f5566b, 2);
        }
    }

    @Override // ed.n
    public Object a() {
        return this.f5566b;
    }

    public Typeface b(C3515A c3515a) {
        if (!(c3515a instanceof C3515A)) {
            return null;
        }
        int i10 = c3515a.f46016a;
        Context context = this.f5566b;
        Typeface b7 = l.b(context, i10);
        Intrinsics.checkNotNull(b7);
        h1.r rVar = c3515a.f46019d;
        ThreadLocal threadLocal = AbstractC3517C.f46020a;
        if (b7 == null) {
            return null;
        }
        if (rVar.f46061a.isEmpty()) {
            return b7;
        }
        ThreadLocal threadLocal2 = AbstractC3517C.f46020a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(b7);
        paint.setFontVariationSettings(v.a(rVar, context));
        return paint.getTypeface();
    }

    @Override // Y6.h
    public Object get() {
        return (ConnectivityManager) this.f5566b.getSystemService("connectivity");
    }

    public e(Intent intent, Context context, Context context2, C2918k0 c2918k0) {
        this.f5565a = 10;
        this.f5566b = context;
    }

    public e(Context context) {
        this.f5565a = 14;
        this.f5566b = context.getApplicationContext();
    }
}
