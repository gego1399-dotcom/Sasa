package d5;

import Vl.C1019j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import b5.C1476l;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import z4.o;

/* renamed from: d5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2865c implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41820a;

    /* renamed from: b, reason: collision with root package name */
    public final j5.n f41821b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f41822c;

    public /* synthetic */ C2865c(Object obj, j5.n nVar, int i10) {
        this.f41820a = i10;
        this.f41822c = obj;
        this.f41821b = nVar;
    }

    @Override // d5.h
    public final Object a(Continuation continuation) {
        int i10 = this.f41820a;
        Object obj = this.f41822c;
        j5.n nVar = this.f41821b;
        switch (i10) {
            case 0:
                return new C2867e(new BitmapDrawable(nVar.f49902a.getResources(), (Bitmap) obj), false, 2);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    C1019j c1019j = new C1019j();
                    c1019j.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = nVar.f49902a;
                    Bitmap.Config[] configArr = n5.f.f52153a;
                    File cacheDir = context.getCacheDir();
                    cacheDir.mkdirs();
                    return new n(new C1476l(c1019j, cacheDir, null), null, 2);
                } catch (Throwable th2) {
                    byteBuffer.position(0);
                    throw th2;
                }
            default:
                Drawable drawable = (Drawable) obj;
                Bitmap.Config[] configArr2 = n5.f.f52153a;
                boolean z5 = (drawable instanceof VectorDrawable) || (drawable instanceof o);
                if (z5) {
                    drawable = new BitmapDrawable(nVar.f49902a.getResources(), AbstractC2205j0.o(drawable, nVar.f49903b, nVar.f49904c, nVar.f49905d, nVar.f49906e));
                }
                return new C2867e(drawable, z5, 2);
        }
    }
}
