package I2;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f6950a;

    /* renamed from: b, reason: collision with root package name */
    public final F f6951b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f6952c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [I2.F, java.util.function.IntConsumer] */
    public H(I i10, Context context) {
        this.f6952c = i10;
        this.f6950a = new WeakReference(context);
        ?? r02 = new IntConsumer() { // from class: I2.F
            @Override // java.util.function.IntConsumer
            public final void accept(int i11) {
                I i12 = H.this.f6952c;
                if (i12.f6999m0) {
                    return;
                }
                i12.W(1, 19, Integer.valueOf(i11));
            }
        };
        this.f6951b = r02;
        context.registerDeviceIdChangeListener(new G(0, i10.f7016w.a(i10.u, null)), r02);
    }

    public static void a(H h6) {
        Context context = (Context) h6.f6950a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(h6.f6951b);
    }
}
